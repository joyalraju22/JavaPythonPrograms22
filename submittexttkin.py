import tkinter as tk

def show_text():
    label.config(text=entry.get())

root = tk.Tk()

entry = tk.Entry(root)
entry.pack()

tk.Button = tk.Button(root, text="Show Text", command=show_text).pack()

label = tk.Label(root)
label.pack()

root.mainloop()