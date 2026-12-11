import java.util.Scanner;

public class Crismondo{
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    
    System.out.print("Meal Number: ");
    int mealNumber = input.nextInt();
    System.out.print("Quantity: ");
    int quantity = input.nextInt();
    
    String meal;
    double price = 0;
    
    switch (mealNumber) {
    case 1:
            System.out.println("Meal: Chicken Adobo with Rice");
            price = 65.00;
            System.out.println("Price: P65.00");
            System.out.printf("Quantity: %d", quantity);
            
            break;
        case 2:
             System.out.println("Meal: Pork Sinigang with Rice");
            price = 75.00;
            System.out.println("Price: P75.00");
            System.out.printf("Quantity: %d", quantity);
            
            break;
        case 3:
             System.out.println("Meal: Pancit Canton");
            price = 45.00;
            System.out.println("Price: P45.00");
            System.out.printf("Quantity: %d", quantity);
            
            break;
        case 4:
             System.out.println("Meal: Tortang Talong with Rice");
            price = 55.00;
            System.out.println("Price: P55.00");
            System.out.printf("Quantity: %d", quantity);
            
           break;    
        };
        
        
        if (mealNumber <= 4 && mealNumber >= 1) {
            double total = (double) (quantity * price);
            System.out.printf("%nTotal: P%.2f", total);
        }
        else {
            System.out.println("Invalid meal number.");
        };
        
    }
}




