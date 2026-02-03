import java.util.Scanner;
import java.util.Arrays;

class Student{
   String name;
   int score;
   
}   

public class Main2{
   public static void main(String[] args){
      Student[] students = new Student[5];
      Scanner scanner = new Scanner(System.in);
      
      for (int i = 0; i < students.length; i++){
         students[i] = new Student();
         
         System.out.println("Enter student's " + (i+1) + " name: ");
         students[i].name = scanner.nextLine();
         
         System.out.println("ENter student's "+ (i+1) + " score: ");
         students[i].score = scanner.nextInt();
         scanner.nextLine();
      }
      
      System.out.println("Student Information:");
      for (Student s : students) {
         System.out.println("Name: " + s.name + ", Score: " + s.score);
      }
   }

}
         
         
      
      
