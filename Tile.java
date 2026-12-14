public class Tile {
    private String symbol; 
    
    public Tile(String symbol) {
        this.symbol = symbol;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    // Subclasses will override this method to do different things
    public void interact(Player p) {
        // A basic empty tile does nothing
    }
}
