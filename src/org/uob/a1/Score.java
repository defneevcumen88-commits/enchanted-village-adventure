package org.uob.a1;

public class Score {
    private int startingScore;  
    private int currentScore;     
    private int roomsVisited;  
    private int puzzlesSolved;   
    private final int PUZZLE_VALUE = 10; 

    // Constructor to initialize the starting score and counters
    public Score(int startingScore) {
        this.startingScore = startingScore;
        this.currentScore = startingScore;
        this.roomsVisited = 0;
        this.puzzlesSolved = 0;
    }

    public void visitRoom() {
        roomsVisited++;
    }

    public void solvePuzzle() {
        puzzlesSolved++;
    }

    public double getScore() {
        // Calculate score based on starting score, rooms visited, and puzzles solved
        currentScore = startingScore - roomsVisited + (puzzlesSolved * PUZZLE_VALUE);
        return currentScore;
    }   
        
}