class Animal{
   String name;
   int age;
   
   Animal(String name, int age){
        System.out.println("Animal constructor");
        this.name = name;
        this.age = age;
        System.out.println(this.name + this.age);
    }
   
}

class Dog extends Animal{
   String name;
   int age;
   
   Dog(String name, int age){
      super(name,age);
      System.out.println("Dog constructor");
      System.out.println(name + age);
   }
}

public class Cascading{
   public static void main(String[] args){
      Animal anim = new Animal("Spuddyyy",2);
      Dog dog = new Dog("Spuddyyy",2);
   }
}
      

      