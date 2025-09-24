package WillPooleVendingMachine;
import java.util.*;

//Class of coin inventory, to keep track of coin storage. EnumMap is used
public class CoinInventory {
    private EnumMap<Coin, Integer> coins = new EnumMap<>(Coin.class);

    //Constructor for CoinInventory that preloads coins
    public CoinInventory(){
        //Initialize the coin inventory with 10 coins of each value
        for (Coin c : Coin.values()){
            coins.put(c, 10);
        }
    }

    /** Getter for coins enummap
     *
     * @return Coins enummap
     */
    public EnumMap<Coin, Integer> getCoins(){
        return coins;
    }
    /** Method to add coin to coin inventory
     *
     * @param c Coin to add
     */
    public void addCoin(Coin c) {
        coins.put(c, coins.get(c) + 1);
    }

    /** Method to add multiple coins to coin inventory
     *
     * @param cs List of coins to add
     */
    public void addCoins(List<Coin> cs) {
        for (Coin c : cs){
            addCoin(c);
        }
    }
    /** Method to create change using the LEAST amount of coins
     *
     * @param amount of cents to produce for change
     * @return Return list of change produced OR empty list if no change
     */
    private List<Coin> makeChange(int amount, EnumMap<Coin, Integer> available) {
        //No change calculation required if amount is 0
        if (amount == 0) return new ArrayList<>();
        //List for the best combination of coins
        List<Coin> best = null;

        // Try each coin type
        for (Coin c : Coin.values()) {
            //Check if coin exists and doesn't exceed remaining amount
            int count = available.get(c);
            if (count > 0 && amount >= c.getValue()) {
                //Use one coin
                available.put(c, count - 1);
                //Use recursion to search for combinations starting with this coin
                List<Coin> attempt = makeChange(amount - c.getValue(), available);
                //Backtrack so coin isn't permanently consumed
                available.put(c, count);

                //If attempt is NOT null, then proper combination found
                if (attempt != null) {
                    //Add coin to attempt
                    attempt.add(c);
                    //If best doesn't exist or attempt uses fewer coins than best, make new best
                    if (best == null || attempt.size() < best.size()) {
                        best = new ArrayList<>(attempt);
                    }
                }
            }
        }
        return best;
    }
    /** Method to get change after calculation
     *
     * @param amount of cents to produce for change
     * @return Return list of change produced OR null if no change exists
     */
    public List<Coin> getChange(int amount) {
        List<Coin> change = makeChange(amount, coins);
        if (change != null){
            for (Coin c: change) {
                coins.put(c, coins.get(c) - 1);
            }
            return change;
        }
        return null;
    }

    /** Method to check if change exists for an amount.
     *
     * @param amount of cents to produce for change
     * @return Return true or false if change can exist or not
     */
    public boolean hasChangeForAmount(int amount) {
        //Make a temp EnumMap so we can use makeChange method instead of getChange (getChange removes coins)
        EnumMap<Coin, Integer> temp = new EnumMap<>(coins);
        return makeChange(amount, temp) != null;
    }
    //Method to display the amount of coins in inventory for each type
    protected void displayCoinInventory() {
        System.out.println("\n--- COIN INVENTORY ---");
        for (Coin c : Coin.values()){
            int count = coins.getOrDefault(c, 0);
            System.out.printf((c.name()) + ": " + count + " $%.2f\n", (count * c.getValue()) / 100.0);
        }
    }
}
