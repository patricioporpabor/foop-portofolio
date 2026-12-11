import java.util.Scanner;

public class Crismondo{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        double price = 285.00;
        
        int order = input.nextInt();
        input.nextLine();
        String name = input.nextLine();
        char size = input.next().charAt(0);
        double amount = input.nextDouble();
        
        
        int packs = order / 5;
        int loose = order % 5;
        double total = order * price;
        double balance = total - amount;
        int percent = (int)(amount / total * 100);
        boolean fPaid = amount >= total;
        
        System.out.printf("Buyer: %s", name);
        System.out.printf("%nSize: %c", size);
        System.out.printf("%nShirts: %d", order);
        System.out.printf("%nPacks of 5: %d", packs);
        System.out.printf("%nLoose Shirts: %d", loose);
        System.out.printf("%nTotal Cost: P%.2f", total);
        System.out.printf("%nAmount Paid: P%.2f", amount);
        System.out.printf("%nBalance: P%.2f", balance);
        System.out.printf("%nPercent Paid: %d%%", percent);
        System.out.printf("%nFully Paid: %b", fPaid);
        
    }
}