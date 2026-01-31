num = int(input("Enter a number:"))
orginal = num
rev = 0
while num >0:
    digit = num%10
    rev = rev*10 + digit
    num = num//10
if orginal == rev:
    print("The number is a palindrome")
else:
    print("The number is not a palindrome")