import java.util.ArrayList;

public class Player {
    private int r; // row position on the grid
    private int c; // column position on the grid
    private int score;
    private int health;
    private ArrayList<String> inventory;

    public Player(int startRow, int startCol) {
        r = startRow;
        c = startCol;
        score = 0;
        health = 2;
        inventory = new ArrayList<String>();
    }
    
   public int getRow() {
        return r;
    }

    public int getCol(){
        return c;
    }
    public void moveUp()
    {
        r--;
    }

    public void moveDown(){
        r++;
    }

    public void moveLeft()
    {
        c--;
    }

    public void moveRight(){
        c++;
    }

    public void printStats(){
        System.out.println("Score: " + score + "\n" + "Health: " + health);
    } 

    public int getScore(){
        return score;
    }

    public void setScore(int score){
        this.score = score;
    }

    public int getHealth(){
        return health;
    }

    public void setHealth(int health){
        this.health = health;
    }

    public void addToInventory(String item){
        inventory.add(item);
    }

    public ArrayList<String> getInventory(){
        return inventory;
    }
}