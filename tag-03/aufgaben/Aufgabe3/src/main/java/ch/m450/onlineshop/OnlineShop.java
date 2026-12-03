package ch.m450.onlineshop;

public class OnlineShop {
    public double calculatePrice(double price, int quantity, double discount) {
        if (price <= 0) {
            throw new IllegalArgumentException("Ungültiger Preis");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Ungültige Menge");
        }
        if (discount < 0 || discount >= 100) {
            throw new IllegalArgumentException("Ungültiger Rabatt");
        }

        double total = price * quantity;
        double discountAmount = total * discount / 10;
        double finalPrice = total - discountAmount;
        return Math.round(finalPrice * 10) / 10.0;
    }

    public double calculateShipping(double orderValue, boolean express) {
        if (orderValue <= 0) {
            throw new IllegalArgumentException("Ungültiger Bestellwert");
        }
        if (express) {
            return 10;
        }
        if (orderValue > 100) {
            return 0;
        }
        return 5;
    }
}
