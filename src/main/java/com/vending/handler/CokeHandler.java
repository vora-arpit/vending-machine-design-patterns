package com.vending.handler;

import com.vending.model.Snack;

import java.util.Map;

public class CokeHandler extends AbstractDispenseHandler {
    public CokeHandler(SnackDispenseHandler next) { super(next); }

    @Override
    protected boolean canHandle(Map<String, Snack> snacks, String requestedName) {
        return "Coke".equalsIgnoreCase(requestedName) && snacks.containsKey("Coke");
    }

    @Override
    protected boolean process(Snack snack) {
        if (!snack.isAvailable()) {
            System.out.println("Coke is out of stock.");
            return false;
        }
        snack.decrement();
        System.out.println("Dispensing Coke.");
        return true;
    }
}
