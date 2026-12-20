
class OldBillingModule {
    public void generateBill(String patientName, double amount) {
        System.out.println("Old system: Bill generated for " + patientName
                + " | Amount: Rs. " + amount);
    }
}

class OldHospitalSystem {
    private final OldBillingModule billing = new OldBillingModule();

    public void registerPatient(String name) {
        System.out.println("Old system: Patient registered - " + name);
        billing.generateBill(name, 500);
    }
}

interface BillingService {
    void generateBill(String patientName, double amount);
}

class SimpleBillingService implements BillingService {
    @Override
    public void generateBill(String patientName, double amount) {
        System.out.println("Redesigned system: Bill generated for " + patientName
                + " | Amount: Rs. " + amount);
    }
}

class PatientRegistrationService {
    private final BillingService billingService;

    public PatientRegistrationService(BillingService billingService) {
        this.billingService = billingService;
    }

    public void registerPatient(String name) {
        System.out.println("Redesigned system: Patient registered - " + name);
        billingService.generateBill(name, 500);
    }
}

public class CouplingDemo {
    public static void main(String[] args) {
        System.out.println("TIGHTLY COUPLED DESIGN");

        OldHospitalSystem oldSystem = new OldHospitalSystem();
        oldSystem.registerPatient("Rahul");

        System.out.println("\nLOOSELY COUPLED DESIGN");

        BillingService billing = new SimpleBillingService();

        PatientRegistrationService registration =
                new PatientRegistrationService(billing);

        registration.registerPatient("Anita");
    }
}
