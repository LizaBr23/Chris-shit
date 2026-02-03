public class Triangles{
   public static void main(String[] args){
   
      //1
      for (int i = 1; i < 6; i++){
         String output = "";
         for (int j = 0; j < i; j++){
            output += "*";
         }
         System.out.println(output);
      }
      
      //2 
      for (int i = 1; i < 6; i++){
         String output = "";
         for (int j = 6; j > i; j--){
            output += " ";
         }
         for (int k = 0; k < i; k++){
            output += "*";
         }
         
         System.out.println(output);
      }
      
      
      //3 
      int n = 9;
      
      for (int i = 1; i <= n; i +=2){
         String output = "";
         int g = (n - i)/2 ;
         
         for (int m = 0; m < g; m++){
           output += " ";
         }
         
         for (int j = 0; j < i; j ++){
            output += "*";
         }
         
          for (int h = 0; h < g; h++){
           output += " ";
         }
         System.out.println(output);
       }
       
       System.out.println();
       //4
       for (int i = 5; i > 0; i--){
         String output = "";
         for (int j = 1; j <= i; j++){
            output += "*";
         }
         System.out.println(output);
      }
   }
}