
package cs102project;
import java.util.ArrayList;


public class Course {

    private String code;
    private String title;
    private int maxCapacity;
    private ArrayList<Student> enrolledStudents;

    public Course(String code, String title, int maxCapacity) {
        setCode(code);
        setTitle(title);
        setMaxCapacity(maxCapacity);
        this.enrolledStudents = new ArrayList<>();
    }

    public String getCode() {
        return code;
    }

    public final void setCode(String code) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("Course code cannot be empty");
        }
        this.code = code.trim().toUpperCase();
    }

    public String getTitle() {
        return title;
    }

    public final void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Course title cannot be empty");
        }
        this.title = title.trim();
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public final void setMaxCapacity(int maxCapacity) {
        if (maxCapacity <= 0) {
            throw new IllegalArgumentException("Max capacity must be > 0");
        }
        this.maxCapacity = maxCapacity;
    }

    public ArrayList<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    public boolean isFull() {
        return enrolledStudents.size() >= maxCapacity;
    }

    public boolean enrollStudent(Student s) {
        if (s == null) return false;
        if (isFull()) {
            System.out.println("ERROR: Course is full: " + code);
            return false;
        }
        if (enrolledStudents.contains(s)) {
            System.out.println("WARN: Student already enrolled in " + code);
            return false;
        }
        enrolledStudents.add(s);
        return true;
    }

    public boolean removeStudent(Student s) {
        return enrolledStudents.remove(s);
    }

    @Override
    public String toString() {
        return "[Course] " + code + " - " + title +
                " | Capacity: " + enrolledStudents.size() + "/" + maxCapacity;
    }
}






