const prompt = require ("prompt-sync")();
let number = 9;
let count = 0;
while (count >= 0){
	guess = Number(prompt("Guess the number: "));
	if (guess > number){
		console.log("Too High");
	}
	if (guess < number){
		console.log("Too low");
	}
	if (guess != number){
		console.log("Try again");
	}
	if (guess == number){
		console.log("Congrats");
		break
	}
	count+=1;
}