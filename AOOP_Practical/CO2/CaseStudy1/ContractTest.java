
import java.util.Arrays;
import java.util.function.Supplier;

public class ContractTest {

    public static void testAllocator(String name,
            Supplier<SpotAllocator> factory) {

        System.out.println("\nTesting: " + name);

        SpotAllocator allocator = factory.get();

        // Test 1: Valid vehicle allocation
        Vehicle vehicle = new Vehicle("TS09AB1234", "CAR");
        AllocationResult result = allocator.allocate(vehicle);

        if (result.isSuccessful()) {
            System.out.println("PASS: Valid vehicle allocated");
        } else {
            System.out.println("FAIL: Valid vehicle not allocated");
        }

        // Test 2: Duplicate allocation
        AllocationResult duplicate = allocator.allocate(vehicle);

        if (!duplicate.isSuccessful()) {
            System.out.println("PASS: Duplicate allocation rejected");
        } else {
            System.out.println("FAIL: Duplicate allocation accepted");
        }

        // Test 3: Null vehicle
        try {
            allocator.allocate(null);
            System.out.println("FAIL: Null vehicle accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("PASS: Null vehicle rejected");
        }

        // Test 4: No suitable parking space
        Vehicle bike = new Vehicle("TS09CD5678", "BIKE");
        AllocationResult unavailable = allocator.allocate(bike);

        if (!unavailable.isSuccessful()) {
            System.out.println("PASS: Unavailable space handled");
        } else {
            System.out.println("FAIL: Incorrect allocation");
        }
    }

    public static void main(String[] args) {

        testAllocator("Basic Allocator",
                () -> new BasicSpotAllocator(
                        Arrays.asList(
                                new ParkingSpace("P-101", "CAR"))));

        testAllocator("Priority Allocator",
                () -> new PrioritySpotAllocator(
                        Arrays.asList(
                                new ParkingSpace("P-101", "CAR"))));

        testAllocator("Stream Allocator",
                () -> new StreamSpotAllocator(
                        Arrays.asList(
                                new ParkingSpace("P-101", "CAR"))));

        testAllocator("Saboteur Allocator",
                () -> new SaboteurSpotAllocator());
    }
}
