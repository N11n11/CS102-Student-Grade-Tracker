
package cs102project;
 import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Random;   // 👈 هذه هي اللي ناقصة


public class GradeTrackerApp {

    private static final String ADMIN_PASSWORD = "admin123";

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        boolean exit = false;

        while (!exit) {
            printMainMenu();
            int choice = readInt(in, "Enter your choice: ");

            switch (choice) {
                case 1:
                    handleStudentLogin(in, manager);
                    break;
                case 2:
                    handleAdminLogin(in, manager);
                    break;
                case 3:
                    System.out.println("Exiting system... Goodbye!");
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
            System.out.println();
        }

        in.close();
    }

    // =================== MENUS ===================

    private static void printMainMenu() {
        System.out.println();
        System.out.println("===== Student Grade Tracker =====");
        System.out.println("1. Student Login");
        System.out.println("2. Admin Login");
        System.out.println("3. Exit");
        System.out.println("=================================");
    }

    private static void printStudentMenu() {
        System.out.println();
        System.out.println("===== Student Menu =====");
        System.out.println("1. View My Report");
        System.out.println("2. Add (Enroll) Course");
        System.out.println("3. Drop Course");
        System.out.println("4. Logout");
        System.out.println("========================");
    }

    private static void printAdminMenu() {
        System.out.println();
        System.out.println("===== Admin Menu =====");
        System.out.println("1. Add Student");
        System.out.println("2. Add Course");
        System.out.println("3. Enroll Student in Course");
        System.out.println("4. Add/Update Grade");
        System.out.println("5. List All Students & Courses");
        System.out.println("6. Logout");
        System.out.println("======================");
    }

    // =================== LOGIN HANDLERS ===================

    private static void handleStudentLogin(Scanner in, StudentManager manager) {

        if (!verifyNotRobot(in)) {
            System.out.println("Verification failed. Student login cancelled.");
            return;
        }

        System.out.print("Enter your Student ID: ");
        String sid = in.nextLine();

        Student s = manager.findStudentById(sid);
        if (s == null) {
            System.out.println("Student not found. Check your ID.");
            return;
        }

        System.out.println("Welcome, " + s.getName() + "!");

        boolean logout = false;

        while (!logout) {
            printStudentMenu();
            int choice = readInt(in, "Enter your choice: ");

            switch (choice) {
                case 1:
                    System.out.println();
                    System.out.println("Your Report:");
                    manager.printStudentReport(s.getId());
                    break;

                case 2:
                    System.out.print("Enter course code to enroll: ");
                    String ccodeEnroll = in.nextLine();
                    manager.enrollStudentInCourse(s.getId(), ccodeEnroll);
                    break;

                case 3:
                    System.out.print("Enter course code to drop: ");
                    String ccodeDrop = in.nextLine();
                    manager.removeStudentFromCourse(s.getId(), ccodeDrop);
                    break;

                case 4:
                    System.out.println("Logging out...");
                    logout = true;
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
            System.out.println();
        }
    }

    private static void handleAdminLogin(Scanner in, StudentManager manager) {

        if (!verifyNotRobot(in)) {
            System.out.println("Verification failed. Admin login cancelled.");
            return;
        }

        System.out.print("Enter admin password: ");
        String pass = in.nextLine();

        if (!ADMIN_PASSWORD.equals(pass)) {
            System.out.println("Wrong password. Access denied.");
            return;
        }

        System.out.println("Admin login successful.");
        boolean logout = false;

        while (!logout) {
            printAdminMenu();
            int choice = readInt(in, "Enter your choice: ");

            switch (choice) {
                case 1:
                    System.out.print("Enter student ID: ");
                    String sid = in.nextLine();
                    System.out.print("Enter student name: ");
                    String sname = in.nextLine();
                    manager.addStudent(sid, sname);
                    break;

                case 2:
                    System.out.print("Enter course code: ");
                    String ccode = in.nextLine();
                    System.out.print("Enter course title: ");
                    String ctitle = in.nextLine();
                    int cap = readInt(in, "Enter max capacity: ");
                    manager.addCourse(ccode, ctitle, cap);
                    break;

                case 3:
                    System.out.print("Enter student ID: ");
                    String sid2 = in.nextLine();
                    System.out.print("Enter course code: ");
                    String ccode2 = in.nextLine();
                    manager.enrollStudentInCourse(sid2, ccode2);
                    break;

                case 4:
                    System.out.print("Enter student ID: ");
                    String sid3 = in.nextLine();
                    System.out.print("Enter course code: ");
                    String ccode3 = in.nextLine();

                    double finalExam   = readDouble(in, "Enter FINAL exam (0–40): ");
                    double midterm     = readDouble(in, "Enter MIDTERM exam (0–30): ");
                    double project     = readDouble(in, "Enter PROJECT grade (0–10): ");
                    double quizzes     = readDouble(in, "Enter QUIZZES grade (0–10): ");
                    double assignments = readDouble(in, "Enter HOMEWORK grade (0–5): ");
                    double attendance  = readDouble(in, "Enter ATTENDANCE grade (0–5): ");

                    manager.addGrade(sid3, ccode3,
                                     finalExam, midterm,
                                     project, quizzes,
                                     assignments, attendance);
                    break;

                case 5:
                    System.out.println();
                    System.out.println("All Students:");
                    manager.listStudents();
                    System.out.println();
                    System.out.println("All Courses:");
                    manager.listCourses();
                    break;

                case 6:
                    System.out.println("Logging out admin...");
                    logout = true;
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

            System.out.println();
        }
    }

    // =================== NOT ROBOT CHECK ===================

    private static boolean verifyNotRobot(Scanner in) {
        String chars = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
        Random random = new Random();
        StringBuilder code = new StringBuilder();

        for (int i = 0; i < 5; i++) {
            int index = random.nextInt(chars.length());
            code.append(chars.charAt(index));
        }

        System.out.println();
        System.out.println("=== Human Verification ===");
        System.out.println("Type this code exactly as shown:");
        System.out.println("CODE: " + code);
        System.out.print("Enter code: ");

        String userInput = in.nextLine().trim().toUpperCase();

        if (userInput.equals(code.toString())) {
            System.out.println("Verification passed.");
            return true;
        } else {
            System.out.println("Wrong code. Verification failed.");
            return false;
        }
    }

    // =================== INPUT HELPERS ===================

    private static int readInt(Scanner in, String message) {
        while (true) {
            try {
                System.out.print(message);
                int value = in.nextInt();
                in.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid integer number.");
                in.nextLine();
            }
        }
    }

    private static double readDouble(Scanner in, String message) {
        while (true) {
            try {
                System.out.print(message);
                double value = in.nextDouble();
                in.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number.");
                in.nextLine();
            }
        }
    }
}





