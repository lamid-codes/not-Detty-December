function petalCounter(number,number2){
	if (number % 2 == 0 && number2 % 2 != 0 || number2 % 2 == 0 && number % 2 != 0) {
		return "True";
	} else{
		return "False";
	}
}
console.log(petalCounter(6,5));