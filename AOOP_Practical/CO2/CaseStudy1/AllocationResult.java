
public class AllocationResult {
    private boolean successful;
    private String message;
    private String parkingSpaceId;

    public AllocationResult(boolean successful, String message,
                            String parkingSpaceId) {
        this.successful = successful;
        this.message = message;
        this.parkingSpaceId = parkingSpaceId;
    }

    public boolean isSuccessful() {
        return successful;
    }

    public String getMessage() {
        return message;
    }

    public String getParkingSpaceId() {
        return parkingSpaceId;
    }
}
