package com.coworkspace.backend.application.usecase;

import com.coworkspace.backend.domain.valueobject.TimeSlot;

/**
 * Handles the use case of checking whether two time slots overlap.
 *
 * Delegates interval comparison to the domain model to preserve
 * business rules within the domain layer.
 */
public class CheckTimeSlotOverlapUseCase {

    /**
     * Executes the time slot overlap check.
     *
     * @param first the first time slot
     * @param second the second time slot
     * @return true if the time slots overlap, otherwise false
     * @throws IllegalArgumentException if either time slot is null
     */
    public boolean execute(TimeSlot first, TimeSlot second) {

        // Validate the required use case inputs.
        if (first == null || second == null) {
            throw new IllegalArgumentException(
                "Both time slots are required."
            );
        }

        // Delegate the overlap check to the domain model.
        return first.overlaps(second);
    }
}
