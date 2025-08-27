package Acitivty03_OddOrEven;
import java.util.Scanner;
public class main {

	public static void main(String[] args) {
		int num1; 
		int result; 
		
		Scanner s = new Scanner(System.in);
		System.out.println("--Odd or Even--");
		System.out.print("Enter a number : ");
		num1 = s.nextInt();
		
		result = num1 % 2;  
		if(result == 0)System.out.println(num1 + " is Even");
		else System.out.println(num1 + " is Odd");
		
	}

}
