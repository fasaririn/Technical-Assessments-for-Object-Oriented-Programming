package gradingprogram;
import java.util.Scanner;

class StudentRecord {
    private int q1;    
    private int q2;     
    private int mid;   
    private int fe;  

    private double overall;
    private String feLetterGrade;   

    public void inputScores() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\nEnter Student Scores:");

        System.out.print("Enter Quiz 1 score (max 10): ");
        this.q1 = scanner.nextInt();

        System.out.print("Enter Quiz 2 score (max 10): ");
        this.q2 = scanner.nextInt();

        System.out.print("Enter Midterm score (max 100): ");
        this.mid = scanner.nextInt();

        System.out.print("Enter Final Exam score (max 100): ");
        this.fe = scanner.nextInt();
    }

    //display
    public void outputRecord() {
        System.out.println("\n--- Student Grade Report ---");
        System.out.println("Quiz 1 Score: " + this.q1 + "/10");
        System.out.println("Quiz 2 Score: " + this.q2 + "/10");
        System.out.println("Midterm Exam Score: " + this.mid + "/100");
        System.out.println("Final Exam Score: " + this.fe + "/100");
        System.out.printf("Overall Numeric Score: %.2f\n", this.overall);
        System.out.println("Final Letter Grade: " + this.feLetterGrade);
        System.out.println("----------------------------");
    }
    
    //compute for ave
    private void computeOverall() {
      
        double totalQuizPoints = this.q1 + this.q2;
        double normalizedQuizScore = (totalQuizPoints / 20.0) * 100.0;
        
        
        double feWeight = this.fe * 0.50;
        double midWeight = this.mid * 0.25;
        double quizWeight = normalizedQuizScore * 0.25;

        this.overall = feWeight + midWeight + quizWeight;
    }
// compute for letter grade
    private String determineLetterGrade() {
        double score = this.overall;
        
        if (score >= 90) {
            return "A";
        } else if (score >= 80) {
            return "B";
        } else if (score >= 70) {
            return "C";
        } else if (score >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    // compute and set
    public void computeAndSetGrades() {
        computeOverall();
        this.feLetterGrade = determineLetterGrade();
    }
}

//main 
public class GradingProgram {
    public static void main(String[] args) {
        System.out.println("Grading Program");

        StudentRecord student1 = new StudentRecord();
        // ask user input
        student1.inputScores();
        // compute and set
        student1.computeAndSetGrades();
        // display        
        student1.outputRecord();
    }
}