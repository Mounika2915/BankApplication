class SavingsAccount extends  BaseAccounts{

    SavingsAccount(int startingBalance){
        this.balance = startingBalance;
    }
    public void withdrawMoney(int amount) {
        if(amount > 20000){
            System.out.println("Money is less than 20000");
            return;
        }
        if(amount > balance){
            System.out.println("Insuffiecient balance");
            return;
        }
        balance = balance - amount;
        System.out.println("Money withdrawn successfully");
    }

}
