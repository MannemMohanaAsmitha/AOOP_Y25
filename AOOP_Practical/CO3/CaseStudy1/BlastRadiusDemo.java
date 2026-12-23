
import java.util.Arrays;
import java.util.List;

class ChangeImpact {
    private final String changeName;
    private final int affectedClasses;
    private final int dependencyDepth;
    private final int dependentModules;
    private final int estimatedHours;

    ChangeImpact(String changeName, int affectedClasses,
                 int dependencyDepth, int dependentModules,
                 int estimatedHours) {
        this.changeName = changeName;
        this.affectedClasses = affectedClasses;
        this.dependencyDepth = dependencyDepth;
        this.dependentModules = dependentModules;
        this.estimatedHours = estimatedHours;
    }

    public void display() {
        System.out.println("Change: " + changeName);
        System.out.println("Affected classes: " + affectedClasses);
        System.out.println("Dependency depth: " + dependencyDepth);
        System.out.println("Dependent modules: " + dependentModules);
        System.out.println("Estimated modification effort: "
                + estimatedHours + " hours");

        int blastRadiusScore =
                affectedClasses * dependencyDepth * dependentModules;

        System.out.println("Blast radius score: " + blastRadiusScore);
        System.out.println();
    }
}

public class BlastRadiusDemo {
    public static void main(String[] args) {

        System.out.println(
                "SMART NAVIGATION SYSTEM - CHANGE BLAST RADIUS");

        List<ChangeImpact> changes = Arrays.asList(
            new ChangeImpact("Change GPS provider", 6, 3, 4, 12),
            new ChangeImpact("Add a new route algorithm", 4, 2, 3, 8)
        );

        for (ChangeImpact impact : changes) {
            impact.display();
        }

        System.out.println(
                "Higher values indicate a wider change impact.");

        System.out.println(
                "The score is a simple comparison measure, "
                + "not a universal standard.");
    }
}
