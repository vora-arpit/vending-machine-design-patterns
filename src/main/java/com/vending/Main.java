package com.vending;

import com.vending.handler.*;
import com.vending.machine.VendingMachine;
import com.vending.model.Snack;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");

//        for (int i = 1; i <= 5; i++) {
//            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
//            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
//            System.out.println("i = " + i);
//        }

        SnackDispenseHandler chain = new CokeHandler(
                new PepsiHandler(
                        new CheetosHandler(
                                new DoritosHandler(
                                        new KitKatHandler(
                                                new SnickersHandler(null)
                                        )))));

        VendingMachine vm = new VendingMachine(chain);

        // add 6 snacks; ensure Snickers will hit 0 in the demo
        vm.addSnack(new Snack("Coke", 1.50, 5));
        vm.addSnack(new Snack("Pepsi", 1.45, 3));
        vm.addSnack(new Snack("Cheetos", 2.00, 4));
        vm.addSnack(new Snack("Doritos", 2.00, 2));
        vm.addSnack(new Snack("KitKat", 1.25, 6));
        vm.addSnack(new Snack("Snickers", 1.75, 2));

        vm.printInventory();

        System.out.println("\n-- Demo 1: buy Coke (exact money) --");
        vm.selectSnack("Coke");
        vm.insertMoney(1.50);

        System.out.println("\n-- Demo 2: buy Pepsi (insufficient then add) --");
        vm.selectSnack("Pepsi");
        vm.insertMoney(1.00);
        vm.insertMoney(0.50);

        System.out.println("\n-- Demo 3: buy Snickers twice (exhaust) --");
        vm.selectSnack("Snickers");
        vm.insertMoney(2.00);
        vm.selectSnack("Snickers");
        vm.insertMoney(2.00);
        System.out.println("\n-- Demo 4: attempt buy Snickers when out --");
        vm.selectSnack("Snickers");
        vm.insertMoney(2.00);

        System.out.println("\n-- Final Inventory --");
        vm.printInventory();
    }
}