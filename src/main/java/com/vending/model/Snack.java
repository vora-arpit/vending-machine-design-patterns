package com.vending.model;

public class Snack {
    private final String name;
    private final double price;
    private int quantity;

    public Snack(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = Math.max(0, quantity);
    }

    public String getName() { return name; }
    public double getPrice() { return price; }

    public int getQuantity() { return quantity; }

    public boolean isAvailable() { return quantity > 0; }

    public void decrement() {
        if (quantity > 0) quantity--;
    }

    @Override
    public String toString() {
        return String.format("%s ($%.2f) x%d", name, price, quantity);
    }
}
