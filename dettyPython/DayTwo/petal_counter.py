def petal_counter(number,number2):
	if number % 2 == 0 and number2 % 2 != 0 or number2 % 2 == 0 and number % 2 != 0 :
		return True
	else:
		return False
		
print(petal_counter(6,5))