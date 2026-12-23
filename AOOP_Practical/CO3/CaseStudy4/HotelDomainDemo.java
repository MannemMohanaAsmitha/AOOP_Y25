
class Guest {
    String guestId;
    String name;

    Guest(String guestId, String name) {
        this.guestId = guestId;
        this.name = name;
    }
}

class Room {
    String roomId;
    String roomType;

    Room(String roomId, String roomType) {
        this.roomId = roomId;
        this.roomType = roomType;
    }
}

class StayPeriod {
    String checkIn;
    String checkOut;

    StayPeriod(String checkIn, String checkOut) {
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }
}

class CancellationPolicy {
    int refundPercentage;

    CancellationPolicy(int refundPercentage) {
        this.refundPercentage = refundPercentage;
    }
}

class Reservation {
    String reservationId;
    Guest guest;
    Room room;
    StayPeriod stay;
    CancellationPolicy policy;

    Reservation(String reservationId, Guest guest,
                Room room, StayPeriod stay,
                CancellationPolicy policy) {
        this.reservationId = reservationId;
        this.guest = guest;
        this.room = room;
        this.stay = stay;
        this.policy = policy;
    }

    void display() {
        System.out.println("Reservation ID: " + reservationId);
        System.out.println("Guest: " + guest.name);
        System.out.println("Room: " + room.roomId);
        System.out.println("Stay: " + stay.checkIn
                           + " to " + stay.checkOut);
        System.out.println("Refund: "
                           + policy.refundPercentage + "%");
    }
}

public class HotelDomainDemo {
    public static void main(String[] args) {

        Guest guest = new Guest("G101", "Laasya");
        Room room = new Room("R101", "Deluxe");

        StayPeriod stay =
            new StayPeriod("10-12-2026", "12-12-2026");

        CancellationPolicy policy =
            new CancellationPolicy(80);

        Reservation reservation = new Reservation(
            "RES101", guest, room, stay, policy
        );

        System.out.println("HOTEL RESERVATION DETAILS");
        reservation.display();
    }
}
