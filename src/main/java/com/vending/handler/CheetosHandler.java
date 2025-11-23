package com.vending.handler;

import com.vending.model.Snack;
import java.util.Map;

public class CheetosHandler extends AbstractDispenseHandler {
    public CheetosHandler(SnackDispenseHandler next) { super(next); }

    @Override
    protected boolean canHandle(Map<String, Snack> snacks, String requestedName) {
        return "Cheetos".equalsIgnoreCase(requestedName) && snacks.containsKey("Cheetos");
    }

    @Override
    protected boolean process(Snack snack) {
        if (!snack.isAvailable()) { System.out.println("Cheetos is out of stock."); return false; }
        snack.decrement();
        System.out.println("Dispensing Cheetos.");
        return true;
    }
}
