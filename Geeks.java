// Generating random number using java.util.Random;
import java.util.Random;
import java.util.Scanner;

public class Geeks{
    
    public static void main(String[] args) {
        
        // Creating the instance of Random class
        Random r= new Random();
        Scanner input = new Scanner(System.in);

        // // Generate random integers in range 0 to 999
//         int r1 = r.nextInt(1000);
//         int r2 = r.nextInt(1000);
// 
//         // Printing random integers
//         System.out.println("Random Integers: " + r1);
//         System.out.println("Random Integers: " + r2);
// 
//         // Generate random doubles
//         double rd1 = r.nextDouble();
//         double rd2 = r.nextDouble();
// 
//         // Printing random doubles
//         System.out.println("Random Doubles: " + rd1);
//         System.out.println("Random Doubles: " + rd2);
//         
        int random1 = r.nextInt(5);
        //int random2 = r.nextInt(5);
        
         System.out.print("Guess a number between 0 and 4: ");
         
        int random2 = input.nextInt();
        System.out.println("You entered: " + random2);
        
        if(random1 == random2){
         System.out.println("You guessed correctly!!!!");
         }else{
         System.out.println("Try Again");
         }
         input.close();
    }
}