package ta4.pkg2;

public class TA42 {

    public static void main(String[] args) {
        
        Object[][] studentArr = {
            {"peter", 75, 77}, {"clark", 78, 80}, {"logan", 82, 84}
        };

        System.out.println("Student Grades List");

        for (int i = 0; i < studentArr.length; i++) {                   // matrix for visuals :
            String name = (String) studentArr[i][0];                    // peter    clark   logan
            
            int sumGrades = 0;
            for (int j = 1; j < studentArr[i].length; j++) {            // loop through grades to sum
                sumGrades += (int) studentArr[i][j];                    // 75       77      
            }
            
            double average = sumGrades / (double)(studentArr[i].length - 1);  // to be computed 

            // Display the result
            System.out.print("Name: " + name + "\tGrades: ");
            
            for (int j = 1; j < studentArr[i].length; j++) {            // print each grade
                System.out.print(studentArr[i][j] + " ");
            }
            
            System.out.printf("\tAverage: %.2f%n", average);
        }
    }
}
