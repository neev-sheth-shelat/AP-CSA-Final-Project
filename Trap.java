public class Trap extends Tile{
    public Trap() {
        super("[T]"); // Sets the symbol for the board to [T]
    }

     @Override
    public void interact(Player p) {
        p.setHealth(p.getHealth() - 10); 
        p.addToInventory("Trap");

        System.out.println("You triggered a trap!");
        
        // Changes the symbol to empty so the player can't trigger it twice
        this.setSymbol("[ ]"); 
    }




}
