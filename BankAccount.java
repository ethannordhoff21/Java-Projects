public class BankAccount {

    //feild
    private double balance;


    //constructor

    //default constructor
    public BankAccount() {
        setBalance(0);
    }

    public BankAccount(double startingBalance) {
        setBalance(startingBalance);
    }

    

    // getters and setters
    private void setBalance(double balance) {
        if (balance < 1000000)
            this.balance = balance;
        else 
            System.out.println("Can not be over a milli");
    }

    public double getBalance() {
        return this.balance;
    }


    //methods
    public void deposit(double amount) {
        setBalance(getBalance() + amount);

    }

    public void withdraw(double amount) {
        setBalance(getBalance() - amount);
    }


    
}
