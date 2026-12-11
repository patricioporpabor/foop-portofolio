import java.util.Scanner;
public class Crismondo{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter The First Floor: ");
        int floorFirst = input.nextInt();
        System.out.print("Enter The Last Floor: ");
        int floorLast = input.nextInt();
        System.out.print("Enter Units Per Floor: ");
        int units = input.nextInt();
        
        int totalunits = 0;
        for (int floor = floorFirst; floor <= floorLast; floor++){
            if (floor == 13){
                continue;
            }
            System.out.print("Floor " + floor + ":");
            for (int unit = 1; unit <= units; unit++){
                System.out.print(" " + (floor * 100 + unit));
                totalunits++;
            }
            System.out.println();
        }
        System.out.println("Total Units: " + totalunits);
    }
}