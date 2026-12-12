
import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Bank bank = new Bank("National Bank");

        HashMap<String, Person> people = new HashMap<>();
        HashMap<String, Client> clients = new HashMap<>();

        try {

            // STEP 1: Read people.txt
            Scanner sc = new Scanner(new File("data/people.txt"));

            while (sc.hasNextLine()) {

                String line = sc.nextLine();
                String[] data = line.split("\\|");

                String name = data[0];
                String CNIC = data[1];
                String phone = data[2];

                Person p = new Person(name, CNIC, phone);

                people.put(CNIC, p);
            }

            sc.close();

            // STEP 2: Read clients.txt
            sc = new Scanner(new File("data/clients.txt"));

            while (sc.hasNextLine()) {

                String line = sc.nextLine();
                String[] data = line.split("\\|");

                String clientID = data[0];
                String CNIC = data[1];

                Person p = people.get(CNIC);

                if (p != null) {

                    Client c = bank.addClient(p);

                    c.setId(clientID);

                    clients.put(clientID, c);
                }
            }

            sc.close();

            // STEP 3: Read accounts.txt
            sc = new Scanner(new File("data/accounts.txt"));

            while (sc.hasNextLine()) {

                String line = sc.nextLine();
                String[] data = line.split("\\|");

                String accountNo = data[0];
                float amount = Float.parseFloat(data[1]);
                String clientID = data[2];

                Client c = clients.get(clientID);

                if (c != null) {

                    bank.addAccount(accountNo, amount, c);
                }
            }

            sc.close();

            // STEP 4: Display information
            System.out.println("===== BANK DETAILS =====");
            System.out.println(bank);

            System.out.println("\n===== ALL CLIENTS =====");

            for (Client c : bank.getClList()) {
                System.out.println(c);
                System.out.println("------------------");
            }

            System.out.println("\n===== ALL ACCOUNTS =====");

            for (Account a : bank.getAcList()) {
                System.out.println(a);
                System.out.println("------------------");
            }

        } catch (FileNotFoundException e) {

            System.out.println("File not found!");
            e.printStackTrace();
        }
    }
}


