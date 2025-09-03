public class Account {
    private String accountNo;
    private Customer name;
    private float balance;

    // Constructor

    public Account(String accountNo, Customer name, float balance) {
        this.accountNo = accountNo;
        this.name = name;
        this.balance = balance;
    }



    // Getters
    public String getAccountNo() {
        return accountNo;
    }

    public Customer getName() {
        return name;
    }

    public float getBalance() {
        return balance;
    }


    //deposit money
    public void deposit(float amount) {
        if (amount > 0) {
                balance += amount;
        }
    }

    // withdraw money
    public boolean withdraw(float amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }


}
