package Activity03_ABCDEF;
import java.util.Scanner; 
public class main {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in); 
		System.out.println("==ABC==");
		System.out.print("Enter char : ");
		String food = null;
		String foodgroup = null;
		char choice =  Character.toUpperCase(s.nextLine().charAt(0));
		switch(choice) {
		case 'A': 
			System.out.println("You choosed Apple");
			System.out.print("What food group is apple? "); 
			foodgroup = s.nextLine();
			food = "Apple";
			break;
		case 'B': 
			System.out.println("You choosed Broccoli");
			System.out.print("What food group is Broccoli? "); 
			foodgroup = s.nextLine();
			food = "Broccoli";
			break;
		case 'C': 
			System.out.println("You choosed Cake");
			System.out.print("What food group is Cake? "); 
			foodgroup = s.nextLine();
			food = "Cake";
			break;
		default: 
			System.out.println("Invalid");
			break;
		} 
		System.out.println(food + " is a " + foodgroup);
		
		
	}

}
