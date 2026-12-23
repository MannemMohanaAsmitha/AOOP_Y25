
class RoomBooking {
    private boolean booked = false;

    public synchronized void bookRoom(String guest) {

        if (!booked) {
            booked = true;
            System.out.println(guest + " booked the room");
        } else {
            System.out.println(guest + " booking failed");
            System.out.println("Room is already booked");
        }
    }
}

class Refund {
    public static double calculateRefund(
        double amount, double percentage) {

        return amount * percentage / 100;
    }
}

public class HotelBookingDemo {
    public static void main(String[] args) {

        RoomBooking room = new RoomBooking();

        System.out.println("HOTEL BOOKING SYSTEM");

        Thread t1 = new Thread(() ->
            room.bookRoom("Guest A"));

        Thread t2 = new Thread(() ->
            room.bookRoom("Guest B"));

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted");
        }

        double refund =
            Refund.calculateRefund(5000, 80);

        System.out.println("\nREFUND DETAILS");
        System.out.println("Booking Amount: 5000");
        System.out.println("Refund Percentage: 80%");
        System.out.println("Refund Amount: " + refund);
    }
}
