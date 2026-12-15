public class Escape extends Tile {
    public Escape() {
        super("[E]"); // Sets the symbol for the board to [E]
    }

    @Override
    public void interact(Player p) {
        if (p.getScore() >= 30) {
            System.out.println("You collected all the coins and reached the exit! YOU WIN!");
            p.setScore(p.getScore() + (10 * p.getHealth())); // Bonus points awarded on escape
            p.addToInventory("Escape");
        } else {
            System.out.println("The exit is locked! You must collect all coins first.");
        }
    }
}