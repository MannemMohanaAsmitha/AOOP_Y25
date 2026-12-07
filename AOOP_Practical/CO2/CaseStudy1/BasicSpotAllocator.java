
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class BasicSpotAllocator implements SpotAllocator {

    private List<ParkingSpace> parkingSpaces;
    private Set<String> allocatedVehicles;

    public BasicSpotAllocator(List<ParkingSpace> parkingSpaces) {
        if (parkingSpaces == null) {
            throw new IllegalArgumentException("Parking spaces cannot be null");
        }

        this.parkingSpaces = new ArrayList<>(parkingSpaces);
        this.allocatedVehicles = new HashSet<>();
    }

    @Override
    public AllocationResult allocate(Vehicle vehicle) {

        if (vehicle == null) {
            throw new IllegalArgumentException("Vehicle cannot be null");
        }

        if (allocatedVehicles.contains(vehicle.getVehicleNumber())) {
            return new AllocationResult(false,
                    "Vehicle already has a parking space", null);
        }

        for (ParkingSpace space : parkingSpaces) {

            if (!space.isOccupied()
                    && space.getAllowedVehicleType().equalsIgnoreCase(
                            vehicle.getVehicleType())) {

                space.occupy();
                allocatedVehicles.add(vehicle.getVehicleNumber());

                return new AllocationResult(true,
                        "Parking allocated successfully",
                        space.getSpaceId());
            }
        }

        return new AllocationResult(false,
                "No suitable parking space available", null);
    }
}
