package com.vending.machine;

public class WaitingForMoneyState implements State {
    private final VendingMachine machine;

    public WaitingForMoneyState(VendingMachine machine) { this.machine = machine; }

    @Override
    public void selectSnack(String snackName) {
        System.out.println("Snack already selected. To change selection, cancel first.");
    }

    @Override
    public void insertMoney(double amount) {
        machine.addInsertedMoney(amount);
        System.out.printf("Inserted $%.2f (total: $%.2f)%n", amount, machine.getInsertedMoney());

        if (machine.getSelectedSnack() == null) {
            System.out.println("No snack selected.");
            return;
        }

        if (!machine.isSnackAvailable(machine.getSelectedSnack())) {
            System.out.println("Selected snack is out of stock.");
            machine.setState(new OutOfStockState(machine));
            return;
        }

        double price = machine.getSnackPrice(machine.getSelectedSnack());
        if (machine.getInsertedMoney() >= price) {
            machine.setState(new DispensingState(machine));
            machine.dispenseSnack(); // trigger dispensing immediately
        } else {
            System.out.printf("Need $%.2f more to buy %s%n", price - machine.getInsertedMoney(), machine.getSelectedSnack());
        }
    }

    @Override
    public void dispenseSnack() {
        System.out.println("Insert money first.");
    }

    @Override
    public String getName() { return "WaitingForMoney"; }
}
