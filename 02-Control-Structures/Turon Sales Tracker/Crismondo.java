import java.util.Scanner;
public class Crismondo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        final int MAX = 120;
        int total = 0;
        double sales = 0;
        int soldOut = 0;
        int days = input.nextInt();
        for (int day = 1; day <= days; day++){
            int sold = input.nextInt();
            if (sold >= MAX){
                soldOut++;
            }
            sales += (double) sold * 15;
            total += sold;
            System.out.println("Day " + day + ": " + sold + " pieces");
        }
        double average = (double) total / days;
        System.out.println("Total Pieces: " + total);
        System.out.printf("Total Sales: P%.2f%n", sales);
        System.out.printf("Average Per Day: %.2f%n", average);
        System.out.println("Sold-Out Days: " + soldOut);
    }
}