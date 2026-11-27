
import java.util.ArrayList;

public class Bank {

    private String name;
    private ArrayList<Client> clList;
    private ArrayList<Account> acList;

    // Constructor
    public Bank(String name) {
        this.name = name;
        clList = new ArrayList<>();
        acList = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArrayList<Client> getClList() {
        return clList;
    }

    public ArrayList<Account> getAcList() {
        return acList;
    }

    // a. Add Client
    public Client addClient(Person p) {

        Client c = new Client(p);
        clList.add(c);

        return c;
    }

    // b. Add Account
    public Account addAccount(String id, float amount, Client c) {

        Account a = new Account(amount, c);
        a.setNumber(Integer.parseInt(id));

        acList.add(a);
        c.addAccount(a);

        return a;
    }

    // c. Search Account
    public Account searchAccount(String id) {

        for (Account a : acList) {

            if (String.valueOf(a.getNumber()).equals(id)) {
                return a;
            }
        }

        return null;
    }

    // d. Remove Client
    public boolean removeClient(String id) {

        for (Client c : clList) {

            if (String.valueOf(c.getId()).equals(id)) {

                acList.removeAll(c.getAcList());
                clList.remove(c);

                return true;
            }
        }

        return false;
    }

    // e. Calculate Total Amount
    public float totalAmount() {

        float total = 0;

        for (Account a : acList) {
            total += a.getAmount();
        }

        return total;
    }

    // f. Search Customer by CNIC
    public Client searchCustomerDetail(String CNIC) {

        for (Client c : clList) {

            if (c.getPersonDetails().getCnic().equals(CNIC)) {
                return c;
            }
        }

        return null;
    }

    // toString
    @Override
    public String toString() {

        return "Bank Name: " + name +
                "\nTotal Clients: " + clList.size() +
                "\nTotal Accounts: " + acList.size() +
                "\nTotal Amount: " + totalAmount();
    }
}
