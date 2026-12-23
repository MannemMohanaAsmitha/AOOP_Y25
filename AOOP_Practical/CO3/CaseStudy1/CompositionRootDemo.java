
interface GpsPort {
    String readLocation();
}

interface DeliveryStorePort {
    void saveRoute(String route);
}

interface RoutePlannerPort {
    String plan(String start, String destination);
}

class FakeGpsAdapter implements GpsPort {

    @Override
    public String readLocation() {
        return "Distribution Centre";
    }
}

class InMemoryDeliveryStore implements DeliveryStorePort {

    @Override
    public void saveRoute(String route) {
        System.out.println("Route saved in memory: " + route);
    }
}

class SimpleRoutePlanner implements RoutePlannerPort {

    @Override
    public String plan(String start, String destination) {
        return "Route from " + start + " to " + destination;
    }
}

class NavigationApplication {

    private final GpsPort gps;
    private final DeliveryStorePort store;
    private final RoutePlannerPort planner;

    NavigationApplication(GpsPort gps,
                          DeliveryStorePort store,
                          RoutePlannerPort planner) {

        this.gps = gps;
        this.store = store;
        this.planner = planner;
    }

    public void createDeliveryRoute(String destination) {

        String start = gps.readLocation();

        String route = planner.plan(start, destination);

        store.saveRoute(route);

        System.out.println(
                "Navigation core completed successfully.");
    }
}

class NavigationCompositionRoot {

    public static NavigationApplication createApplication() {

        GpsPort gps = new FakeGpsAdapter();

        DeliveryStorePort store = new InMemoryDeliveryStore();

        RoutePlannerPort planner = new SimpleRoutePlanner();

        return new NavigationApplication(gps, store, planner);
    }
}

public class CompositionRootDemo {

    public static void main(String[] args) {

        System.out.println(
                "COMPOSITION ROOT AND DELETE-THE-INFRASTRUCTURE TEST");

        NavigationApplication app =
                NavigationCompositionRoot.createApplication();

        app.createDeliveryRoute("Customer Address");

        System.out.println(
                "Test passed: core navigation ran without "
                + "real GPS or database.");
    }
}
