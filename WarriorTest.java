// Main class to demonstrate polymorphism
public class WarriorTest {
    public static void main(String[] args) {
        // Array of warriors using polymorphism
        Warrior[] warriors = {
            new ChineseWarrior(),
            new CelticWarrior(),
            new IndianWarrior()
        };

        // Call warCry for each warrior
        for (Warrior w : warriors) {
            w.move();
            doWarCry(w); // Dynamic dispatch (polymorphic call)
        }
    }
    
    static void doWarCry(Warrior inWarrior)
    {
        inWarrior.warCry();
    }
}

// Base class
class Warrior {
    public void warCry() {
        System.out.println("Generic war cry!");
    }
    
    public void move() {
        System.out.println("I run fast");
    }
}

// Subclass 1
class ChineseWarrior extends Warrior {
    @Override
    public void warCry() {
        System.out.println("For the Emperor and the Dragon!");
    }
}

// Subclass 2
class CelticWarrior extends Warrior {
    @Override
    public void warCry() {
        System.out.println("For the clans and the old gods!");
    }
}

// Subclass 3
class IndianWarrior extends Warrior {
    @Override
    public void warCry() {
        System.out.println("For the people and the gods!");
    }
}