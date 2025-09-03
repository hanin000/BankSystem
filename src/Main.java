import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank("EASY BANK");
        Scanner scanner = new Scanner(System.in);

        while (true){
            System.out.println("\n=== Welcome to " + bank.getName() + " ===");
            System.out.println("1. Add Customer");
            System.out.println("2. Create Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Check Balance");
            System.out.println("6. Exit");
            System.out.print("Please enter the number of the operation you want to perform: ");

            int choice = scanner.nextInt();
            scanner.nextLine();


            switch (choice) {
                case 1:
                    System.out.print("Enter Customer ID: ");
                    String cid = scanner.nextLine();
                    System.out.print("Enter Customer Name: ");
                    String cname = scanner.nextLine();
                    Customer c = new Customer(cid, cname);
                    bank.addCustomer(c);
                    System.out.println("Operation completed successfully!");
                    System.out.println("We wish you a pleasant banking experience.");
                    break;
                case 2:
                    System.out.print("Enter Account Number: ");
                    String accNum = scanner.nextLine();
                    System.out.print("Enter Customer ID for this account: ");
                    String custId = scanner.nextLine();
                    Customer owner = bank.findCustomer(custId);
                    if (owner != null) {
                        Account acc = new Account(accNum, owner, 0);
                        bank.addAccount(acc);
                        System.out.println("Account created successfully! Your new account has been added under your customer ID. Welcome to our bank!");
                    } else {
                        System.out.println("Customer not found!");
                    }
                    break;
                case 3:
                    System.out.print("Enter Account Number: ");
                    String depAccNum = scanner.nextLine();
                    Account depAcc = bank.findAccount(depAccNum);

                    if (depAcc != null) {
                        System.out.print("Enter amount to deposit: ");
                        String amountStr = scanner.nextLine(); // قراءة كسطر
                        float amount = Float.parseFloat(amountStr);

                        if (amount > 0) {
                            depAcc.deposit(amount);
                            System.out.println("Deposit completed successfully! The amount has been added to your account. We wish you a wonderful day!");
                        } else {
                            System.out.println("Invalid amount! Must be greater than 0.");
                        }
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    String wAccNum = scanner.nextLine();
                    Account wAcc = bank.findAccount(wAccNum);
                    if (wAcc != null) {
                        System.out.print("Enter amount to withdraw: ");
                        float amount = scanner.nextFloat();
                        wAcc.withdraw(amount);
                        System.out.println("Withdrawal completed successfully! The amount has been deducted from your account. We wish you a pleasant day!");
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;
                case 5:
                    System.out.print("Enter Account Number: ");
                    String checkAccNum = scanner.nextLine();
                    Account checkAcc = bank.findAccount(checkAccNum);
                    if (checkAcc != null) {
                        System.out.println("Your Balance is: " + checkAcc.getBalance() + "$");
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;
                case 6:
                    System.out.println("Goodbye!");
                    scanner.close();
                    System.exit(0);
            }
        }

    }
}