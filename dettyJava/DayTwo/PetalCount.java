import java.util.Scanner;
public class PetalCount{ 
	public static boolean petalCounter(boolean digit, boolean newnumber){
		Scanner input = new Scanner(System.in);
			System.out.print("Enter number of petals: ");
			int number = input.nextInt();
			System.out.print("Enter number of petals: ");
			int number2 = input.nextInt();
			if (number % 2 == 0 && number2 % 2 != 0){
				return "true";
			} else if(number2 % 2 == 0 && number % 2 != 0){
				return "true";
			} else{
				return "true";
			}
	}
	public static void main(int[] args){
	System.out.println(petalCounter(6,7));
	}
}