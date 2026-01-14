package project;

public class DailyHabit extends BaseHabit {
    private boolean completed;

    public DailyHabit(String name) {
        super(name);
        this.completed = false;
    }

    public void mark() {
        completed = true;
    }

    public void unmark() {
        completed = false;
    }

    @Override
    public double getCompletionPercentage() {
        return completed ? 100 : 0;
    }

    @Override
    public void displayProgress() {
        System.out.println("Daily Habit: " + getName());
        System.out.println("Status: " + (completed ? "Completed" : "Not Completed"));
        System.out.printf("Completion: %.2f%%\n", getCompletionPercentage());
    }
}
