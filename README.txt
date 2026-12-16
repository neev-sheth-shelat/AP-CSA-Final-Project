MINES - AP CSA FINAL PROJECT

FILES
- Game.java (Main class - contains public static void main)
- Player.java (Tracks player coordinates, health, score, and inventory)
- Tile.java (Superclass for all grid spaces)
- Coin.java (Tile subclass; awards +10 points when collected)
- Trap.java (Tile subclass; deducts 1 health when stepped on)
- Escape.java (Tile subclass at (4, 4); unlocks at 30 points to win)
- gson-2.15.0.jar (Required Gson library for save/load persistence)

HOW TO COMPILE AND RUN
Keep all .java files and gson-2.15.0.jar in the same folder.

Windows (PowerShell / Command Prompt):
javac -cp ".;gson-2.15.0.jar" *.java
java -cp ".;gson-2.15.0.jar" Game

Mac / Linux (Terminal):
javac -cp ".:gson-2.15.0.jar" *.java
java -cp ".:gson-2.15.0.jar" Game

HOW TO PLAY
- Goal: Collect all 3 coins (30 points) while avoiding 7 hidden traps, then reach the exit [E] at (4, 4).
- Radar: Shows how many unrevealed traps are directly adjacent (up, down, left, right) to your position [X].
- Controls: w (up), a (left), s (down), d (right), q (quit and save).
- Save/Load: Progress saves automatically to savegame.json on exit. Enter y at launch to resume an unfinished game or n to start fresh.
