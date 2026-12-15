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
                if (p1.getHealth() <= 0 || hasEscape || p1.getScore() >= 30) {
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

        // Place the Escape tile at a fixed position
        board[4][4] = new Escape();

       // Randomly place remaining uncollected Coins (3 total minus already collected)
        int coinsToPlace = 3 - (p1.getScore() / 10);
        int coinsPlaced = 0;
        while (coinsPlaced < coinsToPlace) {
            int randR = (int)(Math.random() * board.length);
            int randC = (int)(Math.random() * board[0].length);
            
            // Don't spawn on the player's current position, the escape (4,4), or an existing Coin
            if ((randR != p1.getRow() || randC != p1.getCol()) && (randR != 4 || randC != 4) && !(board[randR][randC] instanceof Coin)) {
                board[randR][randC] = new Coin();
                coinsPlaced++;
            }
        }

        // Randomly place 4 Traps
        int trapsPlaced = 0;
        while (trapsPlaced < 7) {
            int randR = (int)(Math.random() * board.length);
            int randC = (int)(Math.random() * board[0].length);
            
            // Don't spawn on the player's current position, escape, an existing Coin, or an existing Trap
            if ((randR != p1.getRow() || randC != p1.getCol()) && (randR != 4 || randC != 4) && 
                !(board[randR][randC] instanceof Coin) && !(board[randR][randC] instanceof Trap)) {
                board[randR][randC] = new Trap();
                trapsPlaced++;
            }
        }
   

     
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

           p1.printStats();

            int trapsNearby = 0;
            int pr = p1.getRow();
            int pc = p1.getCol();
            
            // Check Up, Down, Left, Right for unrevealed traps only
            if (pr > 0 && board[pr-1][pc] instanceof Trap && !board[pr-1][pc].isRevealed()) trapsNearby++;
            if (pr < board.length - 1 && board[pr+1][pc] instanceof Trap && !board[pr+1][pc].isRevealed()) trapsNearby++;
            if (pc > 0 && board[pr][pc-1] instanceof Trap && !board[pr][pc-1].isRevealed()) trapsNearby++;
            if (pc < board[0].length - 1 && board[pr][pc+1] instanceof Trap && !board[pr][pc+1].isRevealed()) trapsNearby++;
            
            System.out.println("Radar: " + trapsNearby + " traps adjacent to your position.");
            System.out.println("Move (w/a/s/d) or quit (q): ");
            String move = scan.nextLine();

            boolean moved = false;

            if (move.equals("q")) {
                playing = false;
            } else if (move.equals("d")) {
                if (p1.getCol() < board[0].length - 1) {
                    p1.moveRight();
                    moved = true;
                } else {
                    System.out.println("You can't move right!");
                }
            } else if (move.equals("a")) {
                if (p1.getCol() > 0) {
                    p1.moveLeft();
                    moved = true;
                } else {
                    System.out.println("You can't move left!");
                }
            } else if (move.equals("w")) {
                if (p1.getRow() > 0) {
                    p1.moveUp();
                    moved = true;
                } else {
                    System.out.println("You can't move up!");
                }
            } else if (move.equals("s")) {
                if (p1.getRow() < board.length - 1) {
                    p1.moveDown();
                    moved = true;
                } else {
                    System.out.println("You can't move down!");
                }
            } else {
                System.out.println("Invalid input! Use w, a, s, d, or q.");
            }

            // Trigger polymorphic tile interaction only when the player actually moves
            if (moved) {
                board[p1.getRow()][p1.getCol()].interact(p1);
                if (p1.getInventory().contains("Escape")) {
                    playing = false;
                }
            }
        }
        
        System.out.println("Game Over! Final Score: " + p1.getScore());
        
        System.out.println("Saving game...");
        Gson gson = new Gson();

        // We are saving the Player object (p1) to a file named savegame.json
        try (FileWriter writer = new FileWriter("savegame.json")) {
            gson.toJson(p1, writer);
            System.out.println("Game saved successfully to savegame.json!");
        } catch (Exception e) {
            System.out.println("Error saving game: " + e.getMessage());
        }

        scan.close();
    }
}

// javac -cp '.;gson-2.15.0.jar' Game.java
// java -cp '.;gson-2.15.0.jar' Game

