import java.util.ArrayList;
import java.util.Scanner;

public class FavoriteCourses {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> courses = new ArrayList<>();

        System.out.println("=== Favorite Undergraduate Courses ===");
        System.out.println("Enter your favorite undergraduate courses.");
        System.out.println("Type 'done' when you are finished.\n");

        int count = 1;
        while (true) {
            System.out.printf("Course %d: ", count);
            String course = scanner.nextLine().trim();

            if (course.equalsIgnoreCase("done")) {
                break;
            }

            if (!course.isEmpty()) {
                courses.add(course);
                count++;
            } else {
                System.out.println("Course name cannot be empty. Please try again.");
            }
        }

        // Display results
        System.out.println("\n=== Your Favorite Undergraduate Courses ===");
        if (courses.isEmpty()) {
            System.out.println("No courses entered.");
        } else {
            for (int i = 0; i < courses.size(); i++) {
                System.out.printf("%d. %s%n", (i + 1), courses.get(i));
            }
            System.out.println("\nTotal number of favorite courses: " + courses.size());
        }

      
    }
}