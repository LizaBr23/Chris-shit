public class Factorial {

    // Recursive method to print Fibonacci numbers
    private static void printFactorial(int n, int a, int b) {
        if (n == 0) {
            return;                      }

        System.out.println(a);  
        
       printFibonacci(n - 1, b, a + b);
    }

    public static void main(String[] args) {

        printFactorial(20, 0, 1);
    }
}