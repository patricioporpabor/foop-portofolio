import java.util.Scanner;
public class Crismondo {
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    
    System.out.println("Enter Starting Balance: ");
    double start = input.nextDouble();
    int choice = 0;
    
    while (choice !=4){
        choice = input.nextInt();
        switch (choice) {
        
        case 1:
            // System.out.print("Amount: ");
            double deposit = input.nextDouble();
            start += deposit;
            System.out.printf("Cash In: P%.2f | Balance: P%.2f%n", deposit, start);
            break;
        
        case 2:
            // System.out.print("Amount: ");
            double pay = input.nextDouble();
            if (pay > start) {
                System.out.printf("Payment declined. Not enough balance.%n");
                
            }
            else {
                start -= pay;
                System.out.printf("Payment: P%.2f | Balance: P%.2f%n", pay, start);
                
            }
            break;
            
        case 3:
            System.out.printf("Balance: P%.2f%n", start);
            break;
            
        case 4: 
            System.out.printf("Thank you!%n");
            System.out.printf("Final Balance: P%.2f%n", start);
            break;
            
        default:
            System.out.println("Invalid choice.");
            break;
        }
        
    }
    
}
}