package Activity02_BasicCalculator;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in); 
		
		int num1; 
		int num2; 

		
		System.out.println("--Simple Calculator--"); 
		System.out.print("Enter num1 : ");
		num1 = s.nextInt(); 
		System.out.print("Enter num2 : ");
		num2 = s.nextInt();  
		
		System.out.println("Addition : " + (num1 + num2));
		System.out.println("Subtraction : " + (num1 - num2));
		System.out.println("Multiplication : " + (num1 * num2));
		System.out.println("Division : " + (num1 / num2));
		System.out.println("Modulus : " + (num1 % num2));
		}

}
