
sealed abstract class UniversityCourse
        permits RegularCourseType, LabCourseType,
                ElectiveCourseType, ResearchCourseType {

    String courseName;

    UniversityCourse(String courseName) {
        this.courseName = courseName;
    }

    abstract void displayCourse();
}

final class RegularCourseType extends UniversityCourse {

    RegularCourseType(String name) {
        super(name);
    }

    void displayCourse() {
        System.out.println("Regular Course: " + courseName);
    }
}

final class LabCourseType extends UniversityCourse {

    LabCourseType(String name) {
        super(name);
    }

    void displayCourse() {
        System.out.println("Lab Course: " + courseName);
    }
}

final class ElectiveCourseType extends UniversityCourse {

    ElectiveCourseType(String name) {
        super(name);
    }

    void displayCourse() {
        System.out.println("Elective Course: " + courseName);
    }
}

final class ResearchCourseType extends UniversityCourse {

    ResearchCourseType(String name) {
        super(name);
    }

    void displayCourse() {
        System.out.println("Research Course: " + courseName);
    }
}

public class SealedCourseDemo {

    public static void main(String[] args) {

        UniversityCourse[] courses = {
            new RegularCourseType("Java Programming"),
            new LabCourseType("Database Lab"),
            new ElectiveCourseType("Artificial Intelligence"),
            new ResearchCourseType("Machine Learning")
        };

        System.out.println("UNIVERSITY COURSE DETAILS");

        for (UniversityCourse course : courses) {
            course.displayCourse();
        }
    }
}
