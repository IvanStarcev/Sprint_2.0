package model;

public class Apple extends Food {
    private String colour;

    public Apple(int amount, double price, String colour) {
        super(amount, price, true);
        this.colour = colour;
    }

    public double getDiscount() {
        return "red".equals(this.colour) ? (double)60.0F : (double)0.0F;
    }
}