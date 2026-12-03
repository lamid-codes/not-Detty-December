def NegativeCount(number):
	negative = 0;
	for numbers in number:
		if numbers < 0:
			negative += 1
	return negative
new_number = [1,-2,3,-4,-5]
print(NegativeCount(new_number ))