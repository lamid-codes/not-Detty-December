number = [0,1]
add = 0
while add < 100:
	print(add)
	number_one = add
	add = number[0] + number[1]
	number_two = add
	number[0] = number_one
	number[1] = number_two