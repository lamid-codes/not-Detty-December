enter = 0
balance = 1000
while enter != 9:
    menu = """	1. Deposit
			2. Withdraw
			3. Check Balance
			enter 9 to exit
			"""
    print(menu)
    menu_option = int(input())
    if menu_option == 1:
        deposit = int(input("\nEnter Deposit amount: "))
        balance += deposit
        print("\nDeposited")
    elif menu_option == 2:
        withdraw = int(input("Enter withdawal amount: "))
        if withdraw <= balance:
            balance -= withdraw
            print("\nWithdrawal Successful!!")
        else:
            print("\nInsufficient Balance")
    elif menu_option == 3:
        print("Your balance is " + str(balance) + " Naira")
    elif menu_option == 9:
        enter = 9
        print("\nExiting Application...")
