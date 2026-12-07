
interface CourseRegistration {
    void register();
}

interface CourseAssessment {
    void assess();
}

interface CoursePrerequisite {
    void checkPrerequisite();
}

// Regular course needs all three responsibilities
class RegularCourseISP implements CourseRegistration,
        CourseAssessment, CoursePrerequisite {

    public void register() {
        System.out.println("Regular course registered");
    }

    public void assess() {
        System.out.println("Regular course assessment completed");
    }

    public void checkPrerequisite() {
        System.out.println("Regular course prerequisite checked");
    }
}

// Research course needs only registration and prerequisite checking
class ResearchCourseISP implements CourseRegistration,
        CoursePrerequisite {

    public void register() {
        System.out.println("Research course registered");
    }

    public void checkPrerequisite() {
        System.out.println("Research prerequisite checked");
    }
}

public class ISPDemo {

    public static void main(String[] args) {

        System.out.println("REGULAR COURSE");

        RegularCourseISP regular = new RegularCourseISP();

        regular.register();
        regular.assess();
        regular.checkPrerequisite();

        System.out.println("\nRESEARCH COURSE");

        ResearchCourseISP research = new ResearchCourseISP();

        research.register();
        research.checkPrerequisite();

        System.out.println("\nISP TEST COMPLETED");
    }
}
