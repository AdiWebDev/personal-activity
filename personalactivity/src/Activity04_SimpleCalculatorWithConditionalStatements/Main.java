package Activity04_SimpleCalculatorWithConditionalStatements;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		Scanner s = new Scanner (System.in); 
		
		System.out.print("Enter number for num1 : ");
		int num1 = s.nextInt();
		System.out.print("Enter number for num2 : ");
		int num2 = s.nextInt();
		
		while(true) {
			System.out.println("=====Menu=====");
			System.out.println("1.Addition.");
			System.out.println("2.Subtraction.");
			System.out.println("3.Mutliplication.");
			System.out.println("4.Division."); 
			System.out.print("Choice : ");
			int choice = s.nextInt();
			
			switch(choice) {
			case 1: 
				System.out.println("---Addition---");
				System.out.println("Result: " + (num1 + num2));
				
				break;
			case 2: 
				System.out.println("---Substraction---");
				System.out.println("Result: " + (num1 - num2));
				 break;
			case 3: 
				System.out.println("---Multiplication---");
				System.out.println("Result: " + (num1 * num2));
				break;
			case 4: 
				System.out.println("---Division---");
				System.out.println("Result: " + (num1 / num2));
				 break;
			default:
				
				System.out.println("Invalid Input.");
			break;
			}
		}
	
	}

}
