import java.util.Scanner;

public class MyUtility{
   
   static double findSmallest(double a, double b, double c){
      if (a<b & a< c){
         return a;
      } else if (b<a & b < c){
         return b;
      }else{
         return c;
      }
   }
   
   
   static double computeAverage(double a, double b, double c){
      double sum = a + b + c;
      return (sum/3);
   }
   
   static String getMiddleCharacter(String x){
      int len = x.length();
    
//       len = Math.floorDiv(len,2);
//       char num = x.charAt(len);
//       return num;

      if (len % 2 == 0){
         return " " + (x.charAt((len/2)-1) +"" + x.charAt(len/2));
      } else{
         return " "+ x.charAt(len/2);
      }
   }
   
    static void printMenu(){
      System.out.println("1. Find Smallest Number Among Three");
      System.out.println("2. Compute Average of Three Numbers");
      System.out.println("3. Find Middle Character(s) of a String");
      System.out.println("4. Exit");
      }
      
   public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      
      printMenu();
      
      System.out.println("Enter your choice (1-4): ");
      int user = scanner.nextInt();
      
      while (user != 4){
         switch(user){
            case 1:
               System.out.println("Enter first number:");
               double first = scanner.nextDouble();
               System.out.println("Enter second number:");
               double second = scanner.nextDouble();
               System.out.println("Enter third number:");
               double third = scanner.nextDouble();
               System.out.println("The smallest value is " + findSmallest(first,second,third) );
               break;
            case 2:
               System.out.println("Enter first number:");
               double first1 = scanner.nextDouble();
               System.out.println("Enter second number:");
               double second1 = scanner.nextDouble();
               System.out.println("Enter third number:");
               double third1 = scanner.nextDouble();
               System.out.println("The average value is " + computeAverage(first1,second1,third1) );
               break;
            case 3:
               scanner.nextLine();
               System.out.println("Enter a string:");
               String first2 = scanner.nextLine();
               //String str = String.valueOf((int)first);
               System.out.println("The middle value is" + getMiddleCharacter(first2) );
               break;
               
            default:
               System.out.println("Enter a proper value");
          }
         printMenu();
         System.out.println("Enter your choice (1-4): ");
         user = scanner.nextInt(); 
     }
   System.out.println("See ya");

}             
}     