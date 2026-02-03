import java.util.Scanner;

public class OddEven{
   
   public static void main(String[] args){
      
      Scanner input = new Scanner(System.in);
      System.out.print("Enter a number: ");
      
      int number = input.nextInt();
      
      if (number % 2 == 0){
         System.out.println("Number is even.");
      }
      else if (number % 2 != 0){
         System.out.println("Number is odd");
      }
      else if (number == 0){
         System.out.println("0 is an even number");
         
      }
      else{
         System.out.println("WTF did you enter");
      }
    }
    
} 
          