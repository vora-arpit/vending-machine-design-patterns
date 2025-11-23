package com.vending.handler;

import com.vending.model.Snack;
import java.util.Map;

public class SnickersHandler extends AbstractDispenseHandler {
    public SnickersHandler(SnackDispenseHandler next) { super(next); }

    @Override
    protected boolean canHandle(Map<String, Snack> snacks, String requestedName) {
        return "Snickers".equalsIgnoreCase(requestedName) && snacks.containsKey("Snickers");
    }

    @Override
    protected boolean process(Snack snack) {
        if (!snack.isAvailable()) { System.out.println("Snickers is out of stock."); return false; }
        snack.decrement();
        System.out.println("Dispensing Snickers.");
        return true;
    }
}
