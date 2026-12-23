
class NavigationManagerMonolith {

    private String gpsCoordinate;
    private String databaseRecord;
    private String selectedRoute;
    private String notificationMessage;

    public void readGps() {
        gpsCoordinate = "17.3850, 78.4867";
        System.out.println("GPS coordinate read: " + gpsCoordinate);
    }

    public void saveDelivery() {
        databaseRecord = "Delivery location saved";
        System.out.println(databaseRecord);
    }

    public void calculateRoute() {
        selectedRoute = "Main Road";
        System.out.println("Route calculated: " + selectedRoute);
    }

    public void sendNotification() {
        notificationMessage = "Delivery route assigned";
        System.out.println("Notification sent: " + notificationMessage);
    }
}

class RouteCalculator {

    private String route;

    public void calculate() {
        route = "Main Road";
        System.out.println("Cohesive route calculation: " + route);
    }
}

public class CouplingCohesionDemo {

    public static void main(String[] args) {

        System.out.println(
                "LOW COHESION EXAMPLE - NAVIGATION MANAGER");

        NavigationManagerMonolith manager =
                new NavigationManagerMonolith();

        manager.readGps();
        manager.saveDelivery();
        manager.calculateRoute();
        manager.sendNotification();

        System.out.println("\nMETHOD-FIELD RELATIONSHIP MATRIX");

        System.out.println(
                "1 = method uses field, 0 = method does not use field");

        System.out.printf("%-20s %-14s %-16s %-16s %-20s%n",
                "Method", "gpsCoordinate", "databaseRecord",
                "selectedRoute", "notificationMessage");

        System.out.printf("%-20s %-14s %-16s %-16s %-20s%n",
                "readGps()", "1", "0", "0", "0");

        System.out.printf("%-20s %-14s %-16s %-16s %-20s%n",
                "saveDelivery()", "0", "1", "0", "0");

        System.out.printf("%-20s %-14s %-16s %-16s %-20s%n",
                "calculateRoute()", "0", "0", "1", "0");

        System.out.printf("%-20s %-14s %-16s %-16s %-20s%n",
                "sendNotification()", "0", "0", "0", "1");

        System.out.println("\nIMPROVED COHESION");

        RouteCalculator calculator = new RouteCalculator();
        calculator.calculate();

        System.out.println(
                "\nConclusion: separate classes should group "
                + "closely related data and behaviour.");
    }
}
