const prompt = require("prompt-sync")();
let enter = 0;
let balance = 1000;
let deposit;
let withdraw;
while (enter != 9){
	let menu = `
		1. Deposit
		2. Withdraw
		3. Check Balance
		enter 9 to exit
		`; 
		console.log(menu);
		let menuOption = Number(prompt());
		switch (menuOption){
			case 1 : {
				process.stdout.write("\nEnter Deposit amount: ");
				deposit = Number(prompt());
				balance += deposit;
				console.log("\nDeposited");
				break;
			}
			case 2 :{ 
				process.stdout.write("Enter withdawal amount: ");
				withdraw = Number(prompt());
				if (withdraw <= balance){
					balance -= withdraw;
					console.log("\nWithdrawal is successful");	
				} else{
					console.log("\nInsufficient Balance");
				}
				break;
			}
			case 3 : {
				console.log("Your balance is "+ balance + " Naira");
				break;
			}
			case 9 : {
				enter = 9;
				console.log("\nExit");
				break;
			} 
		}
}