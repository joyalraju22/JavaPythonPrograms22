class student:
    def __init__(self,name,roll,marks):
        self.name=name
        self.roll=roll
        self.marks=marks

    def display(self):
        print(f"name:{self.name}") 
        print(f"roll:{self.roll}")
        print(f"marks:{self.marks}")
        print("---------------")

students=[]
i=1

n=int(input("enter the number of students:"))

for i in range(n):
    print(f"\nEnter details of students of {i+1}")
    name=input("Enter the name ")
    roll=int(input("Enter the roll no "))
    marks=int(input("Enter the marks "))

    s=student(name,roll,marks)
    students.append(s)

print(f"\n--Students details--")
for s in students:
    s.display()

