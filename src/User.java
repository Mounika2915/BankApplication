import java.util.ArrayList;

public class User implements Iuser{
    private final ArrayList<BaseAccounts> accounts ;
    User(){
        accounts = new ArrayList<>();
    }
    @Override
    public void createAccount(String accountType) {
        if(accountType.equals("SAVINGS")){
            accounts.add(new SavingsAccount(0));
        }else{
            accounts.add(new CurrentAccount(0));
        }
    }

    @Override
    public void deleteAccount(int accountNumber) {
        for(BaseAccounts account : accounts){
            if(account.getAccountNumber() == accountNumber){
                accounts.remove(account);
                return;
            }
        }
        System.out.println("No such account found");
    }

    @Override
    public void printAllBalance() {
        for(BaseAccounts account : accounts){
            System.out.println(account.getAccountNumber() + ":" + account.checkBalance());
        }
    }

    @Override
    public BaseAccounts getAccount(int accountNumber) {
        for(BaseAccounts account : accounts){
            if(account.getAccountNumber() == accountNumber){
                return account;
            }
        }
        System.out.println("No such account Found!");
        return null;
    }
}
