public class LoanAccount extends Account {
    public LoanAccount(String accountNumber, String ownerName, double balance) {
        super(accountNumber, ownerName, balance);
    }

    @Override
    public void specialAction() {
        setBalance(getBalance() * 1.05);
    }




}
