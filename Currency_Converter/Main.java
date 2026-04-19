import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== LIVE CURRENCY CONVERTER =====");

        System.out.print("Enter FROM currency (e.g. USD): ");
        String from = sc.nextLine().toUpperCase();

        System.out.print("Enter TO currency (e.g. INR): ");
        String to = sc.nextLine().toUpperCase();

        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();

        double rate = CurrencyAPI.getRate(from, to);

        if (rate == -1) {
            System.out.println("Invalid currency or API error!");
        } else {
            double result = amount * rate;
            System.out.println("Converted Amount: " + result + " " + to);
        }

        sc.close();
    }
}
