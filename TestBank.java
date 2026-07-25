 public class TestBank {
    public static void main(String[] args) {

CheckingAccount myAccount = new CheckingAccount(1.5);

myAccount.setFirstName("Ariel");
myAccount.setLastName("Jones");
myAccount.setAccountID(1234);

myAccount.deposit(100);

myAccount.displayAccount();

System.out.printLn("/nWithdrawing $120...");
myAccount.processWithdrawal(120);

myAccount.displayAccount();
    }
 }