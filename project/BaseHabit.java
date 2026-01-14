package project;

public abstract class BaseHabit {
	private  String name;

    public BaseHabit(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double getCompletionPercentage();

    public abstract void displayProgress();
}

