package com.coworkspace.backend.application.usecase;

import com.coworkspace.backend.domain.valueobject.TimeSlot;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Unit tests for the time slot overlap use case.
 *
 * Verifies input validation and correct delegation of
 * interval comparison to the domain model.
 */
class CheckTimeSlotOverlapUseCaseTest {

    private CheckTimeSlotOverlapUseCase useCase;
    private TimeSlot existingSlot;

    /**
     * Initializes the use case and a reference time slot
     * before each test.
     */
    @BeforeEach
    void setUp() {
        useCase = new CheckTimeSlotOverlapUseCase();

        existingSlot = new TimeSlot(
            LocalDateTime.of(2026, 12, 1, 9, 0),
            LocalDateTime.of(2026, 12, 1, 11, 0)
        );
    }

    /**
     * Verifies that overlapping time slots are detected.
     */
    @Test
    void shouldDetectOverlappingTimeSlots() {
        TimeSlot requestedSlot = new TimeSlot(
            LocalDateTime.of(2026, 12, 1, 10, 0),
            LocalDateTime.of(2026, 12, 1, 12, 0)
        );

        boolean result = useCase.execute(
            existingSlot,
            requestedSlot
        );

        assertTrue(result);
    }

    /**
     * Verifies that separated time slots do not overlap.
     */
    @Test
    void shouldAcceptNonOverlappingTimeSlots() {
        TimeSlot requestedSlot = new TimeSlot(
            LocalDateTime.of(2026, 12, 1, 12, 0),
            LocalDateTime.of(2026, 12, 1, 14, 0)
        );

        boolean result = useCase.execute(
            existingSlot,
            requestedSlot
        );

        assertFalse(result);
    }

    /**
     * Verifies that adjacent time slots do not overlap.
     */
    @Test
    void shouldAcceptAdjacentTimeSlots() {
        TimeSlot requestedSlot = new TimeSlot(
            LocalDateTime.of(2026, 12, 1, 11, 0),
            LocalDateTime.of(2026, 12, 1, 13, 0)
        );

        boolean result = useCase.execute(
            existingSlot,
            requestedSlot
        );

        assertFalse(result);
    }

    /**
     * Verifies that a missing first time slot is rejected.
     */
    @Test
    void shouldRejectNullFirstTimeSlot() {
        assertThrows(
            IllegalArgumentException.class,
            () -> useCase.execute(null, existingSlot)
        );
    }

    /**
     * Verifies that a missing second time slot is rejected.
     */
    @Test
    void shouldRejectNullSecondTimeSlot() {
        assertThrows(
            IllegalArgumentException.class,
            () -> useCase.execute(existingSlot, null)
        );
    }
}
