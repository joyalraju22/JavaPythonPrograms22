import tkinter as tk

# Create main window
root = tk.Tk()
root.title("Background Color Changer")
root.geometry("300x200")

# Function to change background color
def change_color(color):
    root.config(bg=color)

# Create 3 buttons
btn_red = tk.Button(root, text="Red", bg="red", fg="white", command=lambda: change_color("red"))
btn_green = tk.Button(root, text="Green", bg="green", fg="white", command=lambda: change_color("green"))
btn_blue = tk.Button(root, text="Blue", bg="blue", fg="white", command=lambda: change_color("blue"))

# Place buttons on the window
btn_red.pack(pady=10)
btn_green.pack(pady=10)
btn_blue.pack(pady=10)

# Run the app
root.mainloop()
