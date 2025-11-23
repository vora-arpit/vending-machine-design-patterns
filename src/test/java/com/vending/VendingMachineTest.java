package com.vending;

import com.vending.handler.*;
import com.vending.machine.VendingMachine;
import com.vending.model.Snack;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class VendingMachineTest {

    private VendingMachine buildMachine() {
        SnackDispenseHandler chain = new CokeHandler(
                new PepsiHandler(
                        new CheetosHandler(
                                new DoritosHandler(
                                        new KitKatHandler(
                                                new SnickersHandler(null)
                                        )))));
        VendingMachine vm = new VendingMachine(chain);
        vm.addSnack(new Snack("Coke", 1.50, 1));
        vm.addSnack(new Snack("Snickers", 1.75, 1));
        return vm;
    }

    @Test
    void testBuyCoke() {
        VendingMachine vm = buildMachine();
        vm.selectSnack("Coke");
        vm.insertMoney(1.50);
        assertFalse(vm.isSnackAvailable("Coke"));
    }

    @Test
    void testInsufficientMoneyNoDispense() {
        VendingMachine vm = buildMachine();
        vm.selectSnack("Snickers");
        vm.insertMoney(1.00);
        assertTrue(vm.isSnackAvailable("Snickers"));
    }
}
