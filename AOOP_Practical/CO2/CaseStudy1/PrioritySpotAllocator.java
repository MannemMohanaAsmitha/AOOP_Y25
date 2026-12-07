
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PrioritySpotAllocator implements SpotAllocator {

    private List<ParkingSpace> parkingSpaces;
    private Set<String> allocatedVehicles;

    public PrioritySpotAllocator(List<ParkingSpace> parkingSpaces) {
        if (parkingSpaces == null) {
            throw new IllegalArgumentException("Parking spaces cannot be null");
        }

        this.parkingSpaces = new ArrayList<>(parkingSpaces);
        this.allocatedVehicles = new HashSet<>();

        // Arrange parking spaces by ID
        this.parkingSpaces.sort(
            Comparator.comparing(ParkingSpace::getSpaceId)
        );
    }

    @Override
    public AllocationResult allocate(Vehicle vehicle) {

        if (vehicle == null) {
            throw new IllegalArgumentException("Vehicle cannot be null");
        }

        if (allocatedVehicles.contains(vehicle.getVehicleNumber())) {
            return new AllocationResult(false,
                    "Vehicle already allocated", null);
        }

        for (ParkingSpace space : parkingSpaces) {

            if (!space.isOccupied()
                    && space.getAllowedVehicleType().equalsIgnoreCase(
                            vehicle.getVehicleType())) {

                space.occupy();
                allocatedVehicles.add(vehicle.getVehicleNumber());

                return new AllocationResult(true,
                        "Priority allocation successful",
                        space.getSpaceId());
            }
        }

        return new AllocationResult(false,
                "No suitable parking space available", null);
    }
}
