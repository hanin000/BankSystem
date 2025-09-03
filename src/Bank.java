import java.util.ArrayList;

public class Bank {

    //private for Encapsulation
    private String name ;
    private ArrayList<Customer> customers;
    private ArrayList<Account> accounts;


    //constructor
    public Bank(String name) {
        //use this because the parameter name (name) is the same as the instance variable (name).
        this.name = name;
        //We initialize the lists so that they are not null
        this.customers = new ArrayList<>();
        this.accounts = new ArrayList<>();
    }

    // Getter for name
    public String getName() {
        return name;
    }


    // add new customer
    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    // add new account
    public void addAccount(Account account) {
        accounts.add(account);
    }

    //search for ID
    public Customer findCustomer(String customerId) {
        for (Customer c : customers) {
            if (c.getId().equals(customerId)) {
                return c;
            }
        }
        return null;
    }

    // البحث عن حساب برقم الحساب
    public Account findAccount(String accountNumber) {
        for (Account a : accounts) {
            if (a.getAccountNo().equals(accountNumber)) {
                return a;
            }
        }
        return null;
    }
}
