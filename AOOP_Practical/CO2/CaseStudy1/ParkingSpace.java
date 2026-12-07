
public class ParkingSpace {
    private String spaceId;
    private String allowedVehicleType;
    private boolean occupied;

    public ParkingSpace(String spaceId, String allowedVehicleType) {
        this.spaceId = spaceId;
        this.allowedVehicleType = allowedVehicleType;
        this.occupied = false;
    }

    public String getSpaceId() {
        return spaceId;
    }

    public String getAllowedVehicleType() {
        return allowedVehicleType;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void occupy() {
        if (occupied) {
            throw new IllegalStateException("Parking space is already occupied");
        }
        occupied = true;
    }
}
