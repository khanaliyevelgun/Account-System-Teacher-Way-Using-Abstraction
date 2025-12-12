import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account[] accounts = new Account[10];
        while(true){
            printMenu();
            System.out.print("Please enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice){
                case 0 -> {
                    System.out.println("Goodbye");
                    return;
                }
                case 1 -> addAccount(accounts,sc);
                case 2 -> deposit(accounts,sc);
                case 3 -> withdraw(accounts,sc);
                case 4 -> specialAction(sc,accounts);
                case 5 -> System.out.println(Arrays.toString(accounts));
            }

        }
    }
    public static void addAccount(Account[] accounts,Scanner sc){
        System.out.print("Enter account number:");
        String accountNumber = sc.nextLine();
        System.out.print("Enter Owner Name:");
        String ownerName = sc.nextLine();
        System.out.print("Enter account balance:");
        double balance = sc.nextDouble();
        System.out.print("Enter Account Type: 1(Loan) / 2(Deposit) / 3(Mortgage): ");
        int accountType = sc.nextInt();
        Account acc=null;
        if (accountType == 1) {
            acc=new LoanAccount(accountNumber,ownerName,balance);
        } else if (accountType == 2) {
            acc=new DepositAccount(accountNumber,ownerName,balance);
        }
        else if (accountType == 3) {
            acc=new MortgageAccount(accountNumber,ownerName,balance);
        } else System.out.println("Wrong account type!");

        if (acc!=null) {
            for (int i = 0; i < accounts.length; i++) {
                if (accounts[i]==null){
                    accounts[i]=acc;
                    break;
                }
            }
        }
    }
    public static void deposit(Account[] accounts,Scanner sc){
        System.out.print("Enter account number:");
        String accountNumber = sc.nextLine();
        System.out.print("Enter Amount:");
        double amount = sc.nextDouble();
        for (int i = 0; i < accounts.length; i++) {
            if (accounts[i]!=null &&  accounts[i].getAccountNumber().equals(accountNumber)){
                accounts[i].deposit(amount);
                break;
            }
        }
    }
    public static void withdraw(Account[] accounts,Scanner sc){

        System.out.print("Enter account number:");
        String accountNumber = sc.nextLine();
        System.out.print("Enter Amount:");
        double amount = sc.nextDouble();
        for (int i = 0; i < accounts.length; i++) {
            if (accounts[i]!=null &&  accounts[i].getAccountNumber().equals(accountNumber)){
                accounts[i].withdraw(amount);
                break;
            }
        }
    }
    public static void printMenu(){
        System.out.println("1. Create account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Run special action");
        System.out.println("5. Show account information");
        System.out.println("0. Exit program");
    }
    public static void specialAction(Scanner sc,Account[] accounts){
        System.out.print("Enter account number:");
        String accountNumber = sc.nextLine();
        for (int i = 0; i < accounts.length; i++) {
            if (accounts[i]!=null &&   accounts[i].getAccountNumber().equals(accountNumber)){
               accounts[i].specialAction();
                    break;

                }
            }
        }
    }

