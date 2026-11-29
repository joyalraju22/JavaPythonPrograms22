import tkinter as tk
from tkinter import messagebox

class StudentRegistrationForm:
    def __init__(self, master):
        # Configure the main window
        self.master = master
        master.title("Student Registration Form")
        master.geometry("400x250") # Set initial size
        master.resizable(False, False) # Prevent resizing

        # Dictionary to hold the entry widgets for easy access
        self.entries = {}

        # Define form fields
        fields = [
            ("Name:", "name"),
            ("Student ID:", "student_id"),
            ("Course:", "course")
        ]

        # Create labels and entry fields using a loop
        for i, (label_text, key) in enumerate(fields):
            # Label
            label = tk.Label(master, text=label_text, anchor="w", width=15)
            label.grid(row=i, column=0, padx=10, pady=5, sticky="w")

            # Entry field
            entry = tk.Entry(master, width=30)
            entry.grid(row=i, column=1, padx=10, pady=5, sticky="ew")
            self.entries[key] = entry # Store the entry widget

        # --- Button ---
        self.register_button = tk.Button(
            master,
            text="Register Student",
            command=self.register_student,
            bg="#4CAF50", # Green background
            fg="white",   # White text
            font=("Arial", 10, "bold")
        )
        # Place the button below the entry fields
        self.register_button.grid(row=len(fields), column=0, columnspan=2, pady=20)

        # Configure grid column weights for better centering/layout
        master.grid_columnconfigure(0, weight=1)
        master.grid_columnconfigure(1, weight=1)


    def register_student(self):
        """
        Function to handle the button click event.
        Retrieves data and displays it.
        """
        # Get the data from the entry fields
        name = self.entries["name"].get().strip()
        student_id = self.entries["student_id"].get().strip()
        course = self.entries["course"].get().strip()

        # Basic validation
        if not name or not student_id or not course:
            messagebox.showerror("Error", "All fields are required! 🚫")
            return

        # Data retrieval success message
        confirmation_message = (
            f"✅ Registration Successful!\n\n"
            f"Name: {name}\n"
            f"ID: {student_id}\n"
            f"Course: {course}"
        )
        
        # Display a success message box
        messagebox.showinfo("Registration Confirmation", confirmation_message)

        # Clear the form fields after successful registration
        self.clear_form()

    def clear_form(self):
        """Clears all entry fields."""
        for entry in self.entries.values():
            entry.delete(0, tk.END)


# --- Main execution block ---
if __name__ == "__main__":
    # Create the root window
    root = tk.Tk()

    # Create an instance of the form