import java.util.List;
import java.util.Set;
import java.util.ArrayList;   
import java.util.HashSet;  
import java.util.TreeSet;

public class SetP{
   public static void main(String[] args){
      List<String> names = new ArrayList<>();
      names.add("Liza");
      names.add("Liza");
      names.add("Liza");
      names.add("Shea");
      Set<String> namesNoDup = new HashSet<>();
      for(String n : names){
         namesNoDup.add(n);
      }
      System.out.println("Set \n"+ namesNoDup);
      
      String line = "Hello World AAAA BBBB.";
      TreeSet<String> t = new TreeSet<>();
      String regex = "[,\\.\\s]";
      String[] array = line.split(regex);
      for(String a : array){
         t.add(a);
      }
      System.out.println("TreeSet \n"+ t);
    }
}
      