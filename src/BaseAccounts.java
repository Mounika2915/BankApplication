public class BaseAccounts implements Accounts {
    protected int balance ;
    protected int accountNumber;
    protected static int accountCount = 0;
    static int getAccountCount(){
        return accountCount;
    }
    public int getAccountNumber(){
        return accountNumber ;
    }
    BaseAccounts(){
        accountCount++;
        this.accountNumber = accountCount;
    }
    @Override
    public void depositMoney(int amount) {
        balance = balance + amount;
        System.out.println("Money deposited successfully");
    }

    @Override
    public void withdrawMoney(int amount) {

        if(amount > balance){
            System.out.println("Insuffiecient balance");
            return;
        }
        balance = balance - amount;
        System.out.println("Money withdrawn successfully");
    }

    @Override
    public int checkBalance() {
        return balance;
    }
}
