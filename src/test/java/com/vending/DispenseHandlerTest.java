package com.vending;

import com.vending.handler.*;
import com.vending.model.Snack;
import org.junit.jupiter.api.Test;

import java.util.LinkedHashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class DispenseHandlerTest {

    @Test
    void testChainFindsAndDispenses() {
        SnackDispenseHandler chain = new CokeHandler(new PepsiHandler(null));
        Map<String, Snack> snacks = new LinkedHashMap<>();
        snacks.put("Coke", new Snack("Coke", 1.5, 1));
        boolean result = chain.handle(snacks, "Coke");
        assertTrue(result);
        assertEquals(0, snacks.get("Coke").getQuantity());
    }

    @Test
    void testChainSkipsUnknown() {
        SnackDispenseHandler chain = new CokeHandler(new PepsiHandler(null));
        Map<String, Snack> snacks = new LinkedHashMap<>();
        snacks.put("Doritos", new Snack("Doritos", 2.0, 1));
        boolean result = chain.handle(snacks, "Doritos");
        assertFalse(result);
    }
}
