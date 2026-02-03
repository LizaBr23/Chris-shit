import java.util.Random;
import java.util.Scanner;

public class RandomInts{
   public static void main(String[] args){
      Random r = new Random();
      int num = r.nextInt(100) + 1;
      Scanner scanner = new Scanner(System.in);
      
      int attempt = 10;
      int c = -1;
      
      System.out.println(num);
      
      
      
      while (attempt > 0){
         System.out.println("Enter a number: ");
         int numUs = scanner.nextInt();
         
         if (numUs == num){
            System.out.println("Correct!");
            break;
         }
         else if (numUs > num){
            System.out.println("Too high!");
         }
         else if (numUs < num){
            System.out.println("Too low!");
         }
         
         if (c == numUs){
           System.out.println("Pay attention!");
         }
         
         c = numUs;
         attempt--;
         
      }
         
   }
}