function duplicate(numbers){
	let count = 0;
	for (let index = 0; index < numbers.length; index++){
		let seen = 0
		for (let inner = 0; inner < index; inner++){
			if (index == inner){
				seen += 1
				count += numbers[index]
			}
			if(seen == 0){
				count += numbers[index]
			}
		}
	}
	return count
}
let main = [1,2,3,4,4,4]
console.log(duplicate(main))
