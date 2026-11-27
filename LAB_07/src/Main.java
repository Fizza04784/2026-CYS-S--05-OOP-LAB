
public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank("ABC Bank");
        Person p1 = new Person("Ali", "12345", "03001234567");
        Person p2 = new Person("Sara", "67890", "03111234567");
        Client c1 = bank.addClient(p1);
        Client c2 = bank.addClient(p2);
        Account a1 = bank.addAccount("1001", 5000, c1);
        Account a2 = bank.addAccount("1002", 3000, c1);
        Account a3 = bank.addAccount("1003", 7000, c2);
        System.out.println("===== BANK DETAILS =====");
        System.out.println(bank);
        System.out.println("\n===== SEARCH ACCOUNT =====");
        Account result = bank.searchAccount("1001");
        if (result != null) {
            System.out.println(result);
        } else {
            System.out.println("Account Not Found");
        }
   System.out.println("\n===== REMOVE CLIENT =====");
        System.out.println("Client Removed: " + bank.removeClient("2"));
        System.out.println("\n===== TOTAL AMOUNT =====");
        System.out.println("Total Amount: " + bank.totalAmount());
        System.out.println("\n===== SEARCH CUSTOMER =====");
        Client customer = bank.searchCustomerDetail("12345");
        if (customer != null) {
            System.out.println(customer);
        } else {
            System.out.println("Customer Not Found");
        }
        System.out.println("\n===== DEPOSIT AND WITHDRAW =====");
        System.out.println("After Deposit: " + a1.deposit(1000));
        System.out.println("After Withdraw: " + a1.withdraw(500));
        System.out.println("\n===== FINAL BANK DETAILS =====");
        System.out.println(bank);
    }
}




