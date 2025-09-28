public interface Iuser {
    void createAccount(String accountType);
    void deleteAccount(int accountNumber);
    void printAllBalance();
    BaseAccounts getAccount(int accountNumber);
}
