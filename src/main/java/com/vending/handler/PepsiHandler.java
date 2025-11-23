package com.vending.handler;

import com.vending.model.Snack;

import java.util.Map;

public class PepsiHandler extends AbstractDispenseHandler {
    public PepsiHandler(SnackDispenseHandler next) { super(next); }

    @Override
    protected boolean canHandle(Map<String, Snack> snacks, String requestedName) {
        return "Pepsi".equalsIgnoreCase(requestedName) && snacks.containsKey("Pepsi");
    }

    @Override
    protected boolean process(Snack snack) {
        if (!snack.isAvailable()) { System.out.println("Pepsi is out of stock."); return false; }
        snack.decrement();
        System.out.println("Dispensing Pepsi.");
        return true;
    }
}
