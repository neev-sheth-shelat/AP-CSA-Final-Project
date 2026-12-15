public class Coin extends Tile {
    
    public Coin() {
        super("[C]"); // Sets the symbol for the board to [C]
    }

    @Override
    public void interact(Player p) {
        if (!isRevealed()) {
            p.setScore(p.getScore() + 10); 
            p.addToInventory("Coin");
            System.out.println("You found a coin!");
            
            // Hide the symbol and mark as collected so it cannot be picked up twice
            this.setSymbol("[ ]"); 
            setRevealed(true);
        }
    }
}