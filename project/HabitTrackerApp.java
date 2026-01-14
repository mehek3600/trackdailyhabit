package project;

import java.util.Scanner;

public class HabitTrackerApp {

    public static class Habit {
        String name;
        boolean[] daysDone = new boolean[7];

        public Habit(String name) {
            this.name = name;
        }

        public void markAsDone(int day) {
            daysDone[day - 1] = true;
        }

        public void unmarkAsDone(int day) {
            daysDone[day - 1] = false;
        }

        public void displayProgress() {
            System.out.print(name + " - ");
            for (boolean done : daysDone) {
                System.out.print((done ? "[✔]" : "[ ]") + " ");
            }
            System.out.println();
        }

        public double getCompletionPercentage() {
            int count = 0;
            for (boolean done : daysDone) {
                if (done) count++;
            }
            return ((double) count / 7) * 100;
        }

		public boolean isDone(int d) {
			// TODO Auto-generated method stub1
			
			return false;
		}
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        HabitManager manager = new HabitManager();

        while (true) {
            System.out.println("Choose an option:");
            System.out.println("1.Add Habit");
            System.out.println("2.Mark Done");
            System.out.println("3.Unmark Done");
            System.out.println("4.Remove Habit");
            System.out.println("5.Show Progress");
            System.out.println("6.Exit");
            System.out.println("Enter selected option:");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1: manager.addHabit(); break;
                case 2: manager.markDone(); break;
                case 3: manager.unmarkDone(); break;
                case 4: manager.removeHabit(); break;
                case 5: manager.showProgress(); break;
                case 6:
                    System.out.println("Goodbye! Keep tracking your habits!");
                    return;
                default:
                    System.out.println("Invalid option");
            }
        }
    }
}

