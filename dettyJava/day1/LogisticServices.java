import java.util.Scanner;
public class LogisticServices{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter: ");
		int number = input.nextInt();
		int totalAmount = 0;
		int basePay = 5000;
		if (number > 0 && number < 50){
			totalAmount = number * 160 + basePay;
			System.out.println("Wage for the day is " + totalAmount);
		} else if (number >= 50 && number <= 59){
			totalAmount = number * 200 + basePay;
			System.out.println("Wage for the day is " + totalAmount);
		} else if (number >= 60 && number <= 69){
			totalAmount = number * 250 + basePay;
			System.out.println("Wage for the day is " + totalAmount);
		} else if (number >= 70){
			totalAmount = number * 500 + basePay;
			System.out.println("Wage for the day is " + totalAmount);
		} else {
			System.out.println("No pay");
		}
		//return totalAmount;
	}
	public static int Logistics (int digit){
		logisticServices(56);
		System.out.println();
	}
}