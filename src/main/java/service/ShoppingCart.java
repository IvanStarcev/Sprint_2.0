package service;

import model.Food;

public class ShoppingCart {

    private Food[] products;

    public ShoppingCart(Food[] products) {
        this.products = products;
    }

    // Сумма
    public double getTotalPriceWithoutDiscount() {
        double total = 0;

        for (Food product : products) {
            total += product.getAmount() * product.getPrice();
        }

        return total;
    }

    // Со скидкой
    public double getTotalPriceWithDiscount() {
        double total = 0;

        for (Food product : products) {
            double price = product.getAmount() * product.getPrice();

            double discount = product.getDiscount();

            total += price * (1 - discount / 100);
        }

        return total;
    }

    // Сумма вегетарианских продуктов
    public double getVegetarianTotalWithoutDiscount() {
        double total = 0;

        for (Food product : products) {
            if (product.isVegetarian()) {
                total += product.getAmount() * product.getPrice();
            }
        }

        return total;
    }
}