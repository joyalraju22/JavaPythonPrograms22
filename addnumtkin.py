import tkinter as tk

def add():
    result.config(text=float(num1.get()) + float(num2.get()))

root=tk.Tk()
root.title("Addition")

num1=tk.Entry(root)
num1.pack()

num2=tk.Entry(root)
num2.pack()

tk.Button(root, text="Add(+)",command=add).pack()

result=tk.Button(root, text="reult will appear here")
result.pack()

root.mainloop()
