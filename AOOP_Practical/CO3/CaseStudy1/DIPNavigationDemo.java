
interface LocationPort {
    String getCurrentLocation();
}

interface RouteAlgorithmPort {
    String calculateRoute(String start, String destination);
}

class SimulatedGpsAdapter implements LocationPort {

    @Override
    public String getCurrentLocation() {
        return "Warehouse";
    }
}

class ShortestRouteAdapter implements RouteAlgorithmPort {

    @Override
    public String calculateRoute(String start, String destination) {
        return "Shortest route from " + start + " to " + destination;
    }
}

class NavigationDomainService {

    private final LocationPort locationPort;
    private final RouteAlgorithmPort routePort;

    NavigationDomainService(LocationPort locationPort,
                            RouteAlgorithmPort routePort) {
        this.locationPort = locationPort;
        this.routePort = routePort;
    }

    public void navigateTo(String destination) {

        String current = locationPort.getCurrentLocation();

        String route = routePort.calculateRoute(
                current, destination);

        System.out.println(route);
    }
}

public class DIPNavigationDemo {

    public static void main(String[] args) {

        LocationPort gpsAdapter = new SimulatedGpsAdapter();

        RouteAlgorithmPort routeAdapter =
                new ShortestRouteAdapter();

        NavigationDomainService navigation =
                new NavigationDomainService(
                        gpsAdapter, routeAdapter);

        System.out.println("DEPENDENCY INVERSION PRINCIPLE");

        navigation.navigateTo("Customer Address");

        System.out.println(
                "Domain depends on interfaces; "
                + "adapters implement those interfaces.");
    }
}
