import java.util.Scanner;
	public class ATMSimulator{
		public static void main (String [] args){
			Scanner input = new Scanner (System.in);
			int enter = 0;
			int balance = 1000;
			int deposit;
			int withdraw;
			while (enter != 9){
				String menu = """
				1. Deposit
				2. Withdraw
				3. Check Balance
				enter 9 to exit
				"""; 
				System.out.println(menu);
				int menuOption = input.nextInt();
				switch (menuOption){
					case 1 -> {
						System.out.print("\nEnter Deposit amount: ");
						deposit = input.nextInt();
						balance += deposit;
						System.out.println("\nDeposited");
					}
					case 2 -> { 
						System.out.print("Enter withdawal amount: ");
						withdraw = input.nextInt();
						if (withdraw<=balance){
							balance -= withdraw;
							System.out.println("\nWithdrawal Successful!!");
							
							}
						else{
						      System.out.println("\nInsufficient Balance");
						}
					}
					case 3 -> {
						System.out.println("Your balance is "+ balance + " Naira");
					}
					case 9 -> {
						enter = 9;
						System.out.println("\nExiting Application...");
					} 
			}
		}
	}
}