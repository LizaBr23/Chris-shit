java.util.Scanner;

public class BankAccount{
   private double balance;
   
   public deposit(double x){
      balance += x;
      return balance;
   }
   
   public withdraw(double x){
//if
      balance -= x;
      return balance;
   }
   
   public checkBalance{
      return balance;
   }
   
}

public class Main{
   System.out.println("Choose an option: \n1)Deposit funds into the account\n2)Withdraw funds from the account\n3)Check the current balance\n4)Exit the program");
   Scanner scanner = new Scanner(System.in);
   String option = scanner.nextInt();
   
   if (option == 1){
      
      
      
      