import java.util.Scanner;

class Person{
   String name;
   String dateOfBirth;
   String prefix;
   
   public Person(String name, String dateOfBirth){
      this.name = name;
      this.dateOfBirth = dateOfBirth;
 
   }
   
   void displayInfo(){
      System.out.println("Your name is "+ name);
      System.out.println("Your date of birth is "+ dateOfBirth);
   }
 

}



 class Student extends Person{
      String studentID;
      int year;
      
     
      public Student(String name, String dateOfBirth, String studentID, int year){
         super(name, dateOfBirth);
         this.studentID = studentID;
         this.year = year;
        
         
       }
      @Override
       void displayInfo(){
         System.out.println("Your name is "+ name);
         System.out.println("Your date of birth is "+ dateOfBirth);
         System.out.println("Your student id  is "+ studentID);
         System.out.println("Your year is "+ year);
      }
      void displayInfo(String prefix){
         System.out.println("Fucking useless prefix "+prefix);
         displayInfo();
      }
    } 
    
    
 class Staff extends Person {
      String staffid;
      String department;
      
      
      public Staff(String name, String dateOfBirth, String staffid, String department){
         super(name, dateOfBirth);
         this.staffid = staffid;
         this.department = department; 
         
       }
       
       @Override
        void displayInfo(){
         System.out.println("Your name is "+ name);
         System.out.println("Your date of birth is "+ dateOfBirth);
         System.out.println("Your staff id is "+ staffid);
         System.out.println("Your department is "+ department);
      }
      void displayInfo(String prefix){
         System.out.println("Fucking useless prefix "+prefix);
         displayInfo();
      }
   }

public class Inheritance{
   public static void main(String[] args){
      Scanner scanner = new Scanner(System.in); 
      
      Person person = new Person("Liza", "2007-03-20");
      
      Student student = new Student("Liza", "2007-03-20", "S123", 2025); 
      Staff staff = new Staff("John", "1980-05-10", "STF456", "Software Engineering"); 

      System.out.println("-------------------------");

      System.out.println("Student info");
      student.displayInfo();
      student.displayInfo("Student Prefix");
      System.out.println("-------------------------");

      System.out.println("Staff info");
      staff.displayInfo();
      staff.displayInfo("Staff Prefix");
   }
}