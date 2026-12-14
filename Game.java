import java.util.Scanner;
import com.google.gson.Gson;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.File;

public class Game {
    public static void main(String[] args) {
        // Move the Scanner to the very top so we can use it for the load prompt
        Scanner scan = new Scanner(System.in); 
        Player p1 = null;
        File saveFile = new File("savegame.json");

        if (saveFile.exists()) {
            try (FileReader reader = new FileReader("savegame.json")) {
                Gson gson = new Gson();
                p1 = gson.fromJson(reader, Player.class);
                
                // 1. Check if the game is already over (0 lives or won)
                boolean hasEscape = false;
                // Safely check inventory array/list for "escape"
                if (p1.getInventory() != null) {
                    for (Object item : p1.getInventory()) {
                        if (item != null && item.toString().equalsIgnoreCase("escape")) {
                            hasEscape = true;
                        }
                    }
                }

                // If dead, OR has escape, OR reached the 3-coin win condition
                if (p1.getHealth() <= 0 || hasEscape || p1.getScore() >= 3) {
                    System.out.println("Previous save shows a completed game (Won or 0 lives).");
                    System.out.println("Automatically generating a brand new game!");
                    p1 = new Player(0, 0);
                } else {
                    // 2. Give the user the choice to load or start fresh
                    System.out.print("Saved game found! Do you want to resume your progress? (y/n): ");
                    String choice = scan.nextLine();
                    
                    if (choice.equalsIgnoreCase("y")) {
                        System.out.println("Game loaded successfully!");
                    } else {
                        System.out.println("Starting a brand new game!");
                        p1 = new Player(0, 0);
                    }
                }
            } catch (Exception e) {
                System.out.println("Error loading save file: " + e.getMessage());
                p1 = new Player(0, 0); // Fallback
            }
        } else {
            // 3. Default for first-time players
            System.out.println("No save file found. Starting a brand new game!");
            p1 = new Player(0, 0);
        }
        
       
        // Initialize a 5x5 board
        Tile[][] board = new Tile[5][5];

        // Fill the board with default Empty Tiles using a nested loop
        for(int r = 0; r < board.length; r++) {
            for(int c = 0; c < board[0].length; c++) {
                board[r][c] = new Tile("[ ]");
            }
        }

        // Place some items manually to test
        // Place the Escape tile at a fixed position
        board[4][4] = new Escape();

        // Randomly place 3 Coins
        int coinsPlaced = 0;
        while (coinsPlaced < 3) {
            int randR = (int)(Math.random() * board.length);
            int randC = (int)(Math.random() * board[0].length);
            
            // Ensure we don't spawn on the player (0,0), the escape (4,4), or overwrite an existing Coin
            if ((randR != 0 || randC != 0) && (randR != 4 || randC != 4) && !(board[randR][randC] instanceof Coin)) {
                board[randR][randC] = new Coin();
                coinsPlaced++;
            }
        }

        // Randomly place 3 Traps
        int trapsPlaced = 0;
        while (trapsPlaced < 6) {
            int randR = (int)(Math.random() * board.length);
            int randC = (int)(Math.random() * board[0].length);
            
            // Ensure we don't spawn on the player, escape, an existing Coin, or an existing Trap
            if ((randR != 0 || randC != 0) && (randR != 4 || randC != 4) && 
                !(board[randR][randC] instanceof Coin) && !(board[randR][randC] instanceof Trap)) {
                board[randR][randC] = new Trap();
                trapsPlaced++;
            }
        }
        //board[4][4] = new Escape(); // escape point

        //Scanner scan = new Scanner(System.in);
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

            int trapsNearby = 0;
            int pr = p1.getRow();
            int pc = p1.getCol();
            
            // Check Up, Down, Left, Right while preventing ArrayOutOfBounds errors
            if (pr > 0 && board[pr-1][pc] instanceof Trap) trapsNearby++;
            if (pr < board.length - 1 && board[pr+1][pc] instanceof Trap) trapsNearby++;
            if (pc > 0 && board[pr][pc-1] instanceof Trap) trapsNearby++;
            if (pc < board[0].length - 1 && board[pr][pc+1] instanceof Trap) trapsNearby++;
            
            System.out.println("Radar: " + trapsNearby + " traps adjacent to your position.");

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

            if (board[p1.getRow()][p1.getCol()] instanceof Trap) {
            board[p1.getRow()][p1.getCol()] = new Tile("[T]");
            }
            // If the player steps on a coin, remove it from the board
            if (board[p1.getRow()][p1.getCol()] instanceof Coin) {
                board[p1.getRow()][p1.getCol()] = new Tile("[ ]"); // Replaces the coin with an empty tile
            }

            // Check if they are standing on the Escape point
            if (board[p1.getRow()][p1.getCol()] instanceof Escape) {
                if (p1.getScore() >= 30) { // Assuming 3 coins total on the board for now
                    System.out.println("You collected all the coins and reached the exit! YOU WIN!");
                    p1.addToInventory("Escape");
                    break;
                } else {
                    System.out.println("The exit is locked! You must collect all coins first.");
                }
            }
        }

        p1.setScore(p1.getScore() + (10 * p1.getHealth())); // Final score calculation adds 10 for every health point remaining
        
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
