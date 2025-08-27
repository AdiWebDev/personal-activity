package Activity05_StudentGrade_Array;
import java.util.Scanner;

public class  Activity05_StudentGrade_Array {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        // Ask for number of students
        System.out.print("Enter how many students you want to calculate: ");
        int numStudents = Integer.parseInt(s.nextLine());

        String[] studentNames = new String[numStudents]; 
        double[][] grades = new double[numStudents][5];  // 5 grades each

        // Input Student Names and Grades
        for (int i = 0; i < numStudents; i++) {
            System.out.print("Student name# " + (i + 1) + ": ");
            studentNames[i] = s.nextLine();

            System.out.println("==== Input " + studentNames[i] + "'s grades ====");
            for (int j = 0; j < 5; j++) {
                System.out.print("Grade " + (j + 1) + ": ");
                grades[i][j] = Double.parseDouble(s.nextLine());
            }
        }

        // Display Results
        System.out.println("\n=== Display Student Averages ===");
        for (int i = 0; i < numStudents; i++) {
            double sum = 0;
            for (int j = 0; j < 5; j++) {
                sum += grades[i][j];
            }
            double average = sum / 5;
            System.out.println("Name: " + studentNames[i]);
            System.out.println("Average: " + average);
        }
    }
}
