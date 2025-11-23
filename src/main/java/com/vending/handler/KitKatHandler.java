package com.vending.handler;

import com.vending.model.Snack;
import java.util.Map;

public class KitKatHandler extends AbstractDispenseHandler {
    public KitKatHandler(SnackDispenseHandler next) { super(next); }

    @Override
    protected boolean canHandle(Map<String, Snack> snacks, String requestedName) {
        return "KitKat".equalsIgnoreCase(requestedName) && snacks.containsKey("KitKat");
    }

    @Override
    protected boolean process(Snack snack) {
        if (!snack.isAvailable()) { System.out.println("KitKat is out of stock."); return false; }
        snack.decrement();
        System.out.println("Dispensing KitKat.");
        return true;
    }
}
