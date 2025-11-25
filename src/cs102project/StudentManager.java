
package cs102project;
 import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


public class StudentManager {

    private ArrayList<Student> students;
    private HashMap<String, Course> courses;

    public StudentManager() {
        students = new ArrayList<>();
        courses = new HashMap<>();
    }

    // ====== Students ======

    public void addStudent(String id, String name) {
        if (findStudentById(id) != null) {
            System.out.println("ERROR: Student with this ID already exists.");
            return;
        }
        Student s = new Student(id, name);
        students.add(s);
        System.out.println("OK: Student added: " + s);
    }

    public Student findStudentById(String id) {
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }

    public boolean removeStudent(String id) {
        Student s = findStudentById(id);
        if (s != null) {
            for (Course c : courses.values()) {
                c.removeStudent(s);
            }
            return students.remove(s);
        }
        return false;
    }

    public void listStudents() {
        if (students.isEmpty()) {
            System.out.println("No students yet.");
            return;
        }

        for (Student s : students) {
            System.out.println(s);

            if (s.getCourseGrades().isEmpty()) {
                System.out.println("   No courses/grades yet.");
            } else {
                for (Map.Entry<String, CourseGrade> entry : s.getCourseGrades().entrySet()) {
                    String courseCode = entry.getKey();
                    CourseGrade cg = entry.getValue();
                    double total = cg.calculateTotal();
                    String letter = getLetterGrade(total);

                    Course c = findCourseByCode(courseCode);
                    String courseTitle = (c != null) ? c.getTitle() : "Unknown";

                    System.out.println("   - " + courseCode + " (" + courseTitle + "): "
                            + String.format("%.2f", total) + " (" + letter + ")");
                }
            }
        }
    }

    // ====== Courses ======

    public void addCourse(String code, String title, int maxCapacity) {
        code = code.toUpperCase();
        if (courses.containsKey(code)) {
            System.out.println("ERROR: Course with this code already exists.");
            return;
        }
        Course c = new Course(code, title, maxCapacity);
        courses.put(code, c);
        System.out.println("OK: Course added: " + c);
    }

    public Course findCourseByCode(String code) {
        if (code == null) return null;
        return courses.get(code.toUpperCase());
    }

    public void listCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses yet.");
            return;
        }
        for (Course c : courses.values()) {
            System.out.println(c);
        }
    }

    // ====== Enrollment & Grades ======

    public void enrollStudentInCourse(String studentId, String courseCode) {
        Student s = findStudentById(studentId);
        if (s == null) {
            System.out.println("ERROR: Student not found.");
            return;
        }
        Course c = findCourseByCode(courseCode);
        if (c == null) {
            System.out.println("ERROR: Course not found.");
            return;
        }
        if (c.enrollStudent(s)) {
            System.out.println("OK: Enrolled " + s.getName() + " in " + c.getCode());
        }
    }

    // إضافة/تحديث درجات مكوّنة
    public void addGrade(String studentId, String courseCode,
                         double finalExam, double midterm,
                         double project, double quizzes,
                         double assignments, double attendance) {

        Student s = findStudentById(studentId);
        if (s == null) {
            System.out.println("ERROR: Student not found.");
            return;
        }

        Course c = findCourseByCode(courseCode);
        if (c == null) {
            System.out.println("ERROR: Course not found.");
            return;
        }

        // لا تسجّل الطالب تلقائيًا إن لم يكن مسجلاً
        if (!c.getEnrolledStudents().contains(s)) {
            System.out.println("ERROR: Student is not enrolled in this course. Enroll the student first.");
            return;
        }

        if (finalExam < 0 || finalExam > CourseGrade.MAX_FINAL) {
            System.out.println("ERROR: FINAL must be between 0 and " + CourseGrade.MAX_FINAL);
            return;
        }
        if (midterm < 0 || midterm > CourseGrade.MAX_MIDTERM) {
            System.out.println("ERROR: MIDTERM must be between 0 and " + CourseGrade.MAX_MIDTERM);
            return;
        }
        if (project < 0 || project > CourseGrade.MAX_PROJECT) {
            System.out.println("ERROR: PROJECT must be between 0 and " + CourseGrade.MAX_PROJECT);
            return;
        }
        if (quizzes < 0 || quizzes > CourseGrade.MAX_QUIZZES) {
            System.out.println("ERROR: QUIZZES must be between 0 and " + CourseGrade.MAX_QUIZZES);
            return;
        }
        if (assignments < 0 || assignments > CourseGrade.MAX_ASSIGNMENTS) {
            System.out.println("ERROR: HOMEWORK must be between 0 and " + CourseGrade.MAX_ASSIGNMENTS);
            return;
        }
        if (attendance < 0 || attendance > CourseGrade.MAX_ATTENDANCE) {
            System.out.println("ERROR: ATTENDANCE must be between 0 and " + CourseGrade.MAX_ATTENDANCE);
            return;
        }

        CourseGrade cg = new CourseGrade(finalExam, midterm, project,
                                         quizzes, assignments, attendance);

        s.setCourseGrade(c.getCode(), cg);

        double total = cg.calculateTotal();
        System.out.println("OK: Grade components saved. Total = "
                + String.format("%.2f", total) + " / 100");
    }

    public void printStudentReport(String studentId) {
        Student s = findStudentById(studentId);
        if (s == null) {
            System.out.println("ERROR: Student not found.");
            return;
        }
        System.out.println("===== Student Report =====");
        System.out.println(s);

        if (s.getCourseGrades().isEmpty()) {
            System.out.println("No courses/grades yet.");
        } else {
            for (Map.Entry<String, CourseGrade> entry : s.getCourseGrades().entrySet()) {
                String courseCode = entry.getKey();
                CourseGrade cg = entry.getValue();
                Course c = findCourseByCode(courseCode);
                String courseTitle = (c != null) ? c.getTitle() : "Unknown";

                double total = cg.calculateTotal();
                String letter = getLetterGrade(total);

                System.out.println(courseCode + " - " + courseTitle + " : "
                        + String.format("%.2f", total) + " / 100 (" + letter + ")");

                System.out.println("   Final: " + cg.getFinalExam() + " / " + CourseGrade.MAX_FINAL
                        + ", Midterm: " + cg.getMidterm() + " / " + CourseGrade.MAX_MIDTERM
                        + ", Project: " + cg.getProject() + " / " + CourseGrade.MAX_PROJECT
                        + ", Quizzes: " + cg.getQuizzes() + " / " + CourseGrade.MAX_QUIZZES
                        + ", Homework: " + cg.getAssignments() + " / " + CourseGrade.MAX_ASSIGNMENTS
                        + ", Attendance: " + cg.getAttendance() + " / " + CourseGrade.MAX_ATTENDANCE);
            }
        }
        System.out.println("==========================");
    }

    public void removeStudentFromCourse(String studentId, String courseCode) {
        Student s = findStudentById(studentId);
        if (s == null) {
            System.out.println("ERROR: Student not found.");
            return;
        }

        Course c = findCourseByCode(courseCode);
        if (c == null) {
            System.out.println("ERROR: Course not found.");
            return;
        }

        if (c.getEnrolledStudents().contains(s)) {
            c.removeStudent(s);
            s.removeCourseGrade(courseCode);
            System.out.println("OK: Student removed from course and grades deleted.");
        } else {
            System.out.println("WARN: Student is not enrolled in this course.");
        }
    }

    private String getLetterGrade(double g) {
        if (g >= 95) return "A+";
        else if (g >= 90) return "A";
        else if (g >= 85) return "B+";
        else if (g >= 80) return "B";
        else if (g >= 75) return "C+";
        else if (g >= 70) return "C";
        else if (g >= 65) return "D+";
        else if (g >= 60) return "D";
        else return "F";
    }
}




