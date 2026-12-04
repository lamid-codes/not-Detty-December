import java.util.Scanner;
public class primeNumber{
	public static void main (String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter number: ");
		int number = input.nextInt();
		int primeCheck = 0;
		for (int index = 1; index <= number; index++){
			if(number % index == 0){
				primeCheck++;
			}
		}
		if (primeCheck == 2){
			System.out.println("Is a prime");
		} else{
			System.out.println("Is not a prime");
		}
		System.out.println(primeCheck);
	}
}