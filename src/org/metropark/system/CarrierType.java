package org.metropark.system;

public enum CarrierType {
    MOTORCYCLE,
    PASSENGER_CAR,
    COACH_BUS;

    /**
     * Determines if this carrier type is compatible with a specific space category.
     */
    public boolean isCompatibleWith(SpaceCategory category) {
        switch (this) {
            case MOTORCYCLE:
                return true;
            case PASSENGER_CAR:
                return category != SpaceCategory.COMPACT;
            case COACH_BUS:
                return category == SpaceCategory.HEAVY_DUTY;
            default:
                return false;
        }
    }
}
