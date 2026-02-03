public class MyThread extends Thread{

   public static int total = 0;
   
   private int start;
   private int end;
   
   public MyThread(int start,int end){
      this.start = start;
      this.end = end;
   }
   @Override
   public void run() {
      for (int i = start; i <= end; i++) {
          total += i;
      }
  }
 
   public static void main(String[] args){
      
        MyThread t1 = new MyThread(0, 1000);
        MyThread t2 = new MyThread(1001, 2000);
        MyThread t3 = new MyThread(2001, 3000);
        MyThread t4 = new MyThread(3001, 4000);
        MyThread t5 = new MyThread(4001, 5000);
        MyThread t6 = new MyThread(5001, 6000);
        MyThread t7 = new MyThread(6001, 7000);
        MyThread t8 = new MyThread(7001, 8000);
        MyThread t9 = new MyThread(8001, 9000);
        MyThread t10 = new MyThread(9001, 10000);
        
        long start = System.currentTimeMillis();
         
        t1.start(); t2.start(); t3.start(); t4.start(); t5.start();
        t6.start(); t7.start(); t8.start(); t9.start(); t10.start();

      try{
        t1.join(); t2.join(); t3.join(); t4.join(); t5.join();
        t6.join(); t7.join(); t8.join(); t9.join(); t10.join();  
            }
            catch(InterruptedException e){
            e.printStackTrace();
         }
         
          long end = System.currentTimeMillis();
      System.out.println("The sum threaded is "+total);
      System.out.println("it took "+ (end-start)+"ms");
      
      
      start = System.currentTimeMillis();
      int seq = 0;
        for (int i = 1; i <= 10000; i++) {
            seq += i;
        }
       end = System.currentTimeMillis();
        System.out.println("Sequential sum: " + seq);
      System.out.println("it took "+ (end-start)+"ms");

      
   }
}


      