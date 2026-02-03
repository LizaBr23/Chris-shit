import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class MyISEDate{
   
   private int day;
   private int month;
   private int year;
   
   
   
   // public final class LocalDateToday{
   
      String text;
      
      public MyISEDate(){
         LocalDate date = LocalDate.now();
          this.day = date.getDayOfMonth();
        this.month = date.getMonthValue();
        this.year = date.getYear();
      }
 
   
   
      public MyISEDate(int day, int month, int year){
      
         if (isValidDate(day,month,year)){
         
           this.day = day;
            this.month = month;
            this.year = year;
         } else {
            System.out.println("This date dioesn't exist. Setting to current date.");
            LocalDate date = LocalDate.now();
           this.day = date.getDayOfMonth();
            this.month = date.getMonthValue();
            this.year = date.getYear();
            }
      
      }
      
       private boolean isValidDate(int day, int month, int year) {
        try {
            LocalDate.of(year, month, day); 
            return true;
        } catch (Exception e) {
            return false;
        }
    }
      
      
      public void displayDate(){
      
         System.out.printf("%02d-%02d-%04d%n", day, month, year);
      }
      
          
         public int getDay(){
            return day;
         }
         
         public void setDay(int day){
            if (isValidDate(day, this.month, this.year)) {
               this.day = day;
            }else{
                  System.out.println("This date doesnt exist");
            }
         }
         
         
               
          public int getMonth() {
              return month;
          }
          
          public void setMonth(int month){
            if (isValidDate(this.day, month, this.year)) {
               this.month = month;
            }else{
                  System.out.println("This date doesnt exist");
            }
         }
         
            
          public int getYear() {
             return year;
          }
         
         public void setYear(int year){
            if (isValidDate(this.day, this.month, year)) {
                this.year = year;
            }else{
                  System.out.println("This date doesnt exist");
            }
         }
         
         public static void displayNumberOfDays(MyISEDate date2, MyISEDate date3){
             LocalDate d1 = LocalDate.of(date2.getYear(), date2.getMonth(), date2.getDay());
             LocalDate d2 = LocalDate.of(date3.getYear(), date3.getMonth(), date3.getDay());
             long daysBetween = ChronoUnit.DAYS.between(d1, d2);
            System.out.println("Days between: " + daysBetween);
      }
         
      
}
      
   
   
      
      