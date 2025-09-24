package WillPooleVendingMachine;

/**
 *
 * @author Will Poole
 */
//Class for items in vending machine
public class Item {
    //Fields for name, price, and quantity of item
    private String name;
    private int price; //in cents
    private int quantity;

    //Constructor for an item object
    public Item(String itemName, int price, int quantity) {
        this.name = itemName;
        this.price = price;
        this.quantity = quantity;
    }

    /** Getter for the item name
     *
     * @return Name of the item
     */
    public String getItemName() {
        return name;
    }

    /** Getter for the item price
     *
     * @return Price of the item
     */
    public int getPrice() {
        return price;
    }

    /** Getter for the item quantity
     *
     * @return Quantity of the item
     */
    public int getQuantity() {
        return quantity;
    }


    //Method to decrement the quantity
    public void reduceQuantity() {
        if (quantity > 0) {
            quantity--;
        }
    }

    /** Method to restock quantity based on amount parameter, mainly for testing
     *
     * @param amount Amount of quantity to add
     */
    public void restock(int amount){
        quantity += amount;
    }

    // Method to display item info
    public void display(){
        System.out.println("Item Name: " + getItemName());
        System.out.printf("Price: $%.2f\n",(getPrice() / 100.0));
        System.out.println("Quantity: " + getQuantity());
    }
    /** Overridden toString method for Item class
     *
     * @return String for toString
     */    @Override
    public String toString(){
        return this.getItemName() + ", " + this.getPrice() + ", " + this.getQuantity() + "\n";
    }
}