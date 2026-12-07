
public class SaboteurSpotAllocator implements SpotAllocator {

    @Override
    public AllocationResult allocate(Vehicle vehicle) {

        // Intentionally violates the contract:
        // It accepts a null vehicle instead of rejecting it.

        return new AllocationResult(
                true,
                "Parking allocated successfully",
                "P-101"
        );
    }
}
