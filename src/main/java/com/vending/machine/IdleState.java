package com.vending.machine;

import com.vending.model.Snack;

public class IdleState implements State {
    private final VendingMachine machine;

    public IdleState(VendingMachine machine) { this.machine = machine; }

    @Override
    public void selectSnack(String snackName) {
        machine.setSelectedSnack(snackName);
        System.out.println("Selected: " + snackName);
        machine.setState(new WaitingForMoneyState(machine));
    }

    @Override
    public void insertMoney(double amount) {
        System.out.println("No snack selected. Please select a snack first.");
    }

    @Override
    public void dispenseSnack() {
        System.out.println("Nothing to dispense. Select a snack first.");
    }

    @Override
    public String getName() { return "Idle"; }
}
