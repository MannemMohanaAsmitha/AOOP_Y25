
enum Status {
    REQUESTED,
    CONFIRMED,
    CHECKED_IN,
    COMPLETED,
    CANCELLED
}

class Reservation {
    private Status status = Status.REQUESTED;

    public void confirm(boolean paymentGuaranteed) {
        if (status != Status.REQUESTED || !paymentGuaranteed) {
            System.out.println("Confirmation not allowed");
            return;
        }

        status = Status.CONFIRMED;
        System.out.println("Reservation confirmed");
    }

    public void checkIn() {
        if (status != Status.CONFIRMED) {
            System.out.println("Check-in not allowed");
            return;
        }

        status = Status.CHECKED_IN;
        System.out.println("Guest checked in");
    }

    public void checkOut() {
        if (status != Status.CHECKED_IN) {
            System.out.println("Check-out not allowed");
            return;
        }

        status = Status.COMPLETED;
        System.out.println("Reservation completed");
    }

    public void cancel() {
        if (status != Status.REQUESTED &&
            status != Status.CONFIRMED) {
            System.out.println("Cancellation not allowed");
            return;
        }

        status = Status.CANCELLED;
        System.out.println("Reservation cancelled");
    }

    public void displayStatus() {
        System.out.println("Current Status: " + status);
    }
}

public class ReservationLifecycleDemo {
    public static void main(String[] args) {

        Reservation r = new Reservation();

        System.out.println("RESERVATION LIFECYCLE");

        r.displayStatus();

        r.confirm(true);
        r.displayStatus();

        r.checkIn();
        r.displayStatus();

        r.cancel();

        r.checkOut();
        r.displayStatus();
    }
}
