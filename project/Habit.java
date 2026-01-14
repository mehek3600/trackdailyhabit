package project;

import java.util.Arrays;

public class Habit extends BaseHabit {
	private  boolean[] completion;

    public Habit(String name) {
        super(name);
        this.completion = new boolean[7];
        Arrays.fill(completion, false);
    }

    public void markAsDone(int day) {
        if (day >= 1 && day <= 7) {
            completion[day - 1] = true;
        } else {
            System.out.println("Invalid day! Enter 1–7.");
        }
    }

    public void unmark(int day) {
        if (day >= 1 && day <= 7) {
            completion[day - 1] = false;
        } else {
            System.out.println("Invalid day! Enter 1–7.");
        }
    }

    @Override
    public double getCompletionPercentage() {
        int count = 0;
        for (boolean b : completion) {
            if (b) count++;
        }

        double percent = (count / 7.0) * 100;

        // Round to 2 decimal places
        percent = Math.round(percent * 100.0) / 100.0;

        return percent;
    }

    @Override
    public void displayProgress() {
        System.out.println("Progress for: " + getName());

        for (int i = 0; i < 7; i++) {
            String status = completion[i] ? "[✔]" : "[ ]";
            System.out.println("Day " + (i + 1) + ": " + status);
        }

        System.out.printf("Completion: %.2f%%\n", getCompletionPercentage());
    }
}
