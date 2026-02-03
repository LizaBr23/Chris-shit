import java.util.ArrayList;
import java.util.Scanner;
public class List{

 static void printMenu(){
      System.out.println("1. Add new grades to the list");
      System.out.println("2. Remove a grade by index");
      System.out.println("3. Update a grade at a specific index");
      System.out.println("4.Display all grades");
      System.out.println("5.Calculate and display the average grade and number of grades");
      System.out.println("6.Exit");
      }

 static void addGrade(double grade, ArrayList<Double> grades){
      grades.add(grade);
   }
   
   static void removeByIndex(int index, ArrayList<Double> grades){
      grades.remove(index-1);
   }
   
   static void updateGrade(int index, ArrayList<Double> grades, double newGrade){
      grades.set(index-1,newGrade);
   }
   static int[] averageAndNumber(ArrayList<Double> grades){
      int average = 0;
      for (int i = 0; i < grades.size(); i++){
         average += grades.get(i);
      }
      average = average/grades.size();
      return new int[]{average,grades.size()};
   }
   

   public static void main(String[] args){
      ArrayList<Double> grades = new ArrayList<Double>();
      Scanner scanner = new Scanner(System.in);
      
      printMenu();
      
      System.out.println("Enter your choice (1-6): ");
      int user = scanner.nextInt();
      
      while (user != 6){
         switch(user){
            case 1:
               System.out.println("Enter a grade you want to add:");
               double grade = scanner.nextDouble();
               List.addGrade(grade, grades);
               System.out.println(grades);
               
               break;
            case 2:
               System.out.println("Enter an index to remove grade:");
               int index = scanner.nextInt();
               List.removeByIndex(index, grades);
               System.out.println(grades);
               break;
            case 3:
               System.out.println("Enter an index to update grade:");
               int index1 = scanner.nextInt();
               System.out.println("Enter a grade you want to update:");
               double newGrade = scanner.nextDouble();
               List.updateGrade(index1,grades,newGrade);
               System.out.println(grades);
               break;
            case 4:
                System.out.println(grades);
                break;
            case 5:
              int[] result = averageAndNumber(grades);
               System.out.println("The average grade is"+ result[0]+" and the number of grades is "+ result[1] );
               break;  
            default:
               System.out.println("Enter a proper value");
          }
         printMenu();
         System.out.println("Enter your choice (1-6): ");
         user = scanner.nextInt(); 
     }
   System.out.println("See ya");

   }
}

            