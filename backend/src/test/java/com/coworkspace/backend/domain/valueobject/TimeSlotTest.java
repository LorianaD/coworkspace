package com.coworkspace.backend.domain.valueobject;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link TimeSlot} value object.
 *
 * Verifies business invariants, interval overlap detection,
 * and value-based equality.
 *
 * These tests are independent of Spring Boot and database infrastructure.
 */
class TimeSlotTest {

    // Shared reference dates for deterministic test scenarios.
    private final LocalDateTime start =
        LocalDateTime.of(2026, 12, 1, 9, 0);

    private final LocalDateTime end =
        LocalDateTime.of(2026, 12, 1, 12, 0);


    // --------------------------------------------------
    // Construction and validation
    // --------------------------------------------------

    /**
     * Verifies that a valid time slot can be created.
     */
    @Test
    void shouldCreateValidTimeSlot() {
        // Act
        TimeSlot timeSlot = new TimeSlot(start, end);

        // Assert
        assertEquals(start, timeSlot.start());
        assertEquals(end, timeSlot.end());
    }

    /**
     * Verifies that a missing start date is rejected.
     */
    @Test
    void shouldRejectNullStart() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new TimeSlot(null, end)
        );
    }

    /**
     * Verifies that a missing end date is rejected.
     */
    @Test
    void shouldRejectNullEnd() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new TimeSlot(start, null)
        );
    }

    /**
     * Verifies that reversed time intervals are rejected.
     */
    @Test
    void shouldRejectStartAfterEnd() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new TimeSlot(end, start)
        );
    }

    /**
     * Verifies that zero-duration intervals are rejected.
     */
    @Test
    void shouldRejectEqualStartAndEnd() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new TimeSlot(start, start)
        );
    }


    // --------------------------------------------------
    // Overlap detection
    // --------------------------------------------------

    /**
     * Verifies that identical time intervals overlap.
     */
    @Test
    void shouldDetectIdenticalTimeSlots() {
        // Arrange
        TimeSlot first = new TimeSlot(start, end);
        TimeSlot second = new TimeSlot(start, end);

        // Act
        boolean result = first.overlaps(second);

        // Assert
        assertTrue(result);
    }

    /**
     * Verifies that partially overlapping intervals are detected.
     */
    @Test
    void shouldDetectOverlappingTimeSlots() {
        // Arrange
        TimeSlot first = new TimeSlot(start, end);

        TimeSlot second = new TimeSlot(
            start.plusHours(2),
            end.plusHours(2)
        );

        // Act
        boolean result = first.overlaps(second);

        // Assert
        assertTrue(result);
    }

    /**
     * Verifies that consecutive intervals do not overlap.
     */
    @Test
    void shouldAllowAdjacentTimeSlots() {
        // Arrange
        TimeSlot first = new TimeSlot(start, end);

        TimeSlot second = new TimeSlot(
            end,
            end.plusHours(2)
        );

        // Act
        boolean result = first.overlaps(second);

        // Assert
        assertFalse(result);
    }

    /**
     * Verifies that separated intervals do not overlap.
     */
    @Test
    void shouldNotDetectSeparatedTimeSlots() {
        // Arrange
        TimeSlot first = new TimeSlot(start, end);

        TimeSlot second = new TimeSlot(
            end.plusHours(1),
            end.plusHours(3)
        );

        // Act
        boolean result = first.overlaps(second);

        // Assert
        assertFalse(result);
    }


    // --------------------------------------------------
    // Value-based equality
    // --------------------------------------------------

    /**
     * Verifies that time slots with identical values are equal,
     * regardless of their object identity.
     */
    @Test
    void shouldBeEqualWhenValuesAreIdentical() {
        // Arrange
        TimeSlot first = new TimeSlot(start, end);
        TimeSlot second = new TimeSlot(start, end);

        // Assert
        assertEquals(first, second);
    }
}
