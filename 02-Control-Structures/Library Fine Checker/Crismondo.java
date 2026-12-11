import java.util.Scanner;

public class Crismondo{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        System.out.print("Name: ");
        String name = input.nextLine();
        System.out.print("Book Type Letter: ");
        char type = input.next().charAt(0);
        System.out.print("Days Overdue: ");
        int days = input.nextInt();
        
        
        double ratePerDay;
        if (type == 'R') {
            ratePerDay = 20.00;
        }
        else if (type == 'F') {
            ratePerDay = 10.00;
        }
        else {
            ratePerDay = 5.00;
        };
        double fine = days * ratePerDay;
        
        
        System.out.printf("%nBorrower: %s", name);
        System.out.printf("%nDays Overdue: %d", days);
        System.out.printf("%nFine: P%.2f", fine);
        if (fine >= 100.00){
            System.out.printf("%nBorrowing: Suspended");
        }
        else {
            System.out.printf("%nBorrowing: Allowed");
        };
    }
}