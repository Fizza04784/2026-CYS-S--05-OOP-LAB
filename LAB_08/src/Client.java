
import java.util.ArrayList;

public class Client {

    // Attributes
    private String id;
    private Person personDetails;
    private ArrayList<Account> accountList;

    private static int count = 0;

    // Constructor
    public Client(String id, Person personDetails) {
        this.id = id;
        this.personDetails = personDetails;
        this.accountList = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Person getPersonDetails() {
        return personDetails;
    }

    public void setPersonDetails(Person personDetails) {
        this.personDetails = personDetails;
    }

    public ArrayList<Account> getAccountList() {
        return accountList;
    }

    public void setAccountList(ArrayList<Account> accountList) {
        this.accountList = accountList;
    }

    public static int getCount() {
        return count;
    }

    // Add Account
    public void addAccount(Account a) {
        accountList.add(a);
        count++;
    }

    // Calculate total amount
    public float totalAmount() {
        float total = 0;

        for (Account a : accountList) {
            total += a.getAmount();
        }

        return total;
    }

    // Withdraw money
    public float withdraw(float amount, String accNo) {

        for (Account a : accountList) {
            if (a.getNumber().equals(accNo)) {
                return a.withdraw(amount);
            }
        }

        System.out.println("Account not found!");
        return -1;
    }

    // Deposit money
    public float deposit(float amount, String accNo) {

        for (Account a : accountList) {
            if (a.getNumber().equals(accNo)) {
                return a.deposit(amount);
            }
        }

        System.out.println("Account not found!");
        return -1;
    }

    // toString method
    @Override
    public String toString() {

        String result = "Client ID: " + id +
                "\nPersonal Details:\n" + personDetails +
                "\nTotal Amount: " + totalAmount();

        for (Account a : accountList) {
            result += "\n" + a.toString();
        }

        return result;
    }
}

