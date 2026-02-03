public class ThreadExample{
   public static void main(String[] args){
      Thread thread_A = new Thread(new Loop("Theread A"));
      Thread thread_B = new Thread(new Loop("Theread B"));
      
      thread_A.start();
      thread_B.start();
   }
}

class Loop implements Runnable {
   String name;
   public Loop(String name){
      this.name = name;
   }
   
   public void run(){
      for(int i = 0; i < 6; i++){
         System.out.println(name+": "+i);
         try{
            Thread.sleep(500);
            }
         catch(InterruptedException e){
            e.printStackTrace();
         }
      }
   }
}
   