package ma.ensa.tp;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division par zéro");
        }
        return (double) a / b;
    }

    public double calculateTotal(double price, int quantity) {
        if (price < 0 || quantity <= 0) {
            throw new IllegalArgumentException("Prix ou quantité invalide");
        }
        return price * quantity;
    }

    public double applyDiscount(double amount, double rate) {
        if (amount < 0 || rate < 0 || rate > 100) {
            throw new IllegalArgumentException("Montant ou taux invalide");
        }
        return amount * (1 - rate / 100.0);
    }
}
