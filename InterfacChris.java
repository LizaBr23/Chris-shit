class InterfacChris implements A,B {
   @Override
   public void doSomething() {
   
        //Alternatively, you could call A's method explicitly like this:
        A.super.doSomething(); // Calls the default method from interface A
        
       // Resolving ambiguity by explicitly calling A's method or B's method
       B.super.doSomething(); // Calls the default method from interface B
 

   
   }

    public static void main(String[] args) {
        InterfacChris main = new InterfacChris();
        main.doSomething(); // This will call B's default method
    }
}

interface A {
    default void doSomething() {
        System.out.println("Doing something in A");
    }
}

interface B {
    default void doSomething() {
        System.out.println("Doing something in B");
    }
}