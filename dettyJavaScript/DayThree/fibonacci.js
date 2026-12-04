let number = [0,1]
let add = 0
while (add < 100){
	console.log(add)
	let number_one = add
	add = number[0] + number[1]
	let number_two = add
	number[0] = number_one
	number[1] = number_two
}