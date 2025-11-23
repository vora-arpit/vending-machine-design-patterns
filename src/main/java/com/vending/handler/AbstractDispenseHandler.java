package com.vending.handler;

import com.vending.model.Snack;

import java.util.Map;

public abstract class AbstractDispenseHandler implements SnackDispenseHandler {
    protected SnackDispenseHandler next;

    public AbstractDispenseHandler(SnackDispenseHandler next) {
        this.next = next;
    }

    @Override
    public boolean handle(Map<String, Snack> snacks, String requestedName) {
        if (canHandle(snacks, requestedName)) {
            return process(snacks.get(requestedName));
        } else if (next != null) {
            return next.handle(snacks, requestedName);
        }
        return false;
    }

    protected abstract boolean canHandle(Map<String, Snack> snacks, String requestedName);
    protected abstract boolean process(Snack snack);
}
