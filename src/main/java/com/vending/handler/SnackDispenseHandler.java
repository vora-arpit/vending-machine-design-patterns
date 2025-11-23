package com.vending.handler;

import com.vending.model.Snack;

import java.util.Map;

public interface SnackDispenseHandler {
    boolean handle(Map<String, Snack> snacks, String requestedName);
}
