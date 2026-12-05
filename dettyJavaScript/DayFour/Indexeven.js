let sentence = "pineapple"
let count = ""
for (let number = 0; number < sentence.length; number++){
	if (number % 2 == 0) {
		count += sentence[number]
	}
}
console.log(count)