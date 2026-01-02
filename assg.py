# 1. VARIABLES & CONSTANTS 
USER_ROLE = "Fresher"  # Constant (using ALL CAPS) 
age = 22               # Variable (Integer) 

# 2. DATA TYPES 
name = "Prneeka"                      # String 
is_trainee = True                    # Boolean 
skills = ["Python", "SQL", "VSCode"] # List
coordinates = (10, 20)               # Tuple 
unique_ids = {101, 102, 103}         # Set 
info = {"city": "Mumbai", "id": 1}   # Dictionary 

# 3. F-STRINGS [cite: 15]
print(f"Name: {name}, Role: {USER_ROLE}")

# 4. CONTROL FLOW [cite: 22, 23, 24]
if is_trainee:
    print(f"{name} is currently in the pre-joining training.") # If-else 

print("Looping through skills:")
for skill in skills: # For loop 
    if skill == "SQL":
        continue # Continue: skips SQL 
    print(f" - {skill}")

# 5. ERROR HANDLING 
try:
    result = 10 / 0
except ZeroDivisionError:
    print("Error: Cannot divide by zero!") # Try-except
finally:
    print("Execution of error block finished.") # Finally 