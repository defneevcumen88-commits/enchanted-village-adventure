package org.uob.a1;


public class Map {

    private int width;
    private int height;
    private char[][] mapArray;
    private final char EMPTY = '.'; 

    public Map(int width, int height) {
        this.width = width;
        this.height = height;
        this.mapArray = new char[height][width];
        
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                mapArray[i][j] = EMPTY;
            }
        }
    }

    public void placeRoom(Position pos, char symbol) {
        if (pos.y >= 0 && pos.y < height && pos.x >= 0 && pos.x < width) {
            mapArray[pos.y][pos.x] = symbol;
        }
    }

    public String display() {
        StringBuilder mapDisplay = new StringBuilder();
        
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                mapDisplay.append(mapArray[i][j]);
            }
            mapDisplay.append("\n"); 
        }
        
        return mapDisplay.toString();
    }   



}