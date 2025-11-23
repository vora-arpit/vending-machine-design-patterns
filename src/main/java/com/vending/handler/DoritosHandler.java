package com.vending.handler;

import com.vending.model.Snack;
import java.util.Map;

public class DoritosHandler extends AbstractDispenseHandler {
    public DoritosHandler(SnackDispenseHandler next) { super(next); }

    @Override
    protected boolean canHandle(Map<String, Snack> snacks, String requestedName) {
        return "Doritos".equalsIgnoreCase(requestedName) && snacks.containsKey("Doritos");
    }

    @Override
    protected boolean process(Snack snack) {
        if (!snack.isAvailable()) { System.out.println("Doritos is out of stock."); return false; }
        snack.decrement();
        System.out.println("Dispensing Doritos.");
        return true;
    }
}
