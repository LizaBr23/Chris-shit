class Array{
public static void main(String[] args){
   int[] list = {1,2,3,4,5};
   for (int i = 0; i < 5; i++){
      System.out.println(list[i]);
   }
   list[2] = 100;
   System.out.println("eeeeeeeeeee");
   for (int i = 0; i < 5; i++){
      System.out.println(list[i]);
   }
}
}