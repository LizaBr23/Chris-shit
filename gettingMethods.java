import java.lang.reflect.Method;
public class gettingMethods {
    public static void main(String[] args) {
        System.out.println("");
        System.out.println("");
        Manager manman = new Manager("James", 1800);
        Developer devdev = new Developer("Jill", 3200);
        manman.displayInfo();
        System.out.printf("Their annual bonus is: %2f%n",manman.calculateAnnualBonus());        
        System.out.println("");
        devdev.displayInfo();
        System.out.printf("Their annual bonus is: %2f%n",devdev.calculateAnnualBonus());
   
        System.out.println("");
        Method[] methods = devdev.getClass().getMethods();
        for (Method m : methods){
             System.out.println(m.getName());
         }
    }
}

abstract class Employee {
    
    protected String name="";
    protected double monthlySalary=0;

    protected static int idCount=0;
    protected int id=0;

    private Employee(){
        System.out.println("impossible");
    }

    public Employee(String name, double monthlySalary){
        this.name=name;
        this.monthlySalary=monthlySalary;
        this.id=idCount;
        idCount+=1;
    }

    // — a concrete method that prints the employee’s name and monthly salary.
    public void displayInfo(){
        System.out.printf("Name: %s%n",name);
        System.out.printf("Monthly salary: %2f%n",monthlySalary);
        System.out.printf("Employee ID: %d%n",id);
    }

    public abstract double calculateAnnualBonus(); 
}

class Manager extends Employee {
    Manager(String name, double monthlySalary){
        super(name, monthlySalary);
    }
    public double calculateAnnualBonus(){
        double bonus=0;
        bonus=0.2*(monthlySalary*12);
        return bonus;
    }
}

class Developer extends Employee {
    Developer(String name, double monthlySalary){
        super(name, monthlySalary);
    }
    public double calculateAnnualBonus(){
        double bonus=0;
        bonus=0.2*(monthlySalary*12);
        bonus+=1000;
        return bonus;
    }
}