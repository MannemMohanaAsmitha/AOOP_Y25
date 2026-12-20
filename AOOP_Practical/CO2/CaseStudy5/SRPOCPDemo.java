
interface PatientRepository {
    void savePatient(String patientName);
}

class InMemoryPatientRepository implements PatientRepository {
    @Override
    public void savePatient(String patientName) {
        System.out.println("Patient saved: " + patientName);
    }
}

interface BillingPolicy {
    double calculateBill(double baseAmount);
}

class StandardBillingPolicy implements BillingPolicy {
    @Override
    public double calculateBill(double baseAmount) {
        return baseAmount;
    }
}

class SeniorCitizenBillingPolicy implements BillingPolicy {
    @Override
    public double calculateBill(double baseAmount) {
        return baseAmount * 0.90;
    }
}

class PatientRegistration {
    private final PatientRepository repository;

    public PatientRegistration(PatientRepository repository) {
        this.repository = repository;
    }

    public void register(String patientName) {
        repository.savePatient(patientName);
    }
}

class HospitalBilling {
    private final BillingPolicy policy;

    public HospitalBilling(BillingPolicy policy) {
        this.policy = policy;
    }

    public void printBill(double baseAmount) {
        System.out.println("Final bill: Rs. "
                + policy.calculateBill(baseAmount));
    }
}

public class SRPOCPDemo {
    public static void main(String[] args) {

        PatientRepository repository =
                new InMemoryPatientRepository();

        PatientRegistration registration =
                new PatientRegistration(repository);

        System.out.println("PATIENT REGISTRATION");
        registration.register("Rahul");

        System.out.println("\nSTANDARD BILLING");

        HospitalBilling standard =
                new HospitalBilling(new StandardBillingPolicy());

        standard.printBill(1000);

        System.out.println("\nSENIOR CITIZEN BILLING");

        HospitalBilling senior =
                new HospitalBilling(new SeniorCitizenBillingPolicy());

        senior.printBill(1000);
    }
}
