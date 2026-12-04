number = 9
count = 0
while count >= 0:
	guess = int(input("Guess the number: "))
	if guess > number:
		print("Too High")
	if guess < number:
		print("Too low")
	if guess != number:
		print("Try again")
	if guess == number:
		print("Congrats")
		break
	count+=1