public class Tile {
    String symbol; 
    
    public Tile(String symbol) {
        this.symbol = symbol;
    }

    public String getSymbol() {
        return symbol;
    }

    // Subclasses will override this method to do different things
    public void interact(Player p) {
        // A basic empty tile does nothing
    }
}
