import java.util.*;

public class CurrencyConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Double> rates = new HashMap<>();
        rates.put("USD", 1.0);
        rates.put("INR", 83.2);
        rates.put("EUR", 0.94);
        rates.put("GBP", 0.79);
        rates.put("JPY", 149.5);

        System.out.println("Available currencies: " + rates.keySet());
        System.out.print("Enter base currency: ");
        String base = sc.next().toUpperCase();
        System.out.print("Enter target currency: ");
        String target = sc.next().toUpperCase();

        if (!rates.containsKey(base) || !rates.containsKey(target)) {
            System.out.println("Invalid currency selection.");
            return;
        }

        System.out.print("Enter amount in " + base + ": ");
        double amount = sc.nextDouble();

        double baseToUSD = amount / rates.get(base);
        double converted = baseToUSD * rates.get(target);

        System.out.printf("Converted Amount: %.2f %s%n", converted, target);
        sc.close();
    }
}
