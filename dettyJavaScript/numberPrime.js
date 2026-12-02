const prompt = require ("prompt-sync")();
let number = Number(prompt("Enter number: "));
let primeCheck = 0;
for (let index = 1; index <= number; index++){
	if (number % index == 0){
		primeCheck += 1;
	}
}
if (primeCheck == 2){
	console.log("Is a prime");
}
else{
	console.log("Is not a prime");
}