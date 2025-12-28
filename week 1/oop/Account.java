abstract class Account {
    protected String name;
    protected int accountNumber;

    Account(String name, int accountNumber) {
        this.name = name;
        this.accountNumber = accountNumber;
    }

    abstract void deposit(double amount);
    abstract void withdraw(double amount);

    void showDetails() {
        System.out.println("Account Name: " + name);
        System.out.println("Account Number: " + accountNumber);
    }
}
