
interface Reportable {
    void generateReport();
}

interface Scannable {
    void performScan();
}

interface SampleTestable {
    void performSampleTest();
}

abstract class MedicalService {
    public abstract void performService();
}

class XRayService extends MedicalService
        implements Reportable, Scannable {

    @Override
    public void performService() {
        System.out.println("X-Ray medical service performed");
    }

    @Override
    public void generateReport() {
        System.out.println("X-Ray report generated");
    }

    @Override
    public void performScan() {
        System.out.println("X-Ray scan completed");
    }
}

class BloodTestService extends MedicalService
        implements Reportable, SampleTestable {

    @Override
    public void performService() {
        System.out.println("Blood test medical service performed");
    }

    @Override
    public void generateReport() {
        System.out.println("Blood test report generated");
    }

    @Override
    public void performSampleTest() {
        System.out.println("Blood sample tested");
    }
}

public class LSP_ISPDemo {

    public static void provideMedicalService(MedicalService service) {
        service.performService();
    }

    public static void main(String[] args) {

        MedicalService xray = new XRayService();
        MedicalService bloodTest = new BloodTestService();

        System.out.println("LISKOV SUBSTITUTION PRINCIPLE");

        provideMedicalService(xray);
        provideMedicalService(bloodTest);

        System.out.println("\nINTERFACE SEGREGATION PRINCIPLE");

        XRayService xrayService = new XRayService();
        xrayService.performScan();
        xrayService.generateReport();

        BloodTestService bloodService = new BloodTestService();
        bloodService.performSampleTest();
        bloodService.generateReport();
    }
}
