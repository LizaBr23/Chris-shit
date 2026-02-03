interface Flyable {
    void fly(); // abstract by default
}

class Bird implements Flyable {
  //   @Override
//     public void fly() {
//         System.out.println("Bird flies");
//     }
}

class Airplane implements Flyable {
   //  @Override
//     public void fly() {
//         System.out.println("Airplane flies");
//     }
}

public class Interface {
    public static void main(String[] args) {
        Flyable b = new Bird();      // Bird object using Flyable reference
        Flyable a = new Airplane();  // Airplane object using Flyable reference

       //  b.fly(); // Calls Bird's fly()
//         a.fly(); // Calls Airplane's fly()
    }
}