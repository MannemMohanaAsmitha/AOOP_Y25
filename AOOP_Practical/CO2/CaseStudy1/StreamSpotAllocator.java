
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class StreamSpotAllocator implements SpotAllocator {

    private List<ParkingSpace> parkingSpaces;
    private Set<String> allocatedVehicles;

    public StreamSpotAllocator(List<ParkingSpace> parkingSpaces) {
        if (parkingSpaces == null) {
            throw new IllegalArgumentException(
                    "Parking spaces cannot be null");
        }

        this.parkingSpaces = List.copyOf(parkingSpaces);
        this.allocatedVehicles = new HashSet<>();
    }

    @Override
    public AllocationResult allocate(Vehicle vehicle) {

        if (vehicle == null) {
            throw new IllegalArgumentException(
                    "Vehicle cannot be null");
        }

        if (allocatedVehicles.contains(vehicle.getVehicleNumber())) {
            return new AllocationResult(false,
                    "Vehicle already allocated", null);
        }

        ParkingSpace availableSpace = parkingSpaces.stream()
                .filter(space -> !space.isOccupied())
                .filter(space -> space.getAllowedVehicleType()
                        .equalsIgnoreCase(vehicle.getVehicleType()))
                .findFirst()
                .orElse(null);

        if (availableSpace == null) {
            return new AllocationResult(false,
                    "No suitable parking space available", null);
        }

        availableSpace.occupy();
        allocatedVehicles.add(vehicle.getVehicleNumber());

        return new AllocationResult(true,
                "Stream allocation successful",
                availableSpace.getSpaceId());
    }
}
