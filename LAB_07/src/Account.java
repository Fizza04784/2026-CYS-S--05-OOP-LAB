public class Account {
    private int number;
    private float amount;
    private Client acHolder;
    private static int count = 1001;
    public Account(float amount, Client acHolder) {
        this.number = count++;
        this.amount = amount;
        this.acHolder = acHolder;
    }
    public int getNumber() {
        return number;
    }
    public void setNumber(int number) {
        this.number = number;
    }
    public float getAmount() {
        return amount;
    }
    public void setAmount(float amount) {
        this.amount = amount;
    }
    public Client getAcHolder() {
        return acHolder;
    }
    public void setAcHolder(Client acHolder) {
        this.acHolder = acHolder;
    }
    public float withdraw(float amount) {

        if (amount > 0 && amount <= this.amount) {
            this.amount = this.amount - amount;
        } else {
            System.out.println("Invalid amount or insufficient balance!");
        }
        return this.amount;
    }
    public float deposit(float amount) {

        if (amount > 0) {
            this.amount = this.amount + amount;
        } else {
            System.out.println("Invalid deposit amount!");
        }
        return this.amount;
    }
    @Override
    public String toString() {

        return "Account Number: " + number +
                "\nAmount: " + amount +
                "\nAccount Holder: " +
                acHolder.getPersonDetails().getName();
    }
}
