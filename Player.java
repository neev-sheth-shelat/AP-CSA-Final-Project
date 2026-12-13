import java.util.ArrayList;

public class Player {
    int r; // row position on the grid
    int c; // column position on the grid
    int score;
    int health;
    ArrayList<String> inventory;

    public Player(int startRow, int startCol) {
        r = startRow;
        c = startCol;
        score = 0;
        health = 3;
        inventory = new ArrayList<String>();
    }
    
   
    public void moveUp()
    {
        r--;
    }

    public void moveDown(){
        r++;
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
}