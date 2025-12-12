public class DepositAccount extends Account {
    public DepositAccount(String accountNumber, String ownerName, double balance) {
        super(accountNumber, ownerName, balance);
    }

    @Override
    public void specialAction() {
        setBalance(getBalance() * 1.01);
    }



}
