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
		testConstructor1(); 
		testAddItem(); 
		testHasItem(); 
		testRemoveItem(); 
		testDisplayInventory(); 
        System.out.println("111111111------------------------------------------------------------------------");
		testConstructor2(); 
		testPlaceRoom(); 
		testDisplay(); 
        System.out.println("222222222------------------------------------------------------------------------");
		testConstructor3();   
		testX(); 
		testY(); 
        System.out.println("333333333------------------------------------------------------------------------");
		testConstructor4(); 
		testGetName(); 
		testGetDescription(); 
		testGetPosition(); 
        System.out.println("444444444------------------------------------------------------------------------");
		testConstructor5(); 
		testGetScore(); 
		testVisitRoom();   
		testSolvePuzzle();   
        System.out.println("55555555------------------------------------------------------------------------");
        game.play();
    }
    
    public Game() {
        inventory = new Inventory();
        score = new Score(100);
        gameMap = new Map(10, 10);

        // Setting up rooms
        rooms = new Room[3];
        rooms[0] = new Room("Glade", "An open glade surrounded by forest", 'G', new Position(0, 0));
        rooms[1] = new Room("Cabin", "An old cabin in the woods", 'C', new Position(0, 1));
        rooms[2] = new Room("Riverbank", "A calm river flowing by", 'R', new Position(1, 0));

        // Adding feature and item descriptions for each room
        rooms[0].setFeatureDescription("A large oak tree with sprawling branches.");

        rooms[0].addItem("rusty key", "An old, rusty key that looks fragile.");
        rooms[1].addItem("lantern", "A dusty lantern that could be useful in the dark.");

        rooms[0].addSearchableObject("chest", "key");
        rooms[1].addLockedObject("door", "key");


        for (Room room : rooms) {
            gameMap.placeRoom(room.getPosition(), room.getSymbol());
        }

        currentRoom = rooms[0];
    }
    
    public void play() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the game! Type 'help' for a list of commands.");
        boolean playing = true;

        while (playing) {
            System.out.print(">> ");
            String command = scanner.nextLine().toLowerCase().trim();
            String[] commandParts = command.split(" ", 2);

            if (commandParts[0].equals("move")) {
                if (commandParts.length > 1) {
                    move(commandParts[1]);
                } else {
                    System.out.println("Specify a direction (north, south, east, west).");
                }
            } else {
                switch (commandParts[0]) {
                    case "look":
                        if (commandParts.length == 1) {
                            System.out.println(currentRoom.getDescription());
                        } else if (commandParts[1].equals("feature")) {
                            System.out.println(currentRoom.getFeatureDescription());
                        } else if (commandParts[1].equals("item")) {
                            System.out.println(currentRoom.listItems());
                        } else {
                            System.out.println(currentRoom.getItemDescription(commandParts[1]));
                        }
                        break;

                    case "search":
                        // Search the room for any hidden items
                        System.out.println(currentRoom.searchRoom(inventory));
                        break;

                    case "inventory":
                        System.out.println("Inventory: " + inventory.displayInventory());
                        break;

                    case "score":
                        System.out.println("Current score: " + score.getScore());
                        break;

                    case "map":
                        System.out.println(gameMap.display());
                        break;

                    case "help":
                        displayHelp();
                        break;

                    case "quit":
                        System.out.println("Thank you for playing!");
                        playing = false;
                        break;

                    default:
                        System.out.println("Unknown command. Type 'help' for a list of commands.");
                }
            }
        }
        scanner.close();
    }


    private void move(String direction) {
        Position newPosition = getNewPosition(direction);

        for (Room room : rooms) {
            if (room.getPosition().x == newPosition.x && room.getPosition().y == newPosition.y) {
                currentRoom = room;
                score.visitRoom();
                System.out.println("You move " + direction + " to " + currentRoom.getName() + ".");
                return;
            }
        }
        System.out.println("You can't move in that direction.");
    }




    private Position getNewPosition(String direction) {
        int x = currentRoom.getPosition().x;
        int y = currentRoom.getPosition().y;

        switch (direction.toLowerCase()) {
            case "north": y -= 1; break;
            case "south": y += 1; break;
            case "east": x += 1; break;
            case "west": x -= 1; break;
            default: System.out.println("Invalid direction."); break;
        }

        return new Position(x, y);
    }

    private void displayHelp() {
        System.out.println("Available commands:");
        System.out.println("  move <direction> - Move north, south, east, or west.");
        System.out.println("  look - Look around the current room.");
        System.out.println("  look <feature> - Look at a feature in the room.");
        System.out.println("  look <item> - Look at an item in the room.");
        System.out.println("  search <object> - Search an object in the room to find hidden items.");
        System.out.println("  open <object> - Open a locked object if you have the required item.");
        System.out.println("  inventory - Show your inventory.");
        System.out.println("  score - Display your current score.");
        System.out.println("  map - Show the map.");
        System.out.println("  help - Show this help message.");
        System.out.println("  quit - Quit the game.");
    }


    
    
    
    

    
}