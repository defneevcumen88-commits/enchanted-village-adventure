package org.uob.a1;

public class Room {
    public class Room {
    private String name;
    private String description;
    private char symbol;
    private Position position;
    private String featureDescription;

    private final int MAX_ITEMS = 10;
    private String[] itemNames = new String[MAX_ITEMS];
    private String[] itemDescriptions = new String[MAX_ITEMS];
    private int itemCount = 0;

    // Arrays for searchable and locked objects
    private String[] searchableObjects = new String[MAX_ITEMS];
    private String[] foundItems = new String[MAX_ITEMS];
    private int searchableCount = 0;

    private String[] lockedObjects = new String[MAX_ITEMS];
    private String[] requiredItems = new String[MAX_ITEMS];
    private int lockedCount = 0;

    public Room(String name, String description, char symbol, Position position) {
        this.name = name;
        this.description = description;
        this.symbol = symbol;
        this.position = position;
    }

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

    public void setFeatureDescription(String featureDescription) {
        this.featureDescription = featureDescription;
    }

    public String getFeatureDescription() {
        return featureDescription != null ? featureDescription : "There's nothing special about that feature.";
    }

    // Method to add an item and its description to the room
    public void addItem(String itemName, String itemDescription) {
        if (itemCount < MAX_ITEMS) {
            itemNames[itemCount] = itemName;
            itemDescriptions[itemCount] = itemDescription;
            itemCount++;
        } else {
            System.out.println("The room cannot hold more items.");
        }
    }

    // Method to get the description of a specific item
    public String getItemDescription(String itemName) {
        for (int i = 0; i < itemCount; i++) {
            if (itemNames[i].equalsIgnoreCase(itemName)) {
                return itemDescriptions[i];
            }
        }
        return "You don't see any item here.";
    }

    // Method to list all items in the room
    public String listItems() {
        if (itemCount == 0) {
            return "There are no items in this room.";
        }
        StringBuilder itemList = new StringBuilder("Items in this room:\n");
        for (int i = 0; i < itemCount; i++) {
            itemList.append("- ").append(itemNames[i]).append("\n");
        }
        return itemList.toString();
    }

    // Method to add a searchable object and the item it reveals
    public void addSearchableObject(String objectName, String foundItem) {
        if (searchableCount < MAX_ITEMS) {
            searchableObjects[searchableCount] = objectName;
            foundItems[searchableCount] = foundItem;
            searchableCount++;
        } else {
            System.out.println("The room cannot have more searchable objects.");
        }
    }

    public String searchRoom(Inventory inventory) {
        if (searchableCount == 0) {
            return "There's nothing here.";
        }

        StringBuilder foundItemsMessage = new StringBuilder("You found: ");
        for (int i = 0; i < searchableCount; i++) {
            String foundItem = foundItems[i];
            inventory.addItem(foundItem); // Add each found item to inventory
            foundItemsMessage.append(foundItem).append(", ");
        }

        // Clear searchable objects after revealing them
        searchableCount = 0;

        // Remove trailing comma and space, then return the message
        return foundItemsMessage.substring(0, foundItemsMessage.length() - 2) + ".";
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
        if (lockedCount < MAX_ITEMS) {
            lockedObjects[lockedCount] = objectName;
            requiredItems[lockedCount] = requiredItem;
            lockedCount++;
        } else {
            System.out.println("The room cannot have more locked objects.");
        }
    }

    // Method to open a locked object in the room
    public String openObject(String objectName, Inventory inventory) {
        for (int i = 0; i < lockedCount; i++) {
            if (lockedObjects[i].equalsIgnoreCase(objectName)) {
                String requiredItem = requiredItems[i];
                if (inventory.hasItem(requiredItem) != -1) {
                    removeLockedObject(i); // Remove locked object once opened
                    return "You opened the " + objectName + " with the " + requiredItem + "!";
                } else {
                    return "You need a " + requiredItem + " to open the " + objectName + ".";
                }
            }
        }
        return "The " + objectName + " isn't locked.";
    }

    // Helper method to remove a locked object once opened
    private void removeLockedObject(int index) {
        for (int i = index; i < lockedCount - 1; i++) {
            lockedObjects[i] = lockedObjects[i + 1];
            requiredItems[i] = requiredItems[i + 1];
        }
        lockedObjects[lockedCount - 1] = null;
        requiredItems[lockedCount - 1] = null;
        lockedCount--;
    }
}

    
}