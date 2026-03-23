package org.metropark.system;

import java.time.Duration;
import java.time.LocalDateTime;

public class FeeService {
    
    /**
     * Calculates the parking fee based on duration and space category.
     * Minimum charge is for 1 hour.
     */
    public static int computeStayFee(LocalDateTime start, LocalDateTime end, SpaceCategory category) {
        long hours = Duration.between(start, end).toHours();
        if (hours < 1) {
            hours = 1;
        }
        return (int) (hours * category.getRatePerHour());
    }
}
