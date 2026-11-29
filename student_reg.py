import tkinter as tk
from tkinter import messagebox, Toplevel, ttk

class StudentRegistrationForm:
    def __init__(self, master):
        self.master = master
        master.title("Student Registration Form")
        master.geometry("420x280")
        master.resizable(False, False)

        # --- Data Storage ---
        self.students = [] # List to store student dictionaries

        self.entries = {}

        # Define form fields
        fields = [
            ("Name:", "name"),
            ("Student ID:", "student_id"),
            ("Course:", "course")
        ]

        # Create labels and entry fields
        for i, (label_text, key) in enumerate(fields):
            label = tk.Label(master, text=label_text, anchor="w", width=15)
            label.grid(row=i, column=0, padx=10, pady=5, sticky="w")

            entry = tk.Entry(master, width=30)
            entry.grid(row=i, column=1, padx=10, pady=5, sticky="ew")
            self.entries[key] = entry

        # --- Buttons Frame ---
        button_frame = tk.Frame(master)
        button_frame.grid(row=len(fields), column=0, columnspan=2, pady=20)
        
        # 1. Register Button
        self.register_button = tk.Button(
            button_frame,
            text="Register Student",
            command=self.register_student,
            bg="#4CAF50",
            fg="white",
            font=("Arial", 10, "bold")
        )
        self.register_button.pack(side=tk.LEFT, padx=10) # Place on the left

        # 2. View List Button
        self.view_list_button = tk.Button(
            button_frame,
            text="View Registered Students",
            command=self.show_students_list,
            bg="#008CBA", # Blue background
            fg="white",
            font=("Arial", 10, "bold")
        )
        self.view_list_button.pack(side=tk.LEFT, padx=10) # Place next to the register button

        # Configure grid column weights
        master.grid_columnconfigure(0, weight=1)
        master.grid_columnconfigure(1, weight=1)

    def register_student(self):
        """Retrieves and stores student data."""
        name = self.entries["name"].get().strip()
        student_id = self.entries["student_id"].get().strip()
        course = self.entries["course"].get().strip()

        if not name or not student_id or not course:
            messagebox.showerror("Error", "All fields are required! 🚫")
            return

        # Create a dictionary for the new student
        new_student = {
            "name": name,
            "student_id": student_id,
            "course": course
        }
        
        # Add the student to the list
        self.students.append(new_student) 

        messagebox.showinfo("Registration Confirmation", 
                            f"✅ Student '{name}' Registered Successfully!")

        self.clear_form()

    def clear_form(self):
        """Clears all entry fields."""
        for entry in self.entries.values():
            entry.delete(0, tk.END)
            
    # -----------------------------------------------------------------
    # Function to display the list of registered students
    # -----------------------------------------------------------------
    def show_students_list(self):
        """Opens a new window to display the list of students."""
        if not self.students:
            messagebox.showinfo("List Empty", "No students have been registered yet.")
            return

        # Create a new top-level window (Toplevel)
        list_window = Toplevel(self.master)
        list_window.title("Registered Students List")
        list_window.geometry("500x300")
        
        # Use Treeview widget from tkinter.ttk for a professional table view
        tree = ttk.Treeview(list_window, 
                            columns=("Name", "ID", "Course"), 
                            show='headings')
        
        # Define column headings
        tree.heading("Name", text="Name")
        tree.heading("ID", text="Student ID")
        tree.heading("Course", text="Course")

        # Set column widths (optional)
        tree.column("Name", width=180, anchor=tk.W)
        tree.column("ID", width=100, anchor=tk.CENTER)
        tree.column("Course", width=180, anchor=tk.W)
        
        # Insert student data into the Treeview
        for student in self.students:
            tree.insert("", tk.END, 
                        values=(student["name"], 
                                student["student_id"], 
                                student["course"]))

        # Add a scrollbar
        scrollbar = ttk.Scrollbar(list_window, orient=tk.VERTICAL, command=tree.yview)
        tree.configure(yscrollcommand=scrollbar.set)
        
        # Place Treeview and Scrollbar
        scrollbar.pack(side=tk.RIGHT, fill=tk.Y)
        tree.pack(fill=tk.BOTH, expand=True, padx=10, pady=10)


# --- Main execution block ---
if __name__ == "__main__":
    root = tk.Tk()
    app = StudentRegistrationForm(root)
    root.mainloop()