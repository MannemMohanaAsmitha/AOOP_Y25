
class GpsDevice {

    public String getLocation() {
        return "Warehouse";
    }
}

class Vehicle {

    private final GpsDevice gps = new GpsDevice();

    public GpsDevice getGps() {
        return gps;
    }

    public String currentLocation() {
        return gps.getLocation();
    }
}

class Driver {

    private final Vehicle vehicle = new Vehicle();

    public Vehicle getVehicle() {
        return vehicle;
    }

    public String getCurrentLocation() {
        return vehicle.currentLocation();
    }
}

class Delivery {

    private final Driver driver = new Driver();

    public Driver getDriver() {
        return driver;
    }

    public void showOldStyleLocation() {

        // Excessive object chaining
        String location =
                driver.getVehicle().getGps().getLocation();

        System.out.println(
                "Old chained access location: " + location);
    }

    public void showImprovedLocation() {

        // Access through a direct collaborator
        String location = driver.getCurrentLocation();

        System.out.println(
                "Improved access location: " + location);
    }
}

public class LawOfDemeterDemo {

    public static void main(String[] args) {

        Delivery delivery = new Delivery();

        System.out.println("LAW OF DEMETER");

        delivery.showOldStyleLocation();

        delivery.showImprovedLocation();

        System.out.println(
                "Improved design reduces knowledge "
                + "of internal object structure.");
    }
}
