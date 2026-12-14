import java.util.Scanner;
// import com.google.gson.Gson;
import com.google.gson.Gson;
import java.io.FileWriter;

public class Game {
    public static void main(String[] args) {
        Player p1 = new Player(0, 0);
        
        // Initialize a 5x5 board
        Tile[][] board = new Tile[5][5];

        // Fill the board with default Empty Tiles using a nested loop
        for(int r = 0; r < board.length; r++) {
            for(int c = 0; c < board[0].length; c++) {
                board[r][c] = new Tile("[ ]");
            }
        }

        // Place some items manually to test
        board[1][2] = new Coin();
        board[3][3] = new Trap(); // Uncomment once you build Trap.java

        Scanner scan = new Scanner(System.in);
        boolean playing = true;

        // The Main Game Loop
        while(playing && p1.getHealth() > 0) {
            
            // Print the board to the console and the player's current position is marked with an [X]
            for(int r = 0; r < board.length; r++) {
                for(int c = 0; c < board[0].length; c++) {
                    if(r == p1.getRow() && c == p1.getCol()) {
                        System.out.print("[X] ");
                    } else {
                        System.out.print(board[r][c].getSymbol() + " ");
                    }
                }
                System.out.println(); // Move to the next line after each row
            }

            System.out.println("Move (w/a/s/d) or quit (q): ");
            String move = scan.nextLine();

            if(move.equals("q")) {
                playing = false;
            } 
            else if (move.equals("d")) {
                // increase p1.c by 1, but make sure it doesn't go out of bounds
                if(p1.getCol() < board[0].length - 1){
                    p1.moveRight();
                } else {
                    System.out.println("You can't move right!");
                }
            }
            else if (move.equals("a")) {
                // decrease p1.c by 1, but make sure it doesn't go out of bounds
                if(p1.getCol() > 0){
                    p1.moveLeft();
                } else {
                    System.out.println("You can't move left!");
                }
            }
            else if (move.equals("w")) {
                // decrease p1.r by 1, but make sure it doesn't go out of bounds
                if(p1.getRow() > 0){
                    p1.moveUp();
                } else {
                    System.out.println("You can't move up!");
                }
            }
            else if (move.equals("s")) {
                // increase p1.r by 1, but make sure it doesn't go out of bounds
                if(p1.getRow() < board.length - 1){
                    p1.moveDown();
                } else {
                    System.out.println("You can't move down!");
                }
            }

            // Trigger the tile interaction where the player just landed 
            board[p1.getRow()][p1.getCol()].interact(p1);
        }
        
        System.out.println("Game Over! Final Score: " + p1.getScore());
        
        // TODO: Add Gson library code here to save the p1 object to a .json file.
        
        System.out.println("Saving game...");
        Gson gson = new Gson();

        // We are saving the Player object (p1) to a file named savegame.json
        try (FileWriter writer = new FileWriter("savegame.json")) {
            gson.toJson(p1, writer);
            System.out.println("Game saved successfully to savegame.json!");
        } catch (Exception e) {
            System.out.println("Error saving game: " + e.getMessage());
        }
    }
}

// javac -cp '.;gson-2.15.0.jar' Game.java
// java -cp '.;gson-2.15.0.jar' Game