
 
 
   




import java.util.Scanner;

public class BattleShip {

   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int Score = 100;
      int row = 0;
      int column = 0;
      boolean input = false;
      boolean input2 = false;
      
      currentOutput = "";
      char miss = 79;
      char hit = 88;
           
           
           
      //input staff Aidan 
      while (Score > 0) {
       //row input
       while (input == false) {
         try {
             System.out.println("Enter row (0-9): ");      
             row = sc.nextInt();
               if ( row < 0 || row > 9) {
                  System.out.println("Invalid input, please enter a row between 0-9.");
                  } else {
                     input = true;
                     }
         }
         catch (Exception er) {
             System.out.println("Invalid input, please enter a row between 0-9.");
             sc.nextLine(); //stops it reading blank space and looping infi.
         }
       }//end of first while loop
       
       //column input
       while (input2 == false) {
         try {
             System.out.println("Enter column (0-9): ");      
             column = sc.nextInt();
               if ( column < 0 || column > 9) {
                  System.out.println("Invalid input, please enter a column between 0-9.");
                  } else {
                     input2 = true;
                     }
         }
         catch (Exception er) {
             System.out.println("Invalid input, please enter a column between 0-9.");
             sc.nextLine(); //stops it reading blank space and looping infi.
         }
       }//end of second while loop      
       
     Score--;  
     System.out.println("Current score: " + Score);
     input = false;
     input2 = false;
     }//end of main while loop
     
     for(int i=0;i<grid.length;i++){
         for(int j=0;j<grid[i].length;j++){
            if(grid[i][j]==0){
               System.out.print("- ");
            }
            if(grid[i][j]==1){
               System.out.print("0 ");
            }
            if(grid[i][j]==2){
               System.out.print("x ");
            }        
         }
         
      System.out.println();
      }
      
         if (array[user_row][user_column] == "yes"){
         currentOutput = "You hit a boat!";
        // array[user_row][user_column] show the hit boat
        user_array[user_row][user_column] = hit;
      } else{
         currentOutput = "You missed!";
         // array[user_row][user_column] show the miss 
        user_array[user_row][user_column] = miss; 
      }
      
        
   }
}  