class GCObject{ 
   static int num = 1;

   @Override
   protected void finalize() throws Throwable{
      System.out.println("Garbage collection is happening");
      System.out.println("Thread name: "+ Thread.currentThread().getName());
   }

}


public class GarbageCOllection{
   public static void main(String[] args){
      GCObject myObj = new GCObject();
      myObj = null;
      System.gc();
      try{
         Thread.sleep(10);
      }
      catch(InterruptedException e){
         System.out.println("Didnt work");
      }
      System.out.println("Static number: "+GCObject.num);
   }
}
   