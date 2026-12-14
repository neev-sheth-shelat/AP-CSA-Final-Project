public class Trap extends Tile{
    public Trap() {
        super("[ ]"); // Sets the symbol for the board to [T]
    }

     @Override
    public void interact(Player p) {
        if (!isRevealed()) {
            System.out.println("BOOM! You stepped on a hidden trap! -1 Health.");
            p.setHealth(p.getHealth() - 1);
            System.out.println("Your health is now: " + p.getHealth());
            
            // set the symbol to [T] to indicate that the trap has been sprung
            this.setSymbol("[T]"); 
            
            setRevealed(true);
        } else {
            System.out.println("You safely walk past the sprung trap.");
        }
    }




}
