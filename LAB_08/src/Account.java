
public class Account {

    // Attributes
    private String number;
    private float amount;
    private Client ACholder;

    // Static counter
    private static int count = 0;

    // Constructor
    public Account(float amount, Client ACholder) {
        count++;
        this.number = "AC" + count;
        this.amount = amount;
        this.ACholder = ACholder;
    }

    // Getters and Setters
    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public float getAmount() {
        return amount;
    }

    public void setAmount(float amount) {
        this.amount = amount;
    }

    public Client getACholder() {
        return ACholder;
    }

    public void setACholder(Client ACholder) {
        this.ACholder = ACholder;
    }

    public static int getCount() {
        return count;
    }

    // Withdraw function
    public float withdraw(float amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount!");
        }
        else if (amount > this.amount) {
            System.out.println("Insufficient balance!");
        }
        else {
            this.amount -= amount;
        }

        return this.amount;
    }

    // Deposit function
    public float deposit(float amount) {

        if (amount > 0) {
            this.amount += amount;
        }
        else {
            System.out.println("Invalid amount!");
        }

        return this.amount;
    }

    // toString method
    @Override
    public String toString() {
        return "Account Number: " + number +
                "\nAccount Balance: " + amount +
                "\nAccount Holder: " + ACholder.getPersonDetails().getName();
    }
}

