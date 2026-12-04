def duplicate(numbers):
	count = 0;
	for number in len(numbers):
		seen = 0
		for inner in numbers:
			if number == inner:
				seen += 1
			if(seen == 0):
				count += number
		return count
main = [1,2,3,4,4,4]
print(duplicate(main))