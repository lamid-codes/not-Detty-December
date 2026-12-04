def logistics_services(number):
	number = int(input("Enter number: "))
	totalAmount = 0
	basePay = 5000
	if number > 0 and number < 50:
		totalAmount = number * 160 + basePay
		print("Wage for the day is ", totalAmount)
	elif number >= 50 and number <= 59:
		totalAmount = number * 200 + basePay
		print("Wage for the day is ", totalAmount)
	elif number >= 60 and number <= 69:
		totalAmount = number * 250 + basePay
		print("Wage for the day is ", totalAmount)
	elif number >= 70:
		totalAmount = number * 500 + basePay
		print("Wage for the day is ", totalAmount)
	else: 
		print("No pay")
	return totalAmount
print(logistics_services(23))