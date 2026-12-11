import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();
        boolean running = true;

        while (running) {
            System.out.println("\n===== BANKING MENU =====");
            System.out.println("1. Open account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Mini-statement");
            System.out.println("6. View all accounts");
            System.out.println("7. Exit");
            System.out.print("Choose: ");

            try {
                int choice = sc.nextInt();
                sc.nextLine(); // clear newline

                switch (choice) {
                    case 1: openAccount(bank, sc); break;
                    case 2: {
                        System.out.print("Account number: ");
                        String no = sc.nextLine();
                        System.out.print("Amount: ");
                        double amt = sc.nextDouble();
                        sc.nextLine();
                        bank.deposit(no, amt);
                        System.out.println("Deposit successful.");
                        break;
                    }
                    case 3: {
                        System.out.print("Account number: ");
                        String no = sc.nextLine();
                        System.out.print("Amount: ");
                        double amt = sc.nextDouble();
                        sc.nextLine();
                        bank.withdraw(no, amt);
                        System.out.println("Withdrawal successful.");
                        break;
                    }
                    case 4: {
                        System.out.print("From account: ");
                        String from = sc.nextLine();
                        System.out.print("To account: ");
                        String to = sc.nextLine();
                        System.out.print("Amount: ");
                        double amt = sc.nextDouble();
                        sc.nextLine();
                        bank.transfer(from, to, amt);
                        System.out.println("Transfer successful.");
                        break;
                    }
                    case 5: {
                        System.out.print("Account number: ");
                        bank.printMiniStatement(sc.nextLine());
                        break;
                    }
                    case 6: bank.printAllAccounts(); break;
                    case 7: running = false; break;
                    default: System.out.println("Invalid choice.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number.");
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Thank you for banking with us.");
        sc.close();
    }

    private static void openAccount(Bank bank, Scanner sc) throws Exception {
        System.out.print("Type (1 Savings, 2 Current, 3 Loan): ");
        int type = sc.nextInt();
        sc.nextLine();
        System.out.print("Account number: ");
        String no = sc.nextLine();
        System.out.print("Holder name: ");
        String name = sc.nextLine();

        switch (type) {
            case 1: {
                System.out.print("Opening balance: ");
                double bal = sc.nextDouble();
                sc.nextLine();
                bank.openAccount(new SavingsAccount(no, name, bal));
                break;
            }
            case 2: {
                System.out.print("Opening balance: ");
                double bal = sc.nextDouble();
                sc.nextLine();
                bank.openAccount(new CurrentAccount(no, name, bal));
                break;
            }
            case 3: {
                System.out.print("Loan amount: ");
                double amt = sc.nextDouble();
                System.out.print("Interest rate (e.g. 0.10): ");
                double rate = sc.nextDouble();
                sc.nextLine();
                bank.openAccount(new LoanAccount(no, name, amt, rate));
                break;
            }
            default:
                System.out.println("Invalid account type.");
                return;
        }
        System.out.println("Account opened.");
    }
}