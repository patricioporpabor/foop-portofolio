import java.util.Scanner;

public class Crismondo{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        // INPUT
        //System.out.print("Name: ");
        String name = input.nextLine();
        //System.out.print("Quarter 1: ");
        double q1 = input.nextDouble();
       // System.out.print("Quarter 2: ");
        double q2 = input.nextDouble();
        //System.out.print("Quarter 3: ");
        double q3 = input.nextDouble();
        //System.out.print("Quarter 4: ");
        double q4 = input.nextDouble();
        
        //Cal
        double average = (double)(q1 + q2 + q3 + q4) / 4;
        
        //Out
        System.out.printf("%nName: %s", name);
        System.out.printf("%nAverage: %.2f", average);
        
        if (average >= 90) {
            System.out.printf("%nDescriptor: Outstanding");
        }
        else if (average >= 85) {
            System.out.printf("%nDescriptor: Very Satisfactory");
        }
        else if (average >= 80) {
            System.out.printf("%nDescriptor: Satisfactory");
        }
        else if (average >= 75) {
            System.out.printf("%nDescriptor: Fairly Satisfactory");
        }
        else {
            System.out.printf("%nDescriptor: Did Not Meet Expectations");
        };
        
        if (average >= 75) {
            System.out.printf("%nRemarks: Passed");
        }
        else {
            System.out.printf("%nRemarks: Failed");
        };
        
        if (average >= 98) {
            System.out.printf("%nHonor: With Highest Honors");
        }
        else if (average >=95) {
            System.out.printf("%nHonor: With High Honors");
        }
        else if (average >=90) {
            System.out.printf("%nHonor: With Honors");
        }
        else {
            System.out.printf("%nHonor: None");
        }
    }
}






