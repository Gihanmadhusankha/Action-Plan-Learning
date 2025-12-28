class CurrentAccount extends Account {
    private double balance;

    CurrentAccount(String name, int accountNumber) {
        super(name, accountNumber);
        balance = 0;
    }

    @Override
    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    @Override
    void withdraw(double amount) {
        if(amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Cannot withdraw! Minimum balance required.");
        }
    }

    @Override
    void showDetails() {
        super.showDetails();
        System.out.println("Balance: " + balance);
    }
}
