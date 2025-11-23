package com.vending.machine;

public class OutOfStockState implements State {
    private final VendingMachine machine;

    public OutOfStockState(VendingMachine machine) { this.machine = machine; }

    @Override
    public void selectSnack(String snackName) {
        System.out.println("This snack is out of stock. Choose another snack.");
        machine.setState(new IdleState(machine));
    }

    @Override
    public void insertMoney(double amount) {
        System.out.println("Cannot accept money. Selected snack is out of stock.");
    }

    @Override
    public void dispenseSnack() {
        System.out.println("Cannot dispense. Out of stock.");
    }

    @Override
    public String getName() { return "OutOfStock"; }
}
