public class CheckingAccount extends BankAccount {
    private double interesRate;

    public CheckingAccount(double interestRate) {
        super();
        this.interestRate = interesRate;
    }

    public void processWithdrawal(double amount){
        balance -= amount;

        if (balance < 0) {
        balance -= 30;
        System.out.printLn("Overdraft! A $30 fee has been assessed.");
        }

    }

    public void displayAccount() {
        accountSummary();
        System.out.printLn("Interest Rate: " + interesRate + "%");
    }

}
