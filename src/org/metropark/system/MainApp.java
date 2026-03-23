package org.metropark.system;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainApp {
    public static void main(String[] args) {
        List<ParkingSpace> spaces = new ArrayList<>();

        // Level 1 configuration: Compact and Standard zones
        spaces.add(createSpace("C-01", SpaceCategory.COMPACT, 1, 10, 50));
        spaces.add(createSpace("C-02", SpaceCategory.COMPACT, 1, 20, 40));
        spaces.add(createSpace("S-01", SpaceCategory.STANDARD, 1, 15, 45));
        spaces.add(createSpace("S-02", SpaceCategory.STANDARD, 1, 25, 35));

        // Level 2 configuration: Standard and Heavy Duty zones
        spaces.add(createSpace("S-03", SpaceCategory.STANDARD, 2, 30, 20));
        spaces.add(createSpace("H-01", SpaceCategory.HEAVY_DUTY, 2, 40, 10));
        spaces.add(createSpace("H-02", SpaceCategory.HEAVY_DUTY, 2, 45, 15));

        ManagementCore coreSystem = new ManagementCore(spaces);

        System.out.println(">>> MetroPark Integrated System <<<\n");
        System.out.println("Current Availability: " + coreSystem.getLiveOccupancy());

        // Scenario 1: Sedan enters via Access Point Alpha
        TransportCarrier sedan = new TransportCarrier("ABC-1234", CarrierType.PASSENGER_CAR);
        LocalDateTime entryTime1 = LocalDateTime.of(2025, 1, 15, 10, 0);
        ValidationToken token1 = coreSystem.allocateSpace(sedan, entryTime1, SpaceCategory.STANDARD, "ALPHA");
        System.out.println("\nSpace Allocated: " + token1);

        // Scenario 2: Motorcycle enters via Access Point Beta
        TransportCarrier bike = new TransportCarrier("XYZ-5678", CarrierType.MOTORCYCLE);
        LocalDateTime entryTime2 = LocalDateTime.of(2025, 1, 15, 10, 30);
        ValidationToken token2 = coreSystem.allocateSpace(bike, entryTime2, SpaceCategory.COMPACT, "BETA");
        System.out.println("Space Allocated: " + token2);

        // Scenario 3: Motorcycle in Standard space (larger allocation)
        TransportCarrier bike2 = new TransportCarrier("LMN-9999", CarrierType.MOTORCYCLE);
        LocalDateTime entryTime3 = LocalDateTime.of(2025, 1, 15, 11, 0);
        ValidationToken token3 = coreSystem.allocateSpace(bike2, entryTime3, SpaceCategory.STANDARD, "ALPHA");
        System.out.println("Space Allocated (Sub-optimal): " + token3);

        // Scenario 4: Tourist coach enters
        TransportCarrier coach = new TransportCarrier("BUS-0001", CarrierType.COACH_BUS);
        LocalDateTime entryTime4 = LocalDateTime.of(2025, 1, 15, 9, 0);
        ValidationToken token4 = coreSystem.allocateSpace(coach, entryTime4, SpaceCategory.HEAVY_DUTY, "BETA");
        System.out.println("Space Allocated: " + token4);

        System.out.println("\nOccupancy after arrivals: " + coreSystem.getLiveOccupancy());

        // Departure 1: Sedan leaves after 3 hours
        LocalDateTime exitTime1 = LocalDateTime.of(2025, 1, 15, 13, 0);
        int fee1 = coreSystem.processDeparture(token1, exitTime1);
        System.out.println("\nDeparture processed. Registration: " + sedan.getRegistrationId() 
            + " | Charge: $" + fee1 + " (Standard Rate)");

        // Departure 2: Motorcycle in Standard space leaves
        LocalDateTime exitTime2 = LocalDateTime.of(2025, 1, 15, 13, 0);
        int fee2 = coreSystem.processDeparture(token3, exitTime2);
        System.out.println("Departure processed. Registration: " + bike2.getRegistrationId() 
            + " | Charge: $" + fee2 + " (Standard Rate - Space Based)");

        // Departure 3: Coach leaves after 5 hours
        LocalDateTime exitTime3 = LocalDateTime.of(2025, 1, 15, 14, 0);
        int fee3 = coreSystem.processDeparture(token4, exitTime3);
        System.out.println("Departure processed. Registration: " + coach.getRegistrationId() 
            + " | Charge: $" + fee3 + " (Heavy Duty Rate)");

        System.out.println("\nFinal Audit Status: " + coreSystem.getLiveOccupancy());
    }

    private static ParkingSpace createSpace(String id, SpaceCategory category, int level, 
                                          int distAlpha, int distBeta) {
        Map<String, Integer> proximity = new HashMap<>();
        proximity.put("ALPHA", distAlpha);
        proximity.put("BETA", distBeta);
        return new ParkingSpace(id, category, level, proximity);
    }
}
