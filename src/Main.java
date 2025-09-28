 public class Main {
     public static void main(String[] args) {
         BaseAccounts account = new BaseAccounts();
         account.depositMoney(50000);
         account.withdrawMoney(30000);
         System.out.println(account.checkBalance());
         BaseAccounts savingsAccount = new SavingsAccount(0);
         savingsAccount.withdrawMoney(30000);
         System.out.println(BaseAccounts.getAccountCount());
     }
 }