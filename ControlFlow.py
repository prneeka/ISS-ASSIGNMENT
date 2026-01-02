# 5. Loop-else and Break 
print("Checking for 'Python' in skills...")
skills = ["Java", "C++", "Python"]

for s in skills:
    if s == "Python":
        print("Found Python!")
        break # Exit loop immediately [cite: 26]
else:
    # This runs ONLY if the loop finishes WITHOUT hitting 'break' 
    print("Python was not in the list.")

# 5. Pass
def future_function():
    pass # A placeholder for code not yet written