
import java.util.*;

public class Student_Grade_Tracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        for (int i = 1; i <= n; i++) {
            System.out.print("\nEnter name of student " + i + ": ");
            String name = sc.nextLine();
            System.out.print("Enter roll number: ");
            int roll = sc.nextInt();

            Student s = new Student(name, roll);

            System.out.print("Enter number of subjects: ");
            int subjects = sc.nextInt();

            for (int j = 1; j <= subjects; j++) {
                System.out.print("Enter marks for subject " + j + ": ");
                int mark = sc.nextInt();
                s.addMark(mark);
            }
            sc.nextLine(); // consume newline
            students.add(s);
        }

        // Display summary report
        System.out.println("\n========== STUDENT SUMMARY REPORT ==========");
        for (Student st : students) {
            st.displayReport();
        }

        sc.close();
    }
}