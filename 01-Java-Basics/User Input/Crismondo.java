import java.util.Scanner;

public class Crismondo{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        // System.out.print("Name: "); 
        String name = input.nextLine();
        // System.out.print("Written Work: ");
        double written = input.nextDouble();
        // System.out.print("Performance Task: ");
        double performance = input.nextDouble();
        double gradeBefore = (written * 0.20) + (performance * 0.50);
        double examScore = (75 - gradeBefore) / 0.30;
        double highest = (100 * 0.30) + gradeBefore;
        
        System.out.printf("%nName: %s", name);
        System.out.printf("%nWritten Work: %.2f", written);
        System.out.printf("%nPerformance Task: %.2f", performance);
        System.out.printf("%nGrade Before Exam: %.2f", gradeBefore);
        System.out.printf("%nExam Score Needed: %.2f", examScore);
        System.out.printf("%nHighest Possible Grade: %.2f", highest);
        
        
    }
}
