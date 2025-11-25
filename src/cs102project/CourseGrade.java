
package cs102project;


public class CourseGrade {

    private double finalExam;     // max 40
    private double midterm;       // max 30
    private double project;       // max 10
    private double quizzes;       // max 10
    private double assignments;   // max 5
    private double attendance;    // max 5

    public static final double MAX_FINAL = 40.0;
    public static final double MAX_MIDTERM = 30.0;
    public static final double MAX_PROJECT = 10.0;
    public static final double MAX_QUIZZES = 10.0;
    public static final double MAX_ASSIGNMENTS = 5.0;
    public static final double MAX_ATTENDANCE = 5.0;

    public CourseGrade(double finalExam, double midterm,
                       double project, double quizzes,
                       double assignments, double attendance) {
        this.finalExam = finalExam;
        this.midterm = midterm;
        this.project = project;
        this.quizzes = quizzes;
        this.assignments = assignments;
        this.attendance = attendance;
    }

    public double getFinalExam() {
        return finalExam;
    }

    public double getMidterm() {
        return midterm;
    }

    public double getProject() {
        return project;
    }

    public double getQuizzes() {
        return quizzes;
    }

    public double getAssignments() {
        return assignments;
    }

    public double getAttendance() {
        return attendance;
    }

    // المجموع النهائي من 100
    public double calculateTotal() {
        return finalExam + midterm + project + quizzes + assignments + attendance;
    }
}



