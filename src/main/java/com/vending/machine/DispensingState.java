package com.vending.machine;

public class DispensingState implements State {
    private final VendingMachine machine;

    public DispensingState(VendingMachine machine) { this.machine = machine; }

    @Override
    public void selectSnack(String snackName) {
        System.out.println("Currently dispensing. Please wait.");
    }

    @Override
    public void insertMoney(double amount) {
        System.out.println("Currently dispensing. Cannot accept money now.");
    }

    @Override
    public void dispenseSnack() {
        machine.performDispense();
        machine.resetForNextCustomer();
        machine.setState(new IdleState(machine));
    }

    @Override
    public String getName() { return "Dispensing"; }
}
