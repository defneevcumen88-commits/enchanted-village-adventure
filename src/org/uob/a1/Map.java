package org.uob.a1;

public class Map {

    private int width; // Width of the map
    private int height; // Height of the map
    private char[][] mapArray; // 2D array representing the map
    private final char EMPTY = '.'; // Character representing empty spaces on the map

    // Constructor to initialize the map with specified dimensions
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
        this.mapArray = new char[height][width]; // Initialize the 2D map array with given dimensions
        
        // Fill the map with empty spaces
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                mapArray[i][j] = EMPTY; // Set each position to EMPTY
            }
        }
    }

    // Method to place a room symbol at a specified position on the map
    public void placeRoom(Position pos, char symbol) {
        // Check if the position is within map boundaries
        if (pos.y >= 0 && pos.y < height && pos.x >= 0 && pos.x < width) {
            mapArray[pos.y][pos.x] = symbol; // Place the room symbol on the map
        }
    }

    // Method to generate a string representation of the map
    public String display() {
        StringBuilder mapDisplay = new StringBuilder();
        
        // Build the map row by row
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                mapDisplay.append(mapArray[i][j]); // Add each symbol to the map display
            }
            mapDisplay.append("\n"); // New line after each row
        }
        
        return mapDisplay.toString(); // Return the final map as a string
    }   
}
