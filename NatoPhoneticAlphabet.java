import java.util.Scanner;

class Nato{
   static final String[] letters;
   static final String[] nato;
   
   static {
       letters = new String[] {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z"};
       nato = new String[]  {"Alpha", "Bravo", "Charlie", "Delta", "Echo", "Foxtrot", "Golf", "Hotel", "India", "Juliett", "Kilo", "Lima", "Mike", "November", "Oscar", "Papa", "Quebec", "Romeo", "Sierra", "Tango", "Uniform", "Victor", "Whiskey", "X-ray", "Yankee", "Zulu"};
   }
}

public class NatoPhoneticAlphabet{
   public static void main(String[] args){
      Scanner scanner = new Scanner(System.in);
      System.out.println("Enter a word");
      String input = scanner.nextLine().toUpperCase();
      System.out.println("nato version");
      for (int i = 0; i < input.length(); i++){
         char c = input.charAt(i);
         int index = -1;
         for (int j = 0; j < Nato.letters.length; j++) {
                if (Nato.letters[j].charAt(0) == c) {
                    index = j;
                    break;
                }
            }
          
         if (index != -1) {
                System.out.print(Nato.nato[index] + " ");
            } else {
                System.out.print(c + " "); 
            }
          
     }
       

}
}