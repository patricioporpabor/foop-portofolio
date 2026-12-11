import java.util.Scanner;
public class Crismondo {
 public static void main(String[] args){
     Scanner input = new Scanner(System.in);
     
     System.out.print("Exercise Name: ");
     String name = input.nextLine();
     System.out.print("Number of Sets: ");
     int setCount = input.nextInt();
     System.out.print("Number of Reps: ");
     int reps = input.nextInt();
     
     System.out.printf("%nExercise: %s%n", name);
     int totalReps = 0;
     int rep;
     for (int setNumber = 1; setNumber <= setCount; setNumber++){
         System.out.print("Set " + setNumber + ":");
         for (rep = 1; rep <= reps; rep++){
         System.out.print(" " + rep);
         }
         System.out.println();
         totalReps += reps;
     }
     System.out.printf("Total Reps: %d", totalReps);
 }   
}