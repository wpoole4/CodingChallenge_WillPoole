package WillPooleVendingMachine;

/**
 *
 * @author Will Poole
 */
//Implement a coin enum class to represent each fixed coin value (1 cent, 5 cents, 10 cents, 25 cents)
public enum Coin {
    PENNY(1), NICKEL(5), DIME(10), QUARTER(25);

    private final int value;

    //Constructor for coin object
    Coin(int value){
        this.value = value;
    }

    /** Getter for coin value
     *
     * @return Value of the coin
     */
    public int getValue() {
        return value;
    }
}
