function Logistic(number){
const prompt = require ("prompt-sync")();
number = Number(prompt("Enter number: "));
let totalAmount = 0
let basePay = 5000
if (number > 0 && number < 50){
	totalAmount = number * 160 + basePay;
	console.log("Wage for the day is ", totalAmount);
}else if (number >= 50 && number <= 59){
	totalAmount = number * 200 + basePay;
	console.log("Wage for the day is ", totalAmount);
}else if (number >= 60 && number <= 69){
	totalAmount = number * 250 + basePay;
	console.log("Wage for the day is ", totalAmount);
}else if (number >= 70){
	totalAmount = number * 500 + basePay
	console.log("Wage for the day is ", totalAmount);
}else{
	console.log("No pay");
}
return totalAmount;
}
console.log(Logistic(5))