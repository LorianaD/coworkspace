package com.coworkspace.backend.domain.valueobject;

import java.time.LocalDateTime;

/**
 * Represents an immutable time interval within the reservation domain.
 *
 * Ensures that a time slot always has valid start and end dates.
 * Provides business logic for detecting overlapping reservations.
 *
 * @param start the start date and time of the interval
 * @param end the end date and time of the interval
 */
public record TimeSlot(
    LocalDateTime start,
    LocalDateTime end
) {

    /**
     * Creates a time slot and validates its business invariants.
     *
     * @throws IllegalArgumentException if either date is null
     *         or if the start date is not before the end date
     */
    public TimeSlot {
        // Ensure that both interval boundaries are provided.
        if (start == null || end == null) {
            throw new IllegalArgumentException(
                "Start and end dates are required."
            );
        }

        // Prevent empty or reversed time intervals.
        if (!start.isBefore(end)) {
            throw new IllegalArgumentException(
                "Start date must be before end date."
            );
        }
    }

    /**
     * Determines whether this time slot overlaps another time slot.
     *
     * Adjacent intervals are allowed and are not considered overlapping.
     *
     * @param other the time slot to compare with
     * @return true if the intervals overlap, otherwise false
     */
    public boolean overlaps(TimeSlot other) {
        return start.isBefore(other.end())
            && end.isAfter(other.start());
    }
}
