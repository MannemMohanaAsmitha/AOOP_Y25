
interface HospitalService {
    void provideService();
}

class PatientRegistrationServiceV2 implements HospitalService {
    @Override
    public void provideService() {
        System.out.println("Patient registration service provided");
    }
}

class DiagnosticServiceV2 implements HospitalService {
    @Override
    public void provideService() {
        System.out.println("Diagnostic service provided");
    }
}

class TelemedicineService implements HospitalService {
    @Override
    public void provideService() {
        System.out.println("Telemedicine service provided");
    }
}

class HospitalApplication {
    public void runService(HospitalService service) {
        service.provideService();
    }
}

public class CostOfChangeDemo {
    public static void main(String[] args) {

        HospitalApplication application =
                new HospitalApplication();

        System.out.println("REDESIGNED HOSPITAL MANAGEMENT SYSTEM");

        application.runService(new PatientRegistrationServiceV2());
        application.runService(new DiagnosticServiceV2());
        application.runService(new TelemedicineService());

        System.out.println("\nARCHITECTURE COMPARISON");

        System.out.println("Original: tightly coupled classes and large conditional logic.");
        System.out.println("Redesigned: interfaces, separate responsibilities and low coupling.");
        System.out.println("Maintainability: improved");
        System.out.println("Testability: improved");
        System.out.println("Extensibility: new services can implement HospitalService.");
        System.out.println("Cost of change: reduced");
    }
}
