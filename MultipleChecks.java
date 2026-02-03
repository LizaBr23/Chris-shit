import java.util.Scanner;

public class MultipleChecks{
   
   public static void main(String[]) args){
   
      Scanner input = new Scanner(System.in);
      
      System.out.print("Enter your score: ");
      int score = input.nextInt();
      
        if ((score >= 0) && (score <=100)){
      
            if (score >= 90){
               System.out.println("Exellent work!");
            }
            else if (score >= 50){
               System.out.println("You passed your exam!");
            }
            else{
               System.out.println("You failed yoyr exam!");  
            }
      }  
      else {
         System.out.println("Incorrect input");
      }
   