let letters = ["apple","sand","Basket"];
let account = 0;
for (let index = 0; index < letters.length; index++){
	if (letters[index].length >= 5){
		account += 1;
	}
}
console.log(account);