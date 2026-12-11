import java.util.Scanner;
public class Crismondo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        String type = input.nextLine();
        double price = input.nextDouble();
        double saved = input.nextDouble();
        
        double save = 0;
        int weeks = 0;
        while (save < price){
            save += saved;
            weeks++;
            System.out.printf("Week %d: P%.2f%n", weeks, save);
        }
        System.out.println("Item: " + type);
        System.out.println("Weeks Needed: " + weeks);
        double extra = (save - price);
        System.out.printf("Extra Money: P%.2f%n", extra);
    }
}