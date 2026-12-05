let count = 0;
for (let number = 0; number <= 100; number++){
	if (number % 5 == 0){
		count += number;
	}
}
console.log(count);