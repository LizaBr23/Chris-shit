class Animal{

   String name;
   
   public Animal(String name){
      this.name = name;
   }
   
   void makeSound(){
      System.out.println("SOme generic animal sound");
   }
   
}

class Dog extends Animal{
   
   int kilos;
   String ownerName;
   
   public Dog(String name, int kilos){
      super(name);
      this.kilos = kilos;
   }
   
   @Override 
   void makeSound(){
      System.out.println("Woof");
      super.makeSound();
   }
   
   void setOwnerName(String ownerName){
      this.ownerName = ownerName;
      
   }
   
   public String getOwnerName(){
      return ownerName;
   }
}

class Cat extends Animal{
   int kilos;
   
   public Cat(String name, int kilos){
      super(name);
      this.kilos = kilos;
   }
   
   @Override 
   void makeSound(){
      System.out.println("Meow");
      super.makeSound();
   }
   
} 
   
public class AnimalInheritance{
   public static void main(String[] args){
      Dog myDog = new Dog("Spuddy", 14);
      Cat myCat = new Cat("Spuddy", 14);
      myCat.makeSound();
      myDog.makeSound();
   }
}    