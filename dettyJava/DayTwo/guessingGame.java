import java.util.Scanner;
public class guessingGame{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		int number = 128;
		for (int count = 0; count >= 0; count++){
			System.out.print("Guess the number: ");
			int guess = input.nextInt();
			if (guess > number){
				System.out.println("Too High");
			}
			if (guess < number){
				System.out.println("Too low");
			}
			if(guess != number){
				System.out.println("Try again");
			}
			if (guess == number){
				System.out.println("Congrats");
				break;
			}
		}
	}
}