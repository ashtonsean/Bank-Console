import java.util.ArrayList;

public class Account {
    int nextAccountNumber = 1;
     String name;
        int pin;
        double balance;
        int accountNumber;
        ArrayList<String> transaction = new ArrayList<>();

        public Account(String name,int pin) {
            this.name = name;
            this.pin = pin;
            this.balance = 0.00;
            this.accountNumber = nextAccountNumber++;
           
        }
}
