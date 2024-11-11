package org.uob.a1;

import java.util.Scanner;

public class Game {

	private Room currentRoom;
    private Inventory inventory;
    private Score score;
    private Map gameMap;
    private Room[] rooms; 
    
    public static void main(String[] args) {
        Game game = new Game(); 
        game.play(); // Start the game
    }
    
    // Game constructor to initialize game components and setup rooms
    public Game() {
        inventory = new Inventory();
        score = new Score(100);
        gameMap = new Map(10, 10); // 10x10 map for room placement
        rooms = new Room[10]; // Array to hold the 10 unique rooms

        // Creating rooms with descriptions, features, items, and puzzles
        // Room 1: Village Square
        rooms[0] = new Room("Village Square", "A quaint square with cobblestone paths and flower-filled planters.", 'S', new Position(5, 5));
        rooms[0].setFeatureDescription("A large fountain with a playful, stone squirrel statue.");
        rooms[0].addSearchableObject("fountain", "golden acorn"); // Item found by searching

        // Room 2: Grandma Willow’s Kitchen
        rooms[1] = new Room("Grandma Willow’s Kitchen", "A warm kitchen filled with the smell of fresh cookies.", 'K', new Position(5, 6));
        rooms[1].setFeatureDescription("The table is set with a pot of tea and fresh cookies.");
        rooms[1].addItem("magic whisk", "A whisk that glows faintly, perfect for baking magical treats!"); // Freely available item

        // Room 3: Cozy Library
        rooms[2] = new Room("Cozy Library", "Rows of books line the walls, and soft chairs invite you to sit and read.", 'L', new Position(5, 4));
        rooms[2].setFeatureDescription("An old, wooden chest rests in the corner, decorated with tiny carvings.");
        rooms[2].addLockedObject("chest", "golden acorn"); // Puzzle: Chest locked, requires golden acorn to open

        // Room 4: Blooming Garden
        rooms[3] = new Room("Blooming Garden", "A colorful garden with all kinds of flowers and buzzing bees.", 'G', new Position(4, 5));
        rooms[3].setFeatureDescription("A small watering can sits next to a bed of vibrant roses.");
        rooms[3].addItem("flower crown", "A delicate crown woven from magical flowers."); // Freely available item

        // Room 5: Wishing Well
        rooms[4] = new Room("Wishing Well", "A stone well with an engraved plaque that reads 'Make a wish!'", 'W', new Position(6, 5));
        rooms[4].setFeatureDescription("The well seems deeper than it looks. You feel a soft breeze from within.");
        rooms[4].addLockedObject("well bucket", "magic whisk"); // Puzzle: Requires magic whisk to lower the bucket
        rooms[4].addSearchableObject("well bucket", "shiny pebble"); // Item found after solving puzzle

        // Room 6: Enchanted Forest Path
        rooms[5] = new Room("Enchanted Forest Path", "A winding path through the trees, illuminated by tiny, glowing mushrooms.", 'P', new Position(4, 6));
        rooms[5].setFeatureDescription("A hollow log is covered in moss and invites exploration.");
        rooms[5].addItem("fairy lantern", "A small lantern that glows with soft, magical light."); // Freely available item

        // Room 7: Potion Shop
        rooms[6] = new Room("Potion Shop", "Shelves filled with colorful potions and jars of herbs line the walls.", 'T', new Position(4, 4));
        rooms[6].setFeatureDescription("A bubbling cauldron in the corner releases pleasant, herbal steam.");
        rooms[6].addSearchableObject("cauldron", "potion of luck"); // Search cauldron to find potion

        // Room 8: The Pumpkin Patch
        rooms[7] = new Room("The Pumpkin Patch", "A field filled with plump pumpkins of all sizes, each with unique carvings.", 'P', new Position(6, 4));
        rooms[7].setFeatureDescription("One of the pumpkins has a hidden compartment with a little door.");
        rooms[7].addLockedObject("pumpkin", "potion of luck"); // Puzzle: Use the potion of luck to open the pumpkin

        // Room 9: Crystal Cave
        rooms[8] = new Room("Crystal Cave", "A sparkling cave filled with shimmering crystals and a soft, magical hum.", 'C', new Position(6, 6));
        rooms[8].setFeatureDescription("A large crystal glows at the center, casting rainbow light around the room.");
        rooms[8].addItem("crystal shard", "A small piece of a magical crystal."); // Freely available item

        // Room 10: Treehouse Lookout
        rooms[9] = new Room("Treehouse Lookout", "A cozy treehouse nestled in the branches of an ancient tree.", 'H', new Position(3, 5));
        rooms[9].setFeatureDescription("A small locked box sits in the corner with a tiny heart-shaped keyhole.");
        rooms[9].addLockedObject("box", "crystal shard"); // Puzzle: Unlock box with crystal shard
        rooms[9].addSearchableObject("box", "tiny star"); // Item found after solving puzzle

        // Place each room on the game map
        for (Room room : rooms) {
            gameMap.placeRoom(room.getPosition(), room.getSymbol());
        }

        currentRoom = rooms[0]; // Set the starting room to Village Square
    }
    
    // Main gameplay loop
    public void play() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the game! Type 'help' for a list of commands.");

        // Set flag to control game loop
        boolean playing = true;

        // Main game loop
        while (playing) {
            System.out.print(">> ");
            String command = scanner.nextLine().toLowerCase().trim(); // Read and format user input
            String[] commandParts = command.split(" ", 2); // Split command into main command and argument

            // Check if the command is a "move" command
            if (commandParts[0].equals("move")) {
                if (commandParts.length > 1) { // Check if direction is provided
                    move(commandParts[1]); // Call move method with direction
                } else {
                    System.out.println("Specify a direction (north, south, east, west).");
                }
            } else {
                // Process other commands
                switch (commandParts[0]) {
                    
                    // "look" command to view room details, features, or items
                    case "look":
                        if (commandParts.length == 1) {
                            System.out.println(currentRoom.getDescription()); // Look around the room
                        } else if (commandParts[1].equals("feature")) {
                            System.out.println(currentRoom.getFeatureDescription()); // Look at a specific feature
                        } else if (commandParts[1].equals("item")) {
                            System.out.println(currentRoom.listItems()); // List all items in the room
                        } else {
                            System.out.println(currentRoom.getItemDescription(commandParts[1])); // Look at a specific item
                        }
                        break;

                    // "search" command to search objects in the room
                    case "search":
                        if (commandParts.length > 1) {
                            System.out.println(currentRoom.searchObject(commandParts[1], inventory, score)); // Search specific object
                        } else {
                            System.out.println("Specify an object to search."); // Prompt if no object specified
                        }
                        break;

                    // "pick" command for picking up items
                    case "pick":
                        if (commandParts.length > 1) {
                            String item = commandParts[1];
                            if (currentRoom.hasItem(item)) { // Check if the item exists in the room
                                inventory.addItem(item); // Add item to inventory
                                currentRoom.removeItem(item); // Remove item from the room
                                System.out.println("You picked up the " + item + ".");
                            } else {
                                System.out.println("There is no " + item + " here.");
                            }
                        } else {
                            System.out.println("Specify an item to pick up.");
                        }
                        break;
                        
                    // "open" command to open locked objects if requirements are met
                    case "open":
                        if (commandParts.length > 1) {
                            System.out.println(currentRoom.openObject(commandParts[1], inventory, score)); // Try to open specific object
                        } else {
                            System.out.println("Specify an object to open."); // Prompt if no object specified
                        }
                        break;

                    // "inventory" command to display player's current inventory
                    case "inventory":
                        System.out.println("Inventory: " + inventory.displayInventory()); // Show inventory
                        break;

                    case "score":
                        System.out.println("Current score: " + score.getScore()); // Display score
                        break;

                    case "map":
                        System.out.println(gameMap.display()); // Display the map
                        break;

                    case "help":
                        displayHelp(); // Show help information
                        break;

                    case "quit":
                        System.out.println("Thank you for playing!"); // Farewell message
                        playing = false; // End game loop
                        break;

                    // Handle unknown commands
                    default:
                        System.out.println("Unknown command. Type 'help' for a list of commands.");
                }
            }
        }
        scanner.close(); // Close the scanner resource when game ends
    }

 // Handles player movement in the specified direction
    private void move(String direction) {
        // Get the target position based on the given direction
        Position newPosition = getNewPosition(direction);

        // Iterate over all rooms to check if a room exists at the target position
        for (Room room : rooms) {
            // If a room's position matches the target position, move the player there
            if (room.getPosition().x == newPosition.x && room.getPosition().y == newPosition.y) {
                currentRoom = room; // Update the current room to the new room
                score.visitRoom(); // Increase score for visiting a new room
                System.out.println("You move " + direction + " to " + currentRoom.getName() + "."); // Feedback message
                return; // Exit the method once the room is found and player has moved
            }
        }
        // If no room is found at the target position, inform the player they can't move in that direction
        System.out.println("You can't move in that direction.");
    }

    // Calculates the new position based on the direction provided
    private Position getNewPosition(String direction) {
        // Get the current x and y coordinates of the player's current room
        int x = currentRoom.getPosition().x;
        int y = currentRoom.getPosition().y;

        // Update coordinates based on the specified direction
        switch (direction.toLowerCase()) {
            case "north": 
            	y = y - 1; break; // Move up (north) by decreasing y
            case "south": 
            	y = y + 1; break; // Move down (south) by increasing y
            case "east": 
            	x = x + 1; break;  // Move right (east) by increasing x
            case "west": 
            	x = x - 1; break;  // Move left (west) by decreasing x
            default: 
            	System.out.println("Invalid direction."); break; // Handle invalid direction input
        }

        // Return a new Position object with the updated coordinates
        return new Position(x, y);
    }


    // Display list of available commands
    private void displayHelp() {
        System.out.println("Available commands:");
        System.out.println("  move <direction> - Move north, south, east, or west.");
        System.out.println("  look - Look around the current room.");
        System.out.println("  look <feature> - Look at a feature in the room.");
        System.out.println("  look <item> - Look at an item in the room.");
        System.out.println("  search <object> - Search an object in the room to find hidden items.");
        System.out.println("  open <object> - Open a locked object if you have the required item.");
        System.out.println("  pick <item> - Pick up an item in the room and add it to your inventory.");
        System.out.println("  inventory - Show your inventory.");
        System.out.println("  score - Display your current score.");
        System.out.println("  map - Show the map.");
        System.out.println("  help - Show this help message.");
        System.out.println("  quit - Quit the game.");
    } 
}