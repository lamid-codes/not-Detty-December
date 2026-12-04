import java.util.Scanner;
public class PetalCount{ 
	public static boolean petalCounter(int number,int number2){
				if (number % 2 == 0 && number2 % 2 != 0 || number2 % 2 == 0 && number % 2 != 0){
			return true;
		} else {
			return false;
		}
	}
	public static void main(String[] args){
	Scanner input = new Scanner(System.in);
		System.out.print("Enter number of petals: ");
		int number = input.nextInt();
		System.out.print("Enter number of petals: ");
		int number2 = input.nextInt();
		System.out.println(petalCounter(number,number2));
	}
}