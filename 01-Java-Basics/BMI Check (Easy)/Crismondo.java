import java.util.Scanner;

public class Crismondo{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
      
        // System.out.print("Enter Name: ");
        String name = input.nextLine();
       
        // System.out.print("Enter Weight(kg): ");
        double weight = input.nextDouble();
      
        // System.out.print("Enter Height(cm): ");
        double height = input.nextDouble();
        
        //Cal
        double heightB = height * 0.01;
        double bmi = weight / (heightB * heightB);
        boolean normal = bmi >= 18.5 && bmi < 25.0;
        
        //Output
        System.out.printf("Name: %s", name);
        
        System.out.printf("%nWeight: %.2f kg", weight);
        
        System.out.printf("%nHeight: %.2f m", heightB);
        
        System.out.printf("%nBMI: %.2f", bmi);
        
        System.out.printf("%nNormal BMI: %b", normal);
    }
}