
import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;

class Account {

    int accountNumber;
    String name;
    String accountType;
    double balance;

    Account(int accountNumber, String name,
            String accountType, double balance) {

        this.accountNumber = accountNumber;
        this.name = name;
        this.accountType = accountType;
        this.balance = balance;
    }
}

public class BankManagement {

    static String fileName = "customers.csv";

    // 1. CREATE CSV FILE
    static void createCSV() {

        File file = new File(fileName);

        if (!file.exists()) {

            try (BufferedWriter bw =
                 new BufferedWriter(new FileWriter(fileName))) {

                bw.write("Account_No,Name,Type,Balance");
                bw.newLine();

                bw.write("1001,Ravi,Savings,25000");
                bw.newLine();

                bw.write("1002,Priya,Savings,45000");
                bw.newLine();

                bw.write("1003,Kiran,Current,120000");
                bw.newLine();

                bw.write("1004,Sneha,Savings,18000");

                System.out.println("CSV File Created!");

            } catch (IOException e) {
                System.out.println("File Error!");
            }

        } else {
            System.out.println("CSV File Already Exists!");
        }
    }

    // 2. READ CSV FILE
    static ArrayList<Account> loadAccounts() {

        ArrayList<Account> accounts = new ArrayList<>();

        try (BufferedReader br =
             new BufferedReader(new FileReader(fileName))) {

            br.readLine();

            String line;

            while ((line = br.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split(",");

                int accNo = Integer.parseInt(data[0]);
                String name = data[1];
                String type = data[2];
                double balance = Double.parseDouble(data[3]);

                Account a = new Account(
                    accNo, name, type, balance
                );

                accounts.add(a);
            }

        } catch (IOException e) {
            System.out.println("Error Reading File!");
        }

        return accounts;
    }

    // 3. SAVE DATA INTO CSV FILE
    static void saveAccounts(ArrayList<Account> accounts) {

        try (BufferedWriter bw =
             new BufferedWriter(new FileWriter(fileName))) {

            bw.write("Account_No,Name,Type,Balance");
            bw.newLine();

            for (Account a : accounts) {

                bw.write(a.accountNumber + "," +
                         a.name + "," +
                         a.accountType + "," +
                         a.balance);

                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error Saving File!");
        }
    }

    // 4. CREATE ACCOUNT
    static void createAccount(ArrayList<Account> accounts,
                              Scanner sc) {

        System.out.print("Enter Account Number: ");
        int accNo = Integer.parseInt(sc.nextLine());

        for (Account a : accounts) {

            if (a.accountNumber == accNo) {
                System.out.println("Account Already Exists!");
                return;
            }
        }

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Account Type: ");
        String type = sc.nextLine();

        System.out.print("Enter Balance: ");
        double balance = Double.parseDouble(sc.nextLine());

        Account a = new Account(accNo, name, type, balance);

        accounts.add(a);

        saveAccounts(accounts);

        System.out.println("Account Created Successfully!");
    }

    // 5. DISPLAY ALL ACCOUNTS
    static void displayAccounts(ArrayList<Account> accounts) {

        System.out.println("\n--- ALL BANK ACCOUNTS ---");

        if (accounts.isEmpty()) {
            System.out.println("No Accounts Found!");
            return;
        }

        for (Account a : accounts) {

            System.out.println(
                a.accountNumber + "  " +
                a.name + "  " +
                a.accountType + "  " +
                a.balance
            );
        }
    }

    // 6. SEARCH ACCOUNT
    static void searchAccount(ArrayList<Account> accounts,
                              Scanner sc) {

        System.out.print("Enter Account Number: ");
        int accNo = Integer.parseInt(sc.nextLine());

        boolean found = false;

        for (Account a : accounts) {

            if (a.accountNumber == accNo) {

                System.out.println("Account Found!");
                System.out.println("Name: " + a.name);
                System.out.println("Type: " + a.accountType);
                System.out.println("Balance: " + a.balance);

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Account Not Found!");
        }
    }

    // 7. MODIFY BALANCE
    static void modifyBalance(ArrayList<Account> accounts,
                              Scanner sc) {

        System.out.print("Enter Account Number: ");
        int accNo = Integer.parseInt(sc.nextLine());

        boolean found = false;

        for (Account a : accounts) {

            if (a.accountNumber == accNo) {

                System.out.println("Old Balance: " + a.balance);

                System.out.print("Enter New Balance: ");
                double newBalance =
                    Double.parseDouble(sc.nextLine());

                a.balance = newBalance;

                found = true;
                break;
            }
        }

        if (found) {

            saveAccounts(accounts);
            System.out.println("Balance Modified Successfully!");

        } else {
            System.out.println("Account Not Found!");
        }
    }

    // 8. DELETE ACCOUNT
    static void deleteAccount(ArrayList<Account> accounts,
                              Scanner sc) {

        System.out.print("Enter Account Number: ");
        int accNo = Integer.parseInt(sc.nextLine());

        boolean found = false;

        for (Account a : accounts) {

            if (a.accountNumber == accNo) {

                accounts.remove(a);

                found = true;
                break;
            }
        }

        if (found) {

            saveAccounts(accounts);
            System.out.println("Account Deleted Successfully!");

        } else {
            System.out.println("Account Not Found!");
        }
    }

    // 9. DISPLAY LOW BALANCE ACCOUNTS
    static void displayLowBalance(ArrayList<Account> accounts) {

        boolean found = false;

        System.out.println("\n--- LOW BALANCE ACCOUNTS ---");

        for (Account a : accounts) {

            if (a.balance < 5000) {

                System.out.println(
                    a.accountNumber + "  " +
                    a.name + "  " +
                    a.balance
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No Low Balance Accounts!");
        }
    }

    // 10. APPLY PENALTY
    static void applyPenalty(ArrayList<Account> accounts) {

        boolean found = false;

        for (Account a : accounts) {

            if (a.balance < 5000) {

                double oldBalance = a.balance;

                a.balance = a.balance - 150;

                System.out.println("Account: " + a.accountNumber);
                System.out.println("Old Balance: " + oldBalance);
                System.out.println("Penalty: 150");
                System.out.println("New Balance: " + a.balance);

                found = true;
            }
        }

        if (found) {

            saveAccounts(accounts);

        } else {
            System.out.println("No Accounts Eligible for Penalty!");
        }
    }

    // 11. CALCULATE INTEREST
    static void calculateInterest(ArrayList<Account> accounts) {

        boolean found = false;

        for (Account a : accounts) {

            if (a.accountType.equalsIgnoreCase("Savings")) {

                double oldBalance = a.balance;

                double interest = a.balance * 0.03;

                interest = Math.round(interest * 100.0) / 100.0;

                a.balance = a.balance + interest;

                System.out.println("Account: " + a.accountNumber);
                System.out.println("Old Balance: " + oldBalance);
                System.out.println("Interest: " + interest);
                System.out.println("New Balance: " + a.balance);

                found = true;
            }
        }

        if (found) {

            saveAccounts(accounts);

        } else {
            System.out.println("No Savings Accounts Found!");
        }
    }

    // 12. DISPLAY MENU
    static void displayMenu() {

        System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");

        System.out.println("a. Create Account");
        System.out.println("b. Display All Accounts");
        System.out.println("c. Search Account");
        System.out.println("d. Modify Balance");
        System.out.println("e. Delete Account");
        System.out.println("f. Display Low Balance Accounts");
        System.out.println("g. Apply Penalty");
        System.out.println("h. Calculate Interest");
        System.out.println("i. Exit");

        System.out.print("Enter Your Choice: ");
    }

    // 13. MAIN METHOD
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        createCSV();

        ArrayList<Account> accounts = loadAccounts();

        char choice;

        do {

            displayMenu();

            choice = sc.nextLine().toLowerCase().charAt(0);

            switch (choice) {

                case 'a':
                    createAccount(accounts, sc);
                    break;

                case 'b':
                    displayAccounts(accounts);
                    break;

                case 'c':
                    searchAccount(accounts, sc);
                    break;

                case 'd':
                    modifyBalance(accounts, sc);
                    break;

                case 'e':
                    deleteAccount(accounts, sc);
                    break;

                case 'f':
                    displayLowBalance(accounts);
                    break;

                case 'g':
                    applyPenalty(accounts);
                    break;

                case 'h':
                    calculateInterest(accounts);
                    break;

                case 'i':
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 'i');

        sc.close();
    }
}
