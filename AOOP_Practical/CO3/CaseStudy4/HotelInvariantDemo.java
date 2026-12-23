public class HotelInvariantDemo {
    public static void main(String[] args) {

        System.out.println("HOTEL RESERVATION INVARIANTS");

        System.out.println("1. Check-out date must be after check-in date.");
        System.out.println("2. A room cannot have overlapping reservations.");
        System.out.println("3. Reservation must have valid details.");
        System.out.println("4. Confirmed reservations need a payment guarantee.");
        System.out.println("5. Refunds must follow cancellation policies.");
        System.out.println("6. Check-in and check-out must follow reservation status.");

        System.out.println("\nVALUE OBJECTS");

        System.out.println("1. Stay Period");
        System.out.println("2. Room Identifier");
        System.out.println("3. Reservation Identifier");
        System.out.println("4. Money");
        System.out.println("5. Cancellation Policy");
    }
}