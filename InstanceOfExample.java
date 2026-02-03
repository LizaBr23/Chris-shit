public class InstanceOfExample {
    public static void main(String[] args) {
        Animal a1 = new Dog();
        Animal a2 = new Cat();
        Animal a3 = new Animal();

        // Using instanceof to check the actual type of the objects
        System.out.println("a1 instanceof Dog: " + (a1 instanceof Dog));       // true
        System.out.println("a1 instanceof Cat: " + (a1 instanceof Cat));       // false
        System.out.println("a1 instanceof Animal: " + (a1 instanceof Animal)); // true

        System.out.println("a2 instanceof Cat: " + (a2 instanceof Cat));       // true
        System.out.println("a2 instanceof Animal: " + (a2 instanceof Animal)); // true
        System.out.println("a3 instanceof Dog: " + (a3 instanceof Dog));       // false

        // Example of using instanceof before casting
        if (a1 instanceof Dog) {
            Dog dog = (Dog) a1;  // Safe downcast
            dog.sound();
            dog.bark();
        }

        if (a2 instanceof Cat) {
            Cat cat = (Cat) a2;  // Safe downcast
            cat.sound();
        }
    }
}

// A simple class hierarchy
class Animal {
    void sound() {
        System.out.println("Some generic animal sound");
    }
}

class Dog extends Animal {
    void sound() {
        System.out.println("howl!");
    }
    
    void bark() {
        System.out.println("Bark!");
    }
}

class Cat extends Animal {
    void sound() {
        System.out.println("Meow!");
    }
}