package org.uob.a1;

	
	public class Inventory {
	    private final int MAX_ITEMS = 10; 
	    private String[] items;           
	    private int itemCount;     
	
	    public Inventory() {
	        items = new String[MAX_ITEMS];
	        itemCount = 0;
	    }
	
	    public void addItem(String item) {
	        if (hasItem(item) != -1) {
	            System.out.println("Item already exists in inventory.");
	            return;
	        }
	        if (itemCount < MAX_ITEMS) {
	            items[itemCount] = item;
	            itemCount++;
	        } else {
	            System.out.println("Inventory is full.");
	        }
	    }
	
	    public int hasItem(String item) {
	        for (int i = 0; i < itemCount; i++) {
	            if (items[i].equalsIgnoreCase(item)) {
	                return i;
	            }
	        }
	        return -1;
	    }
	
	    public void removeItem(String item) {
	        int index = hasItem(item);
	        if (index != -1) {
	            // Shift items to remove the gap
	            for (int i = index; i < itemCount - 1; i++) {
	                items[i] = items[i + 1];
	            }
	            items[itemCount - 1] = null; // Clear last slot
	            itemCount--;
	        } else {
	            System.out.println("Item not found in inventory.");
	        }
	    }
	
	    public String displayInventory() {
	        StringBuilder inventoryList = new StringBuilder();
	        for (int i = 0; i < itemCount; i++) {
	            inventoryList.append(items[i]).append(" ");
	        }
	        return inventoryList.toString(); // Keep trailing space
	    }
	
   

   
}