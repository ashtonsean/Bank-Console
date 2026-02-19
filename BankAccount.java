import java.util.Scanner;
import java.io.Console;
import java.util.ArrayList;

public class BankAccount {
    Scanner scan = new Scanner(System.in);
    
       public static void main(String[] args) {
            Bank bank = new Bank();
            while (true) {
                System.out.println();
                System.out.println("-------Welcome to banking System-------");
                
                System.out.println("1. Open Account");
                System.out.println("2. Check Account");
                System.out.println("3. Exit");
                System.out.println();
                System.out.print("Choose a number you want to do: ");
                int choice = bank.scan.nextInt();

                switch (choice) {
                    case 1: 
                        bank.openAccount(); 
                    break;
                    case 2: 
                        bank.checkAccount(); 
                    break;
                    case 3: 
                        System.out.println("Thank you for using our banking system. Goodbye!");
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                    
                } 
        }
    }

}


