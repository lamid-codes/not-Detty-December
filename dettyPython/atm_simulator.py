enter = 0
balance = 1000
deposit = 0
withdraw = 0
while enter != 9:
    menu = """
1. Deposit
2. Withdraw
3. Check Balance
enter 9 to exit
"""
    print(menu)
    menuOption = int(input())
    match menuOption:
        case 1:
            print("\nEnter Deposit amount: ", end="")
            deposit = int(input())
            balance += deposit
            print("\nDeposited")
        case 2:
            print("Enter withdawal amount: ", end="")
            withdraw = int(input())
            if withdraw <= balance:
                balance -= withdraw
                print("\nWithdrawal Successful!!")
            else:
                print("\nInsufficient Balance")
        case 3:
            print("Your balance is " + str(balance) + " Naira")
        case 9:
            enter = 9
            print("\nExiting Application...")
