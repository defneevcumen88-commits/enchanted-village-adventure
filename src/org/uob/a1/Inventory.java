package org.uob.a1;

public class Inventory {
    private final int MAX_ITEMS = 10; // Maximum number of items inventory can hold
    private String[] items;           // Array to store items in the inventory
    private int itemCount;            // Current count of items in the inventory

    // Constructor to initialize the inventory with empty slots
    public Inventory() {
        items = new String[MAX_ITEMS]; // Initialize array to hold up to MAX_ITEMS
        itemCount = 0;                 // Set initial item count to 0
    }

    // Adds an item to the inventory if it's not already present and there's space
    public void addItem(String item) {
        if (hasItem(item) != -1) {     // Check if item is already in inventory
            System.out.println("Item already exists in inventory.");
            return;                    // Exit if item is already present
        }
        if (itemCount < MAX_ITEMS) {   // Check if there’s room in the inventory
            items[itemCount] = item;   // Add item to the next available slot
            itemCount++;               // Increase the item count
        } else {
            System.out.println("Inventory is full."); // Notify if inventory is full
        }
    }

    // Checks if an item exists in the inventory, returning its index or -1 if absent
    public int hasItem(String item) {
        for (int i = 0; i < itemCount; i++) {         // Loop through all items
            if (items[i].equalsIgnoreCase(item)) {     // Case-insensitive comparison
                return i;                              // Return index if found
            }
        }
        return -1;                                     // Return -1 if item not found
    }

    // Removes an item from the inventory if it exists, shifting remaining items
    public void removeItem(String item) {
        int index = hasItem(item);                    // Get index of item to remove
        if (index != -1) {                            // If item is found in inventory
            for (int i = index; i < itemCount - 1; i++) {
                items[i] = items[i + 1];              // Shift items to the left
            }
            items[itemCount - 1] = null;              // Clear the last slot
            itemCount--;                              // Decrease item count
        } else {
            System.out.println("Item not found in inventory."); // Notify if item not found
        }
    }

    // Displays all items in the inventory as a single space-separated string
    public String displayInventory() {
        StringBuilder inventoryList = new StringBuilder();
        for (int i = 0; i < itemCount; i++) {          // Loop through all items
            inventoryList.append(items[i]).append(" "); // Append each item with space
        }
        return inventoryList.toString();               // Return items as a single string
    }
}
