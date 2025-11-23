package com.vending.machine;

import com.vending.model.Snack;

public interface State {
    void selectSnack(String snackName);
    void insertMoney(double amount);
    void dispenseSnack();
    String getName();
}
