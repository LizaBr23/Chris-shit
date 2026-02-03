import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class TestMyISEDate{
   public static void main(String[] args){
      //non-existing date
      MyISEDate date1 = new MyISEDate(29,2,2023);
      date1.displayDate();
      
      //existing date
       MyISEDate date2 = new MyISEDate(1, 9, 2025);
        date2.displayDate();
        
      //current
      
      MyISEDate date3 = new MyISEDate();
      date3.displayDate();
      
     
      
      MyISEDate.displayNumberOfDays(date2, date3);
      
   }
}  
      
      