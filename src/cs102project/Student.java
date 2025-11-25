
package cs102project;
import java.util.HashMap;
import java.util.Map;

public class Student extends Person implements Gradable {

    // courseCode -> CourseGrade
    private HashMap<String, CourseGrade> courseGrades;

    public Student(String id, String name) {
        super(id, name);
        this.courseGrades = new HashMap<>();
    }

    public void setCourseGrade(String courseCode, CourseGrade grade) {
        if (courseCode == null || grade == null) return;
        courseCode = courseCode.toUpperCase();
        courseGrades.put(courseCode, grade);
    }

    public void removeCourseGrade(String courseCode) {
        if (courseCode == null) return;
        courseGrades.remove(courseCode.toUpperCase());
    }

    public Map<String, CourseGrade> getCourseGrades() {
        return courseGrades;
    }

    @Override
    public double calculateAverage() {
        if (courseGrades.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (CourseGrade g : courseGrades.values()) {
            sum += g.calculateTotal();
        }
        return sum / courseGrades.size();
    }

    public double calculateGPA() {
        if (courseGrades.isEmpty()) return 0.0;

        double totalPoints = 0;
        for (CourseGrade g : courseGrades.values()) {
            double total = g.calculateTotal();
            totalPoints += convertToGPA(total);
        }

        return totalPoints / courseGrades.size();
    }

    private double convertToGPA(double grade) {
        if (grade >= 95) return 4.0;
        else if (grade >= 90) return 4.0;
        else if (grade >= 85) return 3.5;
        else if (grade >= 80) return 3.0;
        else if (grade >= 75) return 2.5;
        else if (grade >= 70) return 2.0;
        else if (grade >= 65) return 1.5;
        else if (grade >= 60) return 1.0;
        else return 0.0;
    }

    @Override
    public String toString() {
        return "[Student] " + super.toString() +
                " | Courses: " + courseGrades.size() +
                " | Avg: " + String.format("%.2f", calculateAverage()) +
                " | GPA: " + String.format("%.2f", calculateGPA());
    }
}



    
    

