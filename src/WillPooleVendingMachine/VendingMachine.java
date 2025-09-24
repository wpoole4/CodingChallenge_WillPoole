package WillPooleVendingMachine;
import java.io.FileNotFoundException;
import java.util.*;

/**
 *
 * @author Will Poole
 */
//Class for Vending Machine, primary class for implementing vending machine functions
public class VendingMachine {
    private Inventory inventory = new Inventory();
    CoinInventory coinInventory = new CoinInventory();
    private ArrayList<Coin> insertedCoins = new ArrayList<>();
    private int currentBalance = 0;

    //Constructor for VendingMachine, should preload from file but add one item just in case
    public VendingMachine() throws FileNotFoundException {
        inventory.addItem(new Item("Coca Cola", 125, 4));
    }

    /** Getter for current balance value
     *
     * @return Value of the curent balance
     */
    public int getCurrentBalance() {
        return currentBalance;
    }

    /** Getter for the inventory
     *
     * @return the inventory
     */
    public Inventory getInventory() {
        return inventory;
    }

    /** Getter for coin inventory
     *
     * @return The coin inventory
     */
    public CoinInventory getCoinInventory() {
        return coinInventory;
    }
    /** Getter for the coins currently inserted
     *
     * @return Inserted coins
     */
    public List<Coin> getInsertedCoins() {
        return new ArrayList<>(insertedCoins); // return a copy to protect internal state
    }

    //Method to display item inventory
    public void showItems(){
        inventory.displayInv();
    }

    //Method to display coins in machine, mainly for testing
    public void showCoins(){
        coinInventory.displayCoinInventory();
    }

    /** Method to insert coin
     *
     * @param coin inserted
     */
    public void insertCoin(Coin coin) {
        insertedCoins.add(coin);
        currentBalance += coin.getValue();
        System.out.printf("Inserted %s. Current Balance: $%.2f\n", coin.name(), (currentBalance / 100.0));
    }

    /** Method to select an item and dispense it
     *
     * @param name of item
     */
    public void selectItem(String name) {
        Item item = inventory.getItem(name);
        //Check if item exists
        if (item == null) {
            System.out.println("Invalid selection. Item does not exist");
            return;
        }
        //Check if item is in stock
        if (item.getQuantity() <= 0){
            System.out.println("This item is out of stock, sorry!");
            return;
        }
        //Check if user inserted enough coins
        if (currentBalance < item.getPrice()){
            System.out.printf("Insufficient funds. The item costs: $%.2f and you have $%.2f\n", (item.getPrice() / 100.0), (currentBalance / 100.0));
            return;
        }

        //Check if machine has required change for the transaction
        int changeRequired = currentBalance - item.getPrice();
        if (changeRequired > 0 && !coinInventory.hasChangeForAmount(changeRequired)) {
            System.out.println("Sorry, machine cannot make change for this transaction.");
            return;
        }

        //All checks passed, update item and coin inventory along with clearing inserted coins

        item.reduceQuantity();
        coinInventory.addCoins(insertedCoins);
        insertedCoins.clear();

        System.out.println("Dispensed: " + item.getItemName());

        //Print out change returned, if any
        if (changeRequired > 0){
            List<Coin> change = coinInventory.getChange(changeRequired);
            System.out.println("Change returned: ");
            for (Coin c: change) {
                System.out.print(c.name() + " ");
            }
            System.out.println();
        }
        currentBalance = 0;
    }

    //Method to cancel transaction and return coins
    public void cancelTransaction() {
        System.out.println("Transaction canceled. Returning: ");
        for (Coin c : insertedCoins){
            System.out.print(c.name() + " ");
        }
        //Clear inserted coins and reset balance
        System.out.println();
        insertedCoins.clear();
        currentBalance = 0;
    }
}
