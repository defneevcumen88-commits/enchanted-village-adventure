package org.uob.a1;

public class Room {
    // Basic properties of the room
    private String name; 
    private String description; 
    private char symbol; 
    private Position position; 
    private String featureDescription; 

    // Maximum items or objects allowed in the room
    private final int MAX_ITEMS = 10;

    // Arrays to hold item names and descriptions
    private String[] itemNames = new String[MAX_ITEMS];
    private String[] itemDescriptions = new String[MAX_ITEMS];
    private int itemCount = 0; // Counter for items in the room

    // Arrays to hold searchable objects and their hidden items
    private String[] searchableObjects = new String[MAX_ITEMS];
    private String[] foundItems = new String[MAX_ITEMS];
    private int searchableCount = 0; // Counter for searchable objects in the room

    // Arrays to hold locked objects and required items to unlock them
    private String[] lockedObjects = new String[MAX_ITEMS];
    private String[] requiredItems = new String[MAX_ITEMS];
    private int lockedCount = 0; // Counter for locked objects in the room

    // Constructor to initialize the room's basic attributes
    public Room(String name, String description, char symbol, Position position) {
        this.name = name;
        this.description = description;
        this.symbol = symbol;
        this.position = position;
    }

    // Getter methods to retrieve room properties
    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public char getSymbol() {
        return symbol;
    }

    public Position getPosition() {
        return position;
    }

    // Method to set a description for the room's unique feature
    public void setFeatureDescription(String featureDescription) {
        this.featureDescription = featureDescription;
    }

    // Method to get a description of the room's feature, including regular items and searchable objects
    public String getFeatureDescription() {
        // If there's a specific feature description, use it; otherwise, display a default message
        StringBuilder fullFeatureDescription = new StringBuilder(
            featureDescription != null ? featureDescription : "There's nothing special here."
        );

        // Check if there are any regular items in the room
        if (itemCount > 0) {
            // Add a statement to describe the items present in the room
            fullFeatureDescription.append(" You notice:");
            // Loop through all items and add each item's name to the description
            for (int i = 0; i < itemCount; i++) {
                fullFeatureDescription.append(" a ").append(itemNames[i]).append(",");
            }
            // Remove the last comma to keep the sentence structure correct
            fullFeatureDescription.setLength(fullFeatureDescription.length() - 1); // Remove last comma
            fullFeatureDescription.append("."); // End the sentence after listing items
        }

        // Check if there are any searchable objects in the room
        if (searchableCount > 0) {
            // Add a hint suggesting that there are interesting objects that could be searched
            fullFeatureDescription.append(" There seems to be something interesting about:");
            // Loop through all searchable objects and add each object's name to the description
            for (int i = 0; i < searchableCount; i++) {
                fullFeatureDescription.append(" the ").append(searchableObjects[i]).append(",");
            }
            // Remove the last comma to ensure correct sentence structure
            fullFeatureDescription.setLength(fullFeatureDescription.length() - 1); // Remove last comma
            fullFeatureDescription.append(". Maybe you should search it."); // Prompt the player to search
        }

        // Return the complete feature description, including items and searchable hints
        return fullFeatureDescription.toString();
    }
    
 // Method to add an item and its description to the room
    public void addItem(String itemName, String itemDescription) {
        // Check if there's available space to add a new item (room's item limit)
        if (itemCount < MAX_ITEMS) {
            // Add the item's name to the itemNames array at the current itemCount index
            itemNames[itemCount] = itemName;
            // Add the item's description to the itemDescriptions array at the same index
            itemDescriptions[itemCount] = itemDescription;
            // Increment itemCount to reflect the newly added item
            itemCount++;
        } else {
            // Print a message if the room has reached the maximum number of items
            System.out.println("The room cannot hold more items.");
        }
    }

    // Check if a specific item exists in the room
    public boolean hasItem(String itemName) {
        // Iterate through all items in the room
        for (int i = 0; i < itemCount; i++) {
            // Compare each item's name with the given item name, ignoring case
            if (itemNames[i].equalsIgnoreCase(itemName)) {
                return true; // Return true if the item is found
            }
        }
        return false; // Return false if the item is not found
    }
    
    // Remove a specific item from the room
    public void removeItem(String itemName) {
        // Iterate through all items in the room
        for (int i = 0; i < itemCount; i++) {
            // Check if the current item matches the item to be removed, ignoring case
            if (itemNames[i].equalsIgnoreCase(itemName)) {
                // Shift all items down in the array to fill the gap created by the removed item
                for (int j = i; j < itemCount - 1; j++) {
                    itemNames[j] = itemNames[j + 1]; // Move the item name
                    itemDescriptions[j] = itemDescriptions[j + 1]; // Move the item description
                }
                // Set the last item slot to null after shifting items down
                itemNames[itemCount - 1] = null;
                itemDescriptions[itemCount - 1] = null;
                itemCount--; // Decrease the count of items in the room
                break; // Exit the loop after removing the item
            }
        }
    }

    // Method to get the description of a specific item in the room
    public String getItemDescription(String itemName) {
        // Loop through all items currently in the room
        for (int i = 0; i < itemCount; i++) {
            // Check if the current item name matches the itemName parameter (case-insensitive)
            if (itemNames[i].equalsIgnoreCase(itemName)) {
                // If a match is found, return the corresponding item description
                return itemDescriptions[i];
            }
        }
        // If the item isn't found in the room, return a default message
        return "You don't see any item here.";
    }

 // Method to list all items in the room
    public String listItems() {
        // Check if there are any items in the room
        if (itemCount == 0) {
            return "There are no items in this room."; // Return a message if the room is empty
        }

        // Initialize a StringBuilder to construct the item list
        StringBuilder itemList = new StringBuilder("Items in this room:\n");
        // Loop through each item in the room up to itemCount
        for (int i = 0; i < itemCount; i++) {
            itemList.append("- ").append(itemNames[i]).append("\n"); // Append each item name to the list
        }
        // Convert the StringBuilder to a string and return it
        return itemList.toString();
    }

    // Method to add a searchable object and the item it reveals when found
    public void addSearchableObject(String objectName, String foundItem) {
        // Check if there’s space for more searchable objects in the room
        if (searchableCount < MAX_ITEMS) {
            // Add the object name and the item it contains to their respective arrays
            searchableObjects[searchableCount] = objectName;
            foundItems[searchableCount] = foundItem;
            searchableCount++; // Increment searchableCount to keep track of added objects
        } else {
            // Print a message if the room has reached the limit for searchable objects
            System.out.println("The room cannot have more searchable objects.");
        }
    }

    // Method to search an object in the room and add any found items to the inventory
    public String searchObject(String objectName, Inventory inventory, Score score) {
        // Loop through all searchable objects up to searchableCount
        for (int i = 0; i < searchableCount; i++) {
            // Check if the objectName matches any searchable object case-insensitive.
            if (searchableObjects[i].equalsIgnoreCase(objectName)) {
                String foundItem = foundItems[i]; // Retrieve the item found in the object

                inventory.addItem(foundItem); // Add the found item to the player's inventory
                removeSearchableObject(i); // Remove the searchable object after the item is found
                score.solvePuzzle(); // Increase the player's score for solving the "puzzle" 

                // Return a message indicating the item found and that the score increased
                return "You found a " + foundItem + " in the " + objectName + "! Your score increased.";
            }
        }
        // If the object is not found in searchable objects, return a message indicating nothing was found
        return "There's nothing in the " + objectName + ".";
    }

    // Helper method to remove a searchable object once found
    private void removeSearchableObject(int index) {
        for (int i = index; i < searchableCount - 1; i++) {
            searchableObjects[i] = searchableObjects[i + 1];
            foundItems[i] = foundItems[i + 1];
        }
        searchableObjects[searchableCount - 1] = null;
        foundItems[searchableCount - 1] = null;
        searchableCount--;
    }
    
 // Method to add a locked object with the required item to unlock
    public void addLockedObject(String objectName, String requiredItem) {
        // Check if there's space to add another locked object
        if (lockedCount < MAX_ITEMS) {
            // Store the object name and the required item to unlock it
            lockedObjects[lockedCount] = objectName;
            requiredItems[lockedCount] = requiredItem;
            lockedCount++; // Increment the count of locked objects
        } else {
            // Print a message if the room already has the maximum number of locked objects
            System.out.println("The room cannot have more locked objects.");
        }
    }

    // Helper method to remove a locked object once it has been opened
    private void removeLockedObject(int index) {
        // Shift all elements after the specified index to the left, overwriting the opened object
        for (int i = index; i < lockedCount - 1; i++) {
            lockedObjects[i] = lockedObjects[i + 1];         // Move next object to current position
            requiredItems[i] = requiredItems[i + 1];         // Move corresponding required item
        }
        // Clear the last slot since it has been shifted left
        lockedObjects[lockedCount - 1] = null;
        requiredItems[lockedCount - 1] = null;
        lockedCount--; // Decrement the count of locked objects
    }

    // Method to attempt opening a locked object in the room
    public String openObject(String objectName, Inventory inventory, Score score) {
        // Loop through all locked objects to find a match with the specified object name
        for (int i = 0; i < lockedCount; i++) {
            // Check if the object name matches any locked object (case-insensitive)
            if (lockedObjects[i].equalsIgnoreCase(objectName)) {
                String requiredItem = requiredItems[i]; // Retrieve the required item to unlock this object
                
                // Check if the required item is in the player's inventory
                if (inventory.hasItem(requiredItem) != -1) {
                    removeLockedObject(i); // Remove the locked object after unlocking
                    score.solvePuzzle();   // Increase the score as a reward for solving the "puzzle"
                    
                    // Return a message indicating success and score increase
                    return "You opened the " + objectName + " with the " + requiredItem + "! Your score increased.";
                } else {
                    // If the required item is not in the inventory, inform the player
                    return "You need a " + requiredItem + " to open the " + objectName + ".";
                }
            }
        }
        // If the specified object is not found among the locked objects, return a message indicating it isn't locked
        return "The " + objectName + " isn't locked.";
    }

}
