import java.util.Scanner;
public class Crismondo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        final int GOAL = 10000;
        int total = 0;
        int goalDays = 0;
        int days = input.nextInt();
        for (int day = 1; day <= days; day++){
            int steps = input.nextInt();
            if (steps >= GOAL){
                goalDays++;
            }
            System.out.println("Day " + day + ": " + steps + " steps");
            total += steps;
        }
        System.out.println("Total Steps: " + total);
        double average = (double) total / days;
        System.out.printf("Average Steps: %.2f%n", average);
        System.out.println("Days Goal Reached: " + goalDays);
    }
}