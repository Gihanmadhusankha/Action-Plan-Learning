import java.util.Scanner;

public class BankSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create accounts
        SavingAccount sa = new SavingAccount("Gihan", 101);
        CurrentAccount ca = new CurrentAccount("Madhushanka", 102);

        int choice;
        do {
            System.out.println("\n--- Bank Menu ---");
            System.out.println("1. Deposit in Saving Account");
            System.out.println("2. Withdraw from Saving Account");
            System.out.println("3. Show Saving Account Details");
            System.out.println("4. Deposit in Current Account");
            System.out.println("5. Withdraw from Current Account");
            System.out.println("6. Show Current Account Details");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch(choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double saDep = sc.nextDouble();
                    sa.deposit(saDep);
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double saWith = sc.nextDouble();
                    sa.withdraw(saWith);
                    break;
                case 3:
                    sa.showDetails();
                    break;
                case 4:
                    System.out.print("Enter amount to deposit: ");
                    double caDep = sc.nextDouble();
                    ca.deposit(caDep);
                    break;
                case 5:
                    System.out.print("Enter amount to withdraw: ");
                    double caWith = sc.nextDouble();
                    ca.withdraw(caWith);
                    break;
                case 6:
                    ca.showDetails();
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while(choice != 0);

        sc.close();
    }
}
