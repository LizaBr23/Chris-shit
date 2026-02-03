class Person {
    String name;
    int age;
    
    Person(){
      this("Unknown", 0);
      System.out.println("Default constructor");
   }
   
    Person(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Parameterized constructor");
    }
}

public class Cascading2 {
    public static void main(String[] args) {
        Person p = new Person("James Mark", 27);
    }
}