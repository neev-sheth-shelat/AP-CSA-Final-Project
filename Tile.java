public class Tile {
    private String symbol;  
    private boolean isRevealed; // New attribute to track if the tile has been revealed 
    
    public Tile(String symbol) {
        this.symbol = symbol;
        this.isRevealed = false;
    }

    public String getSymbol() {
        return symbol;
    }

    public boolean isRevealed() {
        return isRevealed;
    }

    public void setRevealed(boolean revealed) {
        isRevealed = revealed;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    // Subclasses will override this method to do different things
    public void interact(Player p) {
        // A basic empty tile does nothing
    }

    public boolean isActiveHazard() {
        return false;
    }
}
