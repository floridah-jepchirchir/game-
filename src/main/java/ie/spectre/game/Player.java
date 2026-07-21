package ie.spectre.game;

public class Player { // Player controlled by the user
    
	 public int x; // Horizontal position of the player on the screen
     public int y; // Vertical position of the player on the screen
     public int speed = 4; // Speed at which the player moves

    public Player(int startX, int startY) { // Constructor that sets the initial position of the player
        x = startX; // Starting X position of the player
        y = startY; // Starting Y position of the player
    }
   
    // The Player class stores position and movement speed. Each method updates the position depending on the direction. 
    // Movement is controlled by modifying the x and y coordinates
    public void moveUp() { // Moves the player upward on the screen
        y -= speed; // Decreases the Y position by the player's speed
    }

    public void moveDown() { // Moves the player downward on the screen
        y += speed; // Increases the Y position by the player's speed
    }

    public void moveLeft() { // Moves the player to the left
        x -= speed; // Decreases the X position by the player's speed
    }

    public void moveRight() { // Moves the player to the right
        x += speed; // Increases the X position by the player's speed
    }

}


