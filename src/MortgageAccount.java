public class MortgageAccount extends Account {
    public MortgageAccount(String accountNumber, String ownerName, double balance) {
        super(accountNumber, ownerName, balance);
    }

    @Override
    public void specialAction() {
        var newBalance = getBalance()-10;
        if(newBalance < 0){
            System.out.println("Your balance is negative!");
        }
        setBalance(getBalance() -10);
    }


}
