
interface CourseInfo {
    void displayDetails();
}

// Abstract class
abstract class AbstractCourse implements CourseInfo {

    String courseName;
    int courseId;

    AbstractCourse(String courseName, int courseId) {
        this.courseName = courseName;
        this.courseId = courseId;
    }

    abstract void calculateFee();

    public void displayDetails() {
        System.out.println("Course Name: " + courseName);
        System.out.println("Course ID: " + courseId);
    }
}

// Sealed class
sealed abstract class Course extends AbstractCourse
    permits RegularCourse, LabCourse, ElectiveCourse, ResearchCourse {

    Course(String courseName, int courseId) {
        super(courseName, courseId);
    }
}

// Permitted subclasses
final class RegularCourse extends Course {

    RegularCourse(String name, int id) {
        super(name, id);
    }

    void calculateFee() {
        System.out.println("Regular Course Fee: Rs. 5000");
    }
}

final class LabCourse extends Course {

    LabCourse(String name, int id) {
        super(name, id);
    }

    void calculateFee() {
        System.out.println("Lab Course Fee: Rs. 7000");
    }
}

final class ElectiveCourse extends Course {

    ElectiveCourse(String name, int id) {
        super(name, id);
    }

    void calculateFee() {
        System.out.println("Elective Course Fee: Rs. 4000");
    }
}

final class ResearchCourse extends Course {

    ResearchCourse(String name, int id) {
        super(name, id);
    }

    void calculateFee() {
        System.out.println("Research Course Fee: Rs. 10000");
    }
}

// Main class
public class CourseTypesDemo {

    public static void main(String[] args) {

        Course[] courses = {
            new RegularCourse("Java Programming", 101),
            new LabCourse("Java Lab", 102),
            new ElectiveCourse("Artificial Intelligence", 103),
            new ResearchCourse("Machine Learning Research", 104)
        };

        for (Course course : courses) {

            System.out.println("\n----------------");

            course.displayDetails();
            course.calculateFee();
        }
    }
}
