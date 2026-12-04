number = int(input("Enter number: "))
primeCheck = 0
for index in range(1, number + 1):
	if number % index == 0:
		primeCheck += 1
if primeCheck == 2:
	print("Is a prime")
else:
	print("Is not a prime")