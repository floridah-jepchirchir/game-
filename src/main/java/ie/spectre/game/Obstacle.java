package ie.spectre.game;
import java.awt.Rectangle;
//This class represents anything the player cannot walk through i.e. walls, graves, trees,etc.
public class Obstacle {
   public Rectangle hitbox;// This is a rectangle used for collision detection.
	public int x;
	public int y;
	public int width;
	public int height;
    public Obstacle(int x, int y, int width, int height) {
    	 this.x = x;
         this.y = y;
         this.width = width;
         this.height = height;
        hitbox = new Rectangle(x, y, width, height);//This code creates a rectangular boundary at given position and size.
    }
}
