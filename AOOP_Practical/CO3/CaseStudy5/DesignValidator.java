
public class DesignValidator {

    public static void validate(Class<?> clazz) {

        SingleResponsibility annotation =
            clazz.getAnnotation(SingleResponsibility.class);

        if (annotation == null ||
            annotation.value().trim().isEmpty()) {

            throw new IllegalStateException(
                "Design rule violated: " + clazz.getName()
            );
        }

        System.out.println(clazz.getSimpleName()
            + " passed validation");
    }

    public static void main(String[] args) {
        validate(PatientService.class);
    }
}