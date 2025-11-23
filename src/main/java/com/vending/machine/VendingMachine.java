package com.vending.machine;

import com.vending.handler.SnackDispenseHandler;
import com.vending.model.Snack;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * VendingMachine central class — holds snacks, current state, selected snack and money.
 */
public class VendingMachine {
    private final Map<String, Snack> snacks = new LinkedHashMap<>();
    private State state;
    private String selectedSnack;
    private double insertedMoney;
    private final SnackDispenseHandler handlerChain;

    public VendingMachine(SnackDispenseHandler handlerChain) {
        this.handlerChain = handlerChain;
        this.state = new IdleState(this);
    }

    public void addSnack(Snack snack) {
        snacks.put(snack.getName(), snack);
    }

    public boolean isSnackAvailable(String name) {
        Snack s = snacks.get(name);
        return s != null && s.isAvailable();
    }

    public double getSnackPrice(String name) {
        Snack s = snacks.get(name);
        return s == null ? Double.MAX_VALUE : s.getPrice();
    }

    public Snack getSnack(String name) {
        return snacks.get(name);
    }

    public void setState(State state) { this.state = state; }

    public String getSelectedSnack() { return selectedSnack; }

    public void setSelectedSnack(String selectedSnack) { this.selectedSnack = selectedSnack; }

    public double getInsertedMoney() { return insertedMoney; }

    public void addInsertedMoney(double amount) { this.insertedMoney += amount; }

    public void resetForNextCustomer() {
        double price = getSnackPrice(selectedSnack);
        double change = insertedMoney - price;
        if (change > 0) {
            System.out.printf("Returning change: $%.2f%n", change);
        }
        insertedMoney = 0.0;
        selectedSnack = null;
    }

    public void performDispense() {
        boolean dispensed = handlerChain.handle(snacks, selectedSnack);
        if (!dispensed) {
            System.out.println("Unable to dispense item.");
        }
    }

    public void selectSnack(String name) { state.selectSnack(name); }
    public void insertMoney(double amount) { state.insertMoney(amount); }
    public void dispenseSnack() { state.dispenseSnack(); }

    public void printInventory() {
        System.out.println("Inventory:");
        snacks.values().forEach(s -> System.out.println(" - " + s));
    }
}
