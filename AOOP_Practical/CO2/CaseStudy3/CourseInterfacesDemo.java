
interface Registerable {
    void registerStudent(String studentName);
}

interface Assessable {
    void conductAssessment();
}

interface PrerequisiteCheckable {
    boolean checkPrerequisite(int marks);
}

class RegularCourse implements Registerable, Assessable,
        PrerequisiteCheckable {

    public void registerStudent(String studentName) {
        System.out.println(studentName + " registered successfully");
    }

    public void conductAssessment() {
        System.out.println("Regular course assessment conducted");
    }

    public boolean checkPrerequisite(int marks) {
        return marks >= 40;
    }
}

class ResearchCourse implements Registerable,
        PrerequisiteCheckable {

    public void registerStudent(String studentName) {
        System.out.println(studentName + " registered for research");
    }

    public boolean checkPrerequisite(int marks) {
        return marks >= 75;
    }
}

public class CourseInterfacesDemo {

    public static void main(String[] args) {

        RegularCourse regular = new RegularCourse();

        System.out.println("REGULAR COURSE");
        regular.registerStudent("Rahul");
        regular.conductAssessment();

        if (regular.checkPrerequisite(60)) {
            System.out.println("Prerequisite satisfied");
        } else {
            System.out.println("Prerequisite not satisfied");
        }

        System.out.println("\nRESEARCH COURSE");

        ResearchCourse research = new ResearchCourse();

        research.registerStudent("Amit");

        if (research.checkPrerequisite(80)) {
            System.out.println("Research prerequisite satisfied");
        } else {
            System.out.println("Research prerequisite not satisfied");
        }
    }
}
