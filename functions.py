# Function with Parameters and Return 
def add_bonus(salary, bonus):
    return salary + bonus

# Function with *args (allows multiple arguments) 
def list_skills(*args):
    for skill in args:
        print(f"Skill added: {skill}")

# Function with **kwargs (allows multiple keyword arguments) 
def employee_details(**kwargs):
    for key, value in kwargs.items():
        print(f"{key}: {value}")

# Using the functions
total = add_bonus(50000, 2000)
print(f"Total Salary: {total}")

list_skills("Python", "VS Code", "Debugging")
employee_details(Name="Prneeka", Location="Mumbai", Batch="2026")