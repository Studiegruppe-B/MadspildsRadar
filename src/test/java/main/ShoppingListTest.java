package main;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShoppingListTest {

    @BeforeEach
    void beforeEach() {
        WasteRadar wasteRadar = new WasteRadar();
        wasteRadar.load();
    }

    @Test
    void getEntries() {
    }
}