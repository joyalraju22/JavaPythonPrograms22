import tkinter as tk

def add():
    result.config(text=float(num1.get()) + float(num2.get()))
def subtract():
    result.config(text=float(num1.get()) - float(num2.get()))
def multiply():
    result.config(text=float(num1.get()) * float(num2.get()))
def divide():
    try:
        result.config(text=float(num1.get()) / float(num2.get()))
    except ZeroDivisionError:
        result.config(text="Cant divide by zero")

root=tk.Tk()
root.title("simple calculator")

num1=tk.Entry(root)
num1.pack()

num2=tk.Entry(root)
num2.pack()

tk.Button(root, text= " Add (+) ",command= add).pack()
tk.Button(root, text= " Subtract (-) ",command= subtract).pack()
tk.Button(root, text= " Multiply (*) ",command= multiply).pack()
tk.Button(root, text= " Divide (/) ",command= divide).pack()

result = tk.Label(root, text= "Result will appear here")
result.pack()

root.mainloop()
