public class MagicBoxGeneric{

    public interface Item {
        String info();
    }

    public static class MagicBox<T extends Item> {
        private T item;
        
        public void put(T item) {
            this.item = item;
        }

        public T get() {
            return item;
        }

        public void describe() {
            if (item == null) {
                System.out.println("The box is empty.");
            } else {
                System.out.println("The box contains: " + item.info());
            }
        }
    }


    public static class Weapon implements Item {
        private String name;
        private int damage;

        public Weapon(String name, int damage) {
            this.name = name;
            this.damage = damage;
        }
        @Override
        public String info() {
            return name + " (Damage: " + damage + ")";
        }
    }


    public static class Potion implements Item {
        private String name;
        private int healing;

        public Potion(String name, int healing) {
            this.name = name;
            this.healing = healing;
        }
        @Override
        public String info() {
            return name + " (Healing: " + healing + ")";
        }
    }


    public static class Treasure implements Item {
        private String name;

        public Treasure(String name) {
            this.name = name;
        }
        @Override
        public String info() {
            return "Treasure: " + name;
        }
    }


    public static void main(String[] args) {
        MagicBox<Weapon> weaponBox = new MagicBox<>();
        MagicBox<Potion> potionBox = new MagicBox<>();
        MagicBox<Treasure> treasureBox = new MagicBox<>();

        weaponBox.put(new Weapon("Elven Sword", 15));
        potionBox.put(new Potion("Health Potion", 20));
        treasureBox.put(new Treasure("Jeweled Crown"));

        weaponBox.describe();
        potionBox.describe();
        treasureBox.describe();
    }
}