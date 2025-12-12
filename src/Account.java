import java.util.Objects;

public abstract class Account {
    private  String accountNumber;
    private String ownerName;
    private double balance;
    public Account(String accountNumber, String ownerName, double balance) {
        setAccountNumber(accountNumber);
        setOwnerName(ownerName);
        setBalance(balance);
    }
    public abstract void specialAction();

    public Account() {
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance < 0 ) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }
        this.balance = balance;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        if (ownerName == null || ownerName.trim().length()<3){
            throw new IllegalArgumentException("Invalid Owner Name");
        }
        this.ownerName = ownerName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.trim().length()<4){
            throw new IllegalArgumentException("Invalid Account Number");
        }
        this.accountNumber = accountNumber;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Account account = (Account) o;
        return Objects.equals(accountNumber, account.accountNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(accountNumber);
    }

    @Override
    public String toString() {
        return "Account{" +
                "accountNumber='" + accountNumber + '\'' +
                ", ownerName='" + ownerName + '\'' +
                ", balance=" + balance +
                '}';
    }
    public void deposit(double depositAmount) {
        if (depositAmount < 0 ) {
            throw new IllegalArgumentException("Invalid deposit amount");
        }
        balance += depositAmount;
    }
    public void withdraw(double withdrawAmount) {
        if (withdrawAmount < 0 || withdrawAmount > balance) {
            throw new IllegalArgumentException("Invalid withdraw amount");
        }
        balance -= withdrawAmount;
    }
}

