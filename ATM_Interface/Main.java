public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(1000, 1234); // PIN = 1234
        ATM atm = new ATM(account);

        atm.start();
    }
}
