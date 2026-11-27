
import java.util.ArrayList;
public class Client {
    private int id;
    private Person personDetails;
    private ArrayList<Account> acList;
    private static int count = 1;
    public Client(Person personDetails) {
        this.id = count++;
        this.personDetails = personDetails;
        this.acList = new ArrayList<>();
    }
    public int getId() {
        return id;
    }
    public Person getPersonDetails() {
        return personDetails;
    }
    public void setPersonDetails(Person personDetails) {
        this.personDetails = personDetails;
    }
    public ArrayList<Account> getAcList() {
        return acList;
    }
    public float totalAmount() {
        float total = 0;
        for (Account a : acList) {
            total += a.getAmount();
        }
        return total;
    }
    public void addAccount(Account a) {
        acList.add(a);
    }
    public void withdraw(float amount, String accNo) {
        for (Account a : acList) {
            if (String.valueOf(a.getNumber()).equals(accNo)) {
                if (amount <= a.getAmount()) {
                    a.setAmount(a.getAmount() - amount);
                    System.out.println("Remaining Balance: " + a.getAmount());
                } else {
                    System.out.println("Insufficient Balance!");
                }
                return;
            }
        }
        System.out.println("Account Not Found!");
    }
    public void deposit(float amount, String accNo) {
        for (Account a : acList) {
            if (String.valueOf(a.getNumber()).equals(accNo)) {
                a.setAmount(a.getAmount() + amount);
                System.out.println("Current Balance: " + a.getAmount());
                return;
            }
        }
        System.out.println("Account Not Found!");
    }
    @Override
    public String toString() {
        String result = "Client ID: " + id +
                "\nPersonal Details: " + personDetails;
        for (Account a : acList) {
            result += "\n" + a;
        }
        result += "\nTotal Amount: " + totalAmount();
        return result;
    }
}
