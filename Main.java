import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Scores");
            System.out.println("5. Display Class Average");
            System.out.println("6. Display Highest Grade");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");

            while (!input.hasNextInt()) {
                System.out.println("Invalid input.");
                input.next();
            }

            choice = input.nextInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateScores();
                    break;

                case 5:
                    classAverage();
                    break;

                case 6:
                    highestGrade();
                    break;

                case 7:
                    System.out.println("Program Ended.");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 7);

        input.close();
    }

    public static void addStudent() {

        input.nextLine();

        System.out.print("Student ID: ");
        String id = input.nextLine();

        System.out.print("Name: ");
        String name = input.nextLine();

        System.out.print("Age: ");
        int age = input.nextInt();

        System.out.print("Assignment Score: ");
        double assignment = input.nextDouble();

        System.out.print("Midterm Score: ");
        double midterm = input.nextDouble();

        System.out.print("Final Exam Score: ");
        double finalExam = input.nextDouble();

        students.add(new Student(id, name, age,
                assignment, midterm, finalExam));

        System.out.println("Student Added.");
    }

    public static void viewStudents() {

        if (students.isEmpty()) {

            System.out.println("No Students Found.");
            return;
        }

        for (Student s : students) {

            System.out.println("--------------------------");
            System.out.println(s);
        }
    }

    public static void searchStudent() {

        input.nextLine();

        System.out.print("Enter Student ID: ");

        String id = input.nextLine();

        for (Student s : students) {

            if (s.getStudentID().equals(id)) {

                System.out.println(s);
                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    public static void updateScores() {

        input.nextLine();

        System.out.print("Enter Student ID: ");

        String id = input.nextLine();

        for (Student s : students) {

            if (s.getStudentID().equals(id)) {

                System.out.print("New Assignment Score: ");
                s.setAssignmentScore(input.nextDouble());

                System.out.print("New Midterm Score: ");
                s.setMidtermScore(input.nextDouble());

                System.out.print("New Final Exam Score: ");
                s.setFinalExamScore(input.nextDouble());

                System.out.println("Scores Updated.");
                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    public static void classAverage() {

        if (students.isEmpty()) {

            System.out.println("No Students.");
            return;
        }

        double total = 0;

        for (Student s : students) {

            total += s.calculateFinalGrade();
        }

        System.out.printf("Class Average: %.2f%n",
                total / students.size());
    }

    public static void highestGrade() {

        if (students.isEmpty()) {

            System.out.println("No Students.");
            return;
        }

        Student highest = students.get(0);

        for (Student s : students) {

            if (s.calculateFinalGrade() >
                    highest.calculateFinalGrade()) {

                highest = s;
            }
        }

        System.out.println("\nTop Student");
        System.out.println(highest);
    }
}