number = []
for numbers in number:
	numbers = input("Enter numbers: ")
largest = numbers[0]
for count in number: 
	if count > largest:
		largest = numbers[count]
	secondLargest = numbers[0]
	if secondLargest == largest : 
		secondLargest = numbers[1]
for incount in number:
	if incount != largest and incount > secondLargest:
	secondLargest = numbers[incount]
print("The Second largest number is " , secondLargest)