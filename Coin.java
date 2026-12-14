public class Coin extends Tile {
    
    public Coin() {
        super("[C]"); // Sets the symbol for the board to [C]
    }

    @Override
    public void interact(Player p) {
        p.setScore(p.getScore() + 10); 
        p.addToInventory("Coin");

        System.out.println("You found a coin!");
        
        // Changes the symbol to empty so the player can't collect it twice
        this.setSymbol("[ ]"); 
    }
}