
import java.util.ArrayList;

public class Bank {

    // Attributes
    private String name;
    private ArrayList<Client> ClList;
    private ArrayList<Account> AcList;

    // Constructor
    public Bank(String name) {
        this.name = name;
        ClList = new ArrayList<>();
        AcList = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArrayList<Client> getClList() {
        return ClList;
    }

    public void setClList(ArrayList<Client> ClList) {
        this.ClList = ClList;
    }

    public ArrayList<Account> getAcList() {
        return AcList;
    }

    public void setAcList(ArrayList<Account> AcList) {
        this.AcList = AcList;
    }

    // Add Client
    public Client addClient(Person p) {

        String id = "CL" + (ClList.size() + 1);

        Client c = new Client(id, p);

        ClList.add(c);

        return c;
    }

    // Add Account
    public Account addAccount(String id, float amount, Client c) {

        if (!ClList.contains(c)) {
            System.out.println("Client does not belong to this bank!");
            return null;
        }

        Account a = new Account(amount, c);

        a.setNumber(id);

        c.addAccount(a);
        AcList.add(a);

        return a;
    }

    // Search Account
    public Account searchAccount(String id) {

        for (Account a : AcList) {

            if (a.getNumber().equals(id)) {
                return a;
            }
        }

        return null;
    }

    // Remove Client
    public boolean removeClient(String id) {

        for (Client c : ClList) {

            if (c.getId().equals(id)) {

                AcList.removeAll(c.getAccountList());

                ClList.remove(c);

                return true;
            }
        }

        return false;
    }

    // Calculate total amount
    public float totalAmount() {

        float total = 0;

        for (Account a : AcList) {
            total += a.getAmount();
        }

        return total;
    }

    // Search Customer by CNIC
    public Client searchCustomerDetail(String CNIC) {

        for (Client c : ClList) {

            if (c.getPersonDetails().getCNIC().equals(CNIC)) {
                return c;
            }
        }

        return null;
    }

    // toString method
    @Override
    public String toString() {

        String result = "Bank Name: " + name;

        result += "\nTotal Clients: " + ClList.size();

        result += "\nTotal Accounts: " + AcList.size();

        result += "\nTotal Bank Amount: " + totalAmount();

        return result;
    }
}

