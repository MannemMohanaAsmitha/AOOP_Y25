
interface CourseService {
    void displayCourse();
    void calculateFee();
}

class RegularCourseService implements CourseService {

    public void displayCourse() {
        System.out.println("Regular Course");
    }

    public void calculateFee() {
        System.out.println("Fee: Rs. 5000");
    }
}

class LabCourseService implements CourseService {

    public void displayCourse() {
        System.out.println("Lab Course");
    }

    public void calculateFee() {
        System.out.println("Fee: Rs. 7000");
    }
}

// New course added without changing existing classes
class OnlineCourseService implements CourseService {

    public void displayCourse() {
        System.out.println("Online Course");
    }

    public void calculateFee() {
        System.out.println("Fee: Rs. 3000");
    }
}

public class CostOfChangeDemo {

    public static void main(String[] args) {

        CourseService[] courses = {
            new RegularCourseService(),
            new LabCourseService(),
            new OnlineCourseService()
        };

        System.out.println("UNIVERSITY COURSE SYSTEM");

        for (CourseService course : courses) {

            System.out.println("----------------");

            course.displayCourse();
            course.calculateFee();
        }

        System.out.println("\nNEW COURSE ADDED SUCCESSFULLY");
    }
}
