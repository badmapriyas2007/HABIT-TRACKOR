class Habit:
    def __init__(self, name):
        self.name = name
        self.completed_days = 0

    def mark_done(self):
        self.completed_days += 1
        print(f"✅ '{self.name}' marked as done!")

    def show_status(self):
        print(f"{self.name} → Completed {self.completed_days} days")


class HabitTracker:
    def __init__(self):
        self.habits = []

    def add_habit(self):
        name = input("Enter habit name: ")
        habit = Habit(name)
        self.habits.append(habit)
        print("✅ Habit added!")

    def view_habits(self):
        if not self.habits:
            print("⚠ No habits found!")
        else:
            print("\n📋 Your Habits:")
            for i, habit in enumerate(self.habits, start=1):
                print(f"{i}. {habit.name} (Days: {habit.completed_days})")

    def mark_habit(self):
        self.view_habits()
        try:
            choice = int(input("Select habit number: "))
            self.habits[choice - 1].mark_done()
        except:
            print("❌ Invalid choice!")

    def menu(self):
        while True:
            print("\n===== HABIT TRACKER =====")
            print("1. Add Habit")
            print("2. View Habits")
            print("3. Mark Habit as Done")
            print("4. Exit")

            choice = input("Enter choice: ")

            if choice == "1":
                self.add_habit()
            elif choice == "2":
                self.view_habits()
            elif choice == "3":
                self.mark_habit()
            elif choice == "4":
                print("🙏 Goodbye!")
                break
            else:
                print("❌ Invalid option!")


# Run program
tracker = HabitTracker()
tracker.menu()