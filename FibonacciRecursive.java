public class FibonacciRecursive {

    // Recursive method to print Fibonacci numbers
    private static void printFibonacci(int n, int a, int b) {
         
         for (int i = 0; i<n; i++){
              
              System.out.println(a);

              int next = a+b;
              a = b;
              b = next;
          }
    }

    public static void main(String[] args) {
        printFibonacci(20, 0, 1);
    }
}