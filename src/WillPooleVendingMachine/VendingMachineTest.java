package WillPooleVendingMachine;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;

import static org.junit.jupiter.api.Assertions.*;

class VendingMachineTest {
    private VendingMachine machine;

    @BeforeEach
    void setUp() throws FileNotFoundException {
        machine = new VendingMachine();

        // Reset machine state with controlled inventory
        machine.showItems();
        machine.showCoins();
    }

    @Test
    void testInsertCoinUpdatesBalance() {
        machine.insertCoin(Coin.QUARTER);
        machine.insertCoin(Coin.DIME);

        // Should equal 35 cents
        assertEquals(35, machine.getCurrentBalance());
    }

    @Test
    void testSelectItemInsufficientFunds() {
        machine.insertCoin(Coin.NICKEL);
        // Price: 1.25
        machine.selectItem("Coca Cola");

        // Balance remains unchanged
        assertEquals(5, machine.getCurrentBalance());
    }

    @Test
    void testSelectItemOutOfStock() throws FileNotFoundException {
        Item item = machine.getInventory().getItem("Coca Cola");
        // Manually set to 0 stock
        while (item.getQuantity() > 0) {
            item.reduceQuantity();
        }

        machine.insertCoin(Coin.QUARTER);
        machine.insertCoin(Coin.QUARTER);
        machine.insertCoin(Coin.QUARTER);
        machine.insertCoin(Coin.QUARTER);
        machine.selectItem("Coca Cola");

        // Should not dispense
        assertEquals(100, machine.getCurrentBalance());
    }

    @Test
    void testSuccessfulPurchaseWithExactFunds() {
        machine.insertCoin(Coin.QUARTER);
        machine.insertCoin(Coin.QUARTER);
        machine.insertCoin(Coin.QUARTER);
        machine.insertCoin(Coin.QUARTER);
        machine.insertCoin(Coin.QUARTER);

        machine.selectItem("Coca Cola");

        // Balance should reset after purchase
        assertEquals(0, machine.getCurrentBalance());

        // Inventory should decrease
        Item item = machine.getInventory().getItem("Coca Cola");
        assertNotNull(item);
        assertTrue(item.getQuantity() < 4);
    }

    @Test
    void testPurchaseWithChange() {
        machine.insertCoin(Coin.QUARTER);
        machine.insertCoin(Coin.QUARTER);
        machine.insertCoin(Coin.QUARTER);
        machine.insertCoin(Coin.QUARTER);
        machine.insertCoin(Coin.DIME);
        machine.insertCoin(Coin.DIME);
        machine.insertCoin(Coin.DIME);

        //Total should be $1.30

        //Price is $1.25
        machine.selectItem("Coca Cola");

        // Balance should reset
        assertEquals(0, machine.getCurrentBalance());

        // Check if change is possible (5 cents)
        assertTrue(machine.getCoinInventory().hasChangeForAmount(5));
    }

    @Test
    void testCancelTransactionReturnsCoins() {
        machine.insertCoin(Coin.QUARTER);
        machine.insertCoin(Coin.DIME);

        machine.cancelTransaction();

        // Balance reset
        assertEquals(0, machine.getCurrentBalance());

        // Inserted coins list should be empty
        assertTrue(machine.getInsertedCoins().isEmpty());
    }

    @Test
    void testMachineCannotMakeChange() {
        // Clear coin inventory so machine can't give change
        machine.coinInventory = new CoinInventory() {
            {
                for (Coin c : Coin.values()) {
                    getCoins().put(c, 0);
                }
            }
        };

        machine.insertCoin(Coin.QUARTER);
        machine.insertCoin(Coin.QUARTER);
        machine.insertCoin(Coin.QUARTER);
        machine.insertCoin(Coin.QUARTER);
        machine.insertCoin(Coin.DIME);
        machine.insertCoin(Coin.DIME);
        machine.insertCoin(Coin.DIME);

        //Total balance should be $1.30

        // Should not dispense due to no change
        machine.selectItem("Coca Cola");

        assertEquals(130, machine.getCurrentBalance());
    }
}