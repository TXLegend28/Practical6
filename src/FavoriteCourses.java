import java.util.ArrayList;
import java.util.Scanner;

public class FavoriteCourses {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> courses = new ArrayList<>();

        System.out.println("Enter your favorite undergraduate courses.");
        System.out.println("Type 'done' when you have finished entering courses.\n");

        while (true) {
            System.out.print("Enter a course name (or 'done' to finish): ");
            String course = input.nextLine().trim();

            if (course.equalsIgnoreCase("done")) {
                break;
            }

            if (!course.isEmpty()) {
                courses.add(course);
            }
        }


        System.out.println("Your Favorite Undergraduate Courses:");


        if (courses.isEmpty()) {
            System.out.println("No courses were entered.");
        } else {
            for (int i = 0; i < courses.size(); i++) {
                System.out.println((i + 1) + ". " + courses.get(i));
            }
        }


        System.out.println("\n----------------------------------------");
        System.out.print("If you were to remove one course from the list, which course would it be? ");
        String courseToRemove = input.nextLine().trim();


        boolean removed = false;

        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).equalsIgnoreCase(courseToRemove)) {
                courses.remove(i);
                removed = true;
                break;
            }
        }

        // V. Display the updated list of courses
        System.out.println("Updated List of Courses:");

        if (removed) {
            System.out.println("'" + courseToRemove + "' has been removed.\n");
        } else {
            System.out.println("Course '" + courseToRemove + "' was not found in the list.\n");
        }

        if (courses.isEmpty()) {
            System.out.println("The list is now empty.");
        } else {
            for (int i = 0; i < courses.size(); i++) {
                System.out.println((i + 1) + ". " + courses.get(i));
            }
        }


    }
}