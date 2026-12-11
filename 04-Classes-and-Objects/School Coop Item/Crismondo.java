import java.util.Scanner;
public class Crismondo{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        String name = input.nextLine();
        double price = input.nextDouble();
        int stock = input.nextInt();
        double priceUpdate = input.nextDouble();
        CoopItem stud = new CoopItem(name, price, stock, priceUpdate);
        stud.showInfo();
        stud.showUpdate();
             
    }
}