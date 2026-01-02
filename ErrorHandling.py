# Using try-except and else-finally 
try:
    number = int(input("Enter a number to divide 100 by: "))
    result = 100 / number
except ZeroDivisionError:
    print("Error: You cannot divide by zero!")
except ValueError:
    print("Error: Please enter a valid number, not text.")
else:
    print(f"Success! The result is {result}")
finally:
    print("Closing the calculation block.")

# Using 'raise' to create your own error 
age = -5
if age < 0:
    # raise ValueError("Age cannot be negative!") 
    pass