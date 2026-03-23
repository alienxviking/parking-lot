package org.metropark.system;

public enum SpaceCategory {
    COMPACT(10),
    STANDARD(20),
    HEAVY_DUTY(50);

    private final int ratePerHour;

    SpaceCategory(int ratePerHour) {
        this.ratePerHour = ratePerHour;
    }

    public int getRatePerHour() {
        return ratePerHour;
    }
}
