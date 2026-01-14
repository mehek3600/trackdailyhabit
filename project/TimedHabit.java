package project;

public class TimedHabit extends BaseHabit {
    private int targetMinutes;
    private int completedMinutes;

    public TimedHabit(String name, int targetMinutes) {
        super(name);
        this.targetMinutes = targetMinutes;
        this.completedMinutes = 0;
    }

    public void addMinutes(int minutes) {
        completedMinutes += minutes;
        if (completedMinutes > targetMinutes)
            completedMinutes = targetMinutes;
    }

    @Override
    public double getCompletionPercentage() {
        return (completedMinutes / (double) targetMinutes) * 100;
    }

    @Override
    public void displayProgress() {
        System.out.println("Timed Habit: " + getName());
        System.out.println("Progress: " + completedMinutes + "/" + targetMinutes + " minutes");
        System.out.printf("Completion: %.2f%%\n", getCompletionPercentage());
    }
}
