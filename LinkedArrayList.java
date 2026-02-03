import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List; 
import java.util.Random;

public class LinkedArrayList{

      private static long insertion(List<Integer> list){
         long start = System.currentTimeMillis();
         for(int i = 0; i<10000; i++){
            list.addFirst(i);
         }
         long end = System.currentTimeMillis();
         return (end-start);
      }
      
       private static long randomAccess(List<Integer> list){
         Random rand = new Random();
         for(int i = 0; i<10000; i++){
            list.add(i);
         }
         
         long start = System.currentTimeMillis();
         
         for(int i = 0; i<list.size(); i++){
            int index = rand.nextInt(list.size());
            list.get(index);
         }
         
         long end = System.currentTimeMillis();
         return (end-start);
      }
      
      
      private static long deletion(List<Integer> list){
         for(int i = 0; i<10000; i++){
            list.addFirst(i);
         }
         long start = System.currentTimeMillis();
         for(int i = 0; i<10000; i++){
            list.remove(0);
         }
         long end = System.currentTimeMillis();
         return (end-start);
      }
      
      
      
   public static void main(String[] args){
      List<Integer> array = new ArrayList<>();
      List<Integer> linked = new LinkedList<>();
      
      System.out.println("Time for massive inserion for ArrayList: "+ insertion(array));
      System.out.println("Time for massive inserion for LinkedList: "+ insertion(linked));
      System.out.println("Time for random accessing for ArrayList: "+ randomAccess(array));
      System.out.println("Time for random accessing  for LinkedList: "+ randomAccess(linked));
      System.out.println("Time for massive deletion for ArrayList: "+ deletion(array));
      System.out.println("Time for massive deletion for LinkedList: "+ deletion(linked));
   }
}