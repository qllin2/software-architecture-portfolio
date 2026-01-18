package drone;

class DefaultDroneComparator implements DroneComparator {

    @Override
    public int compare(Drone d1, Drone d2) {
        // 1. was carrying fragile parcel first
        if (d1.wasCarryingFragile() && !d2.wasCarryingFragile()) {
            return -1;
        }
        if (!d1.wasCarryingFragile() && d2.wasCarryingFragile()) {
            return 1;
        }

        // 2. was carrying heavy parcel first
        if (d1.wasCarryingHeavy() && !d2.wasCarryingHeavy()) {
            return -1;
        }
        if (!d1.wasCarryingHeavy() && d2.wasCarryingHeavy()) {
            return 1;
        }

        // 3. drones that are south of the other first
        Location loc1 = d1.getLocation();
        Location loc2 = d2.getLocation();
        if (loc1 != null && loc2 != null) {
            if (loc1.id instanceof Suburb.AvenueId && !(loc2.id instanceof Suburb.AvenueId)) {
                return -1;
            }
            if (!(loc1.id instanceof Suburb.AvenueId) && loc2.id instanceof Suburb.AvenueId) {
                return 1;
            }
            if (loc1.id instanceof Suburb.AvenueId && loc2.id instanceof Suburb.AvenueId) {
                Suburb.AvenueId ave1 = (Suburb.AvenueId) loc1.id;
                Suburb.AvenueId ave2 = (Suburb.AvenueId) loc2.id;
                return Integer.compare(ave1.numSouth, ave2.numSouth);
            }
        } // if both are avenues, compare by numSouth (not possible in this project, just in case)

        // 4. remain original order for other cases (fifo)
        return 0;
    }
}
