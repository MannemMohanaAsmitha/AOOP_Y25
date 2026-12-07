
import java.util.List;

/**
 * Contract for allocating parking spaces.
 *
 * Preconditions:
 * 1. Vehicle must not be null.
 * 2. Available parking spaces must not be null.
 *
 * Postconditions:
 * 1. A compatible parking space is allocated.
 * 2. The allocated space becomes unavailable.
 * 3. If no suitable space exists, allocation fails safely.
 *
 * Invariants:
 * 1. A parking space cannot be allocated twice.
 * 2. Vehicle type must match parking space restrictions.
 * 3. An occupied space cannot be allocated again.
 *
 * Additional contract clauses:
 * 1. Failed allocation must not change parking availability.
 * 2. One vehicle can have only one active allocation.
 * 3. Allocation must not create duplicate records.
 * 4. Invalid input must produce a clear exception.
 * 5. Allocation must preserve existing valid allocations.
 * 6. The returned allocation must identify the correct vehicle
 *    and parking space.
 */
public interface SpotAllocator {

    /**
     * Allocates a suitable parking space to a vehicle.
     *
     * @param vehicle vehicle requesting parking
     * @return allocation result
     */
    AllocationResult allocate(Vehicle vehicle);

}
