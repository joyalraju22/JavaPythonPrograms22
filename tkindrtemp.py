import tkinter as tk

def to_fahrenheit():
    c = float(temp.get())           # get value from the entry box
    f = (c * 9/5) + 32              # convert Celsius → Fahrenheit
    result.config(text=f"{f} °F")  # show result with 2 decimal places

def to_celsius():
    f = float(temp.get())           # get value from the entry box
    c = (f - 32) * 5/9              # convert Fahrenheit → Celsius
    result.config(text=f"{c} °C")

# create window
root = tk.Tk()
root.title("Temperature Converter")

# entry box for input
temp = tk.Entry(root)
temp.pack()

# buttons for both conversions
tk.Button(root, text="Convert to Fahrenheit (°F)", command=to_fahrenheit).pack()
tk.Button(root, text="Convert to Celsius (°C)", command=to_celsius).pack()

# label to show result
result = tk.Label(root, text="Result will appear here")
result.pack()

root.mainloop()
