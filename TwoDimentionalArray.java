public class TwoDimentionalArray{
   public static void main(String[] args){
      int [] [] myNum = { {1,4,2}, {3,6,8}};
      for (int i = 0; i< myNum.length; i++){
         for(int k = 0; k < myNum[i].length; k++){
            System.out.println(myNum[i][k]);
         }
      }
   }
}