package project;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HabitManager {

    private List<HabitTrackerApp.Habit> habits = new ArrayList<>();
    private Scanner input = new Scanner(System.in);

    // Days of the week
    private static final String[] DAYS = {
        "Monday", "Tuesday", "Wednesday",
        "Thursday", "Friday", "Saturday", "Sunday"
    };

    // Add habit
    public void addHabit() {
        System.out.print("Enter habit name: ");
        String name = input.nextLine();
        habits.add(new HabitTrackerApp.Habit(name));
        System.out.println("Habit added!");
    }

    // Remove habit
    public void removeHabit() {
        if (habits.isEmpty()) {
            System.out.println("No habits to remove.");
            return;
        }

        System.out.println("Select habit to remove:");
        displayHabitList();
        int h = input.nextInt();
        input.nextLine();

        if (h < 1 || h > habits.size()) {
            System.out.println("Invalid habit");
            return;
        }

        habits.remove(h - 1);
        System.out.println("Habit removed");
    }

    // Mark done
    public void markDone() {
        if (habits.isEmpty()) {
            System.out.println("No habits. Add one first.");
            return;
        }

        HabitTrackerApp.Habit habit = chooseHabit();
        if (habit == null) return;

        int d = selectDay();
        if (d == -1) return;

        habit.markAsDone(d);
        habit.displayProgress();
        System.out.println("Completion: " + habit.getCompletionPercentage() + "%");
    }

    // Unmark done
    public void unmarkDone() {
        if (habits.isEmpty()) {
            System.out.println("No habits. Add one first.");
            return;
        }

        HabitTrackerApp.Habit habit = chooseHabit();
        if (habit == null) return;

        int d = selectDay();
        if (d == -1) return;

        if (!habit.isDone(d)) {
            System.out.println("Nothing to unmark. This habit was not completed on "
                    + DAYS[d - 1] + ".");
            return;
        }

        habit.unmarkAsDone(d);
        habit.displayProgress();
        System.out.println("Completion: " + habit.getCompletionPercentage() + "%");
    }


    // Show all progress
    public void showProgress() {
        if (habits.isEmpty()) {
            System.out.println("No habits to show.");
            return;
        }

        for (HabitTrackerApp.Habit h : habits) {
            h.displayProgress();
            System.out.println("Completion: " + h.getCompletionPercentage() + "%");
        }
    }

    // Select a habit
    private HabitTrackerApp.Habit chooseHabit() {
        System.out.println("Select habit:");
        displayHabitList();
        System.out.print("Enter selected option: ");

        int h = input.nextInt();
        input.nextLine();

        if (h < 1 || h > habits.size()) {
            System.out.println("Invalid habit");
            return null;
        }

        return habits.get(h - 1);
    }

    // Select day helper method
    private int selectDay() {
        System.out.println("Select a day:");
        for (int i = 0; i < DAYS.length; i++) {
            System.out.println((i + 1) + " - " + DAYS[i]);
        }

        int d = input.nextInt();
        input.nextLine();

        if (d < 1 || d > 7) {
            System.out.println("Invalid day");
            return -1;
        }
        return d;
    }

    // Display habit list
    public void displayHabitList() {
        for (int i = 0; i < habits.size(); i++) {
            System.out.print((i + 1) + ". ");
            habits.get(i).displayProgress();
        }
    }
}
