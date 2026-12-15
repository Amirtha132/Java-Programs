import java.util.Arrays;

public class PriceAdjustment {

    public static double[] computeDailyBalances(double initialCapital, double[] factors) {

        
        double[] balances = Arrays.copyOf(factors, factors.length);

        
        Arrays.parallelPrefix(balances, (a, b) -> a * b);

        
        Arrays.setAll(balances, i -> balances[i] * initialCapital);

        
        boolean valid = Arrays.stream(balances)
                              .allMatch(Double::isFinite);

        if (!valid) {
            throw new ArithmeticException("Invalid balance detected");
        }

        return balances;
    }

    public static void main(String[] args) {

        double initialCapital = 10000.0;

        double[] factors = {1.01, 0.99, 1.02};

        double[] balances = computeDailyBalances(initialCapital, factors);

        System.out.println("Daily Balances:");

        Arrays.stream(balances)
              .forEach(balance ->
                  System.out.printf("%.2f%n", balance));
    }
}