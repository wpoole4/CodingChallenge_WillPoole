package WillPooleVendingMachine;

import java.util.ArrayList;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 *
 * @author Will Poole
 */
//Class of item inventory, inventory is stocked for testing purposes using a csv file
public class Inventory {

    private ArrayList<Item> items = new ArrayList<>();

    Inventory() throws FileNotFoundException{
        //Add some inventory for testing purposes
        File file = new File("ItemInventory.csv");
        Scanner fileScanner = new Scanner(file);
        if (fileScanner.hasNextLine()) {
            fileScanner.nextLine();
        }
        while (fileScanner.hasNext()){
            String line = fileScanner.nextLine();
            String[] strings = line.split(",");
            Item i = new Item(strings[0],Integer.parseInt(strings[1]), Integer.parseInt(strings[2]));
            items.add(i);
        }
    }

    /** Method to add an item to Inventory
     *
     * @param item to add to inventory
     */
    public void addItem(Item item){
        items.add(item);
    }
    /** Method to retrieve item from inventory
     *
     * @param name of the item
     * @return Item found or null if no item
     */
    public Item getItem(String name){
        for (Item i : items) {
            if (i.getItemName().equalsIgnoreCase(name)) {
                return i;
            }
        }
        return null;
    }

    //Method to display info of each item in inventory
    public void displayInv(){
        //Iterate through the inventory and display info of each product
        for (Item item : items) {
            item.display();
        }
    }
}
