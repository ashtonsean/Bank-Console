import java.util.ArrayList;
import java.util.Scanner;


    public class Bank {
        Scanner scan = new Scanner(System.in);
        ArrayList<Account> accounts = new ArrayList<>();

        public Account findAccount(String name, int pin) {
        for (Account acc : accounts) {
            if (acc.name.equals(name) && acc.pin == pin) {
                return acc;
            }
        }
        return null;
    }

    public void openAccount(){
        System.out.print("Enter your name: ");
        String name = scan.next();

        System.out.print("Enter pin: ");
        int pin = scan.nextInt();

        if (pin < 1000 || pin > 9999) {
            System.out.println("Pin must be 4 digits!");
            return;
        } 

        Account newAccount = new Account(name,pin);
        accounts.add(newAccount);

        System.out.println("Account created successfully.");

    }

        public void checkAccount(){
        int attempts = 0;
        System.out.print("Enter your Name: ");
        String name = scan.next();
        while (attempts < 3) {
            System.out.print("Enter your pin: ");
            int pin = scan.nextInt();
            Account acc = findAccount(name, pin);

            if (acc != null) {
                System.out.println("Account Number: " + acc.accountNumber);
                System.out.println("Name: " + acc.name);
                System.out.println("Balance: " + acc.balance);
                System.out.println();
                while (true) {
                    System.out.println();
                    System.out.println("1. Deposit");
                    System.out.println("2. Withdraw");
                    System.out.println("3. Transaction History");
                    System.out.println("4. Back to main menu.");
                    System.out.println();
                    System.out.println("Enter your choice");
                    int choice = scan.nextInt();
                    switch (choice) {
                        case 1:
                            deposit(acc);
                            break;
                        case 2:
                            withdraw(acc);
                            break;
                        case 3:
                            viewTransaction(acc);
                            break;
                        case 4: 
                            return;
                        default:
                            System.out.println("Invalid Choice!");
                    }
                }
            }
            else{
                attempts ++;
                System.out.println("Wrong pin! Attempts left : " + (3 - attempts));
               
            } 
        }
        System.out.println("Too many attempts.");
    }

    public void deposit(Account acc) {
        System.out.print("Enter the money you want to deposit: ");
        double amount = scan.nextDouble();
        if (amount > 0) {
            acc.balance += amount;
            acc.transaction.add("Deposited : $" + String.format("%.2f", amount));
            System.out.printf("Deposit successful! New balance: $%.2f", acc.balance);
            System.out.println();
        } else {
            System.out.println("Invalid amount.");
        }
    }

    public void withdraw(Account acc) {
        System.out.print("Enter the amount to withdraw: ");
        double amount = scan.nextDouble();
        if (amount > 0 && amount <= acc.balance) {
            acc.balance -= amount;
             acc.transaction.add("Withdrew: $" + String.format("%.2f", amount));
            System.out.printf("Successful withdrawal! New balance : $%.2f", acc.balance);
            System.out.println();
        }else if (amount > acc.balance) {
            System.out.println("Insufficient balance!");
        } else {
            System.out.println("Invalid amount.");
        }
    }

    public void viewTransaction(Account acc) {
        if (acc.transaction.isEmpty()) {
            System.out.println("There's no transaction yet.");
        } else {
            System.out.println("------Transaction History-------");
            for (String t : acc.transaction) {
                System.out.println(t);
            }
        }
    }


}
