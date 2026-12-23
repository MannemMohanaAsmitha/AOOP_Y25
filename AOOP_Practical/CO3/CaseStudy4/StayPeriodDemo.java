
import java.time.LocalDate;

class StayPeriod {
    private final LocalDate checkIn;
    private final LocalDate checkOut;

    StayPeriod(LocalDate checkIn, LocalDate checkOut) {
        if (checkIn == null || checkOut == null ||
            !checkIn.isBefore(checkOut)) {
            throw new IllegalArgumentException("Invalid stay period");
        }

        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    public boolean overlaps(StayPeriod other) {
        return checkIn.isBefore(other.checkOut) &&
               other.checkIn.isBefore(checkOut);
    }

    public boolean isConsecutive(StayPeriod other) {
        return checkOut.equals(other.checkIn) ||
               other.checkOut.equals(checkIn);
    }

    public String toString() {
        return checkIn + " to " + checkOut;
    }
}

class Reservation {
    private final String reservationId;
    private final String roomId;
    private final StayPeriod stayPeriod;

    Reservation(String reservationId, String roomId,
                StayPeriod stayPeriod) {
        this.reservationId = reservationId;
        this.roomId = roomId;
        this.stayPeriod = stayPeriod;
    }

    public StayPeriod getStayPeriod() {
        return stayPeriod;
    }

    public String getRoomId() {
        return roomId;
    }
}

public class StayPeriodDemo {
    public static void main(String[] args) {

        StayPeriod stay1 = new StayPeriod(
            LocalDate.of(2026, 12, 10),
            LocalDate.of(2026, 12, 12)
        );

        StayPeriod stay2 = new StayPeriod(
            LocalDate.of(2026, 12, 12),
            LocalDate.of(2026, 12, 15)
        );

        StayPeriod stay3 = new StayPeriod(
            LocalDate.of(2026, 12, 11),
            LocalDate.of(2026, 12, 14)
        );

        System.out.println("HOTEL RESERVATION SYSTEM");

        System.out.println("Guest A: " + stay1);
        System.out.println("Guest B: " + stay2);
        System.out.println("Guest C: " + stay3);

        System.out.println("\nCHECKING RESERVATIONS");

        System.out.println("Guest A and B overlap: "
            + stay1.overlaps(stay2));

        System.out.println("Guest A and B consecutive: "
            + stay1.isConsecutive(stay2));

        System.out.println("Guest A and C overlap: "
            + stay1.overlaps(stay3));
    }
}
