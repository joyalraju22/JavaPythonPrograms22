
import tkinter as tk
from tkinter import messagebox

def calculate(operation):
    try:
        num1 = float(entry1.get())
        num2 = float(entry2.get())
        if operation == "Add":
            result = num1 + num2
        elif operation == "Subtract":
            result = num1 - num2
        elif operation == "Multiply":
            result = num1 * num2
        elif operation == "Divide":
            if num2 != 0:
                result = num1 / num2
            else:
                messagebox.showerror("Error", "Division by zero is not allowed")
                return
        result_label.config(text=f"Result: {result}")
    except ValueError:
        messagebox.showerror("Error", "Please enter valid numbers")

root = tk.Tk()
root.title("Event-Driven Calculator")
root.geometry("400x220")
tk.Label(root, text="Number 1:").pack(pady=5)
entry1 = tk.Entry(root)
entry1.pack(pady=5)

tk.Label(root, text="Number 2:").pack(pady=5)
entry2 = tk.Entry(root)
entry2.pack(pady=5)

result_label = tk.Label(root, text="Result: ", font=("Arial", 14))
result_label.pack(pady=10)
button_frame = tk.Frame(root)
button_frame.pack(pady=10)

tk.Button(button_frame, text="Add", width=10, command=lambda: calculate("Add")).grid(row=0, column=0, padx=5, pady=5)
tk.Button(button_frame, text="Subtract", width=10, command=lambda: calculate("Subtract")).grid(row=0, column=1, padx=5, pady=5)
tk.Button(button_frame, text="Multiply", width=10, command=lambda: calculate("Multiply")).grid(row=1, column=0, padx=5, pady=5)
tk.Button(button_frame, text="Divide", width=10, command=lambda: calculate("Divide")).grid(row=1, column=1, padx=5, pady=5)
root.mainloop()


