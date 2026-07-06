package ie.spectre.game;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

public class GhostNPC { // Ghost NPC that will chase the player
	
    int x; // Current horizontal position of the ghost on the screen
    int y; // Current vertical position of the ghost on the screen
    int speed = 2; // Speed of the ghost
    
    BufferedImage[] frontFrames; // moving down
    BufferedImage[] backFrames;  // moving up
    BufferedImage[] currentFrames;   // Active animation frames
    
    int frameIndex = 0;       // Current frame
    int frameCounter = 0;     // Controls speed of animation
    
    int floatOffset = 0; // Controls how much the ghost moves up/down (floating effect)
    int floatDirection = 1; // Direction of floating (1 = down and -1 = up)

    public GhostNPC(int startX, int startY) { // Constructor that sets the starting position of the ghost
        x = startX; // Initial X position
        y = startY; // Initial Y position
       
    }
    
    public void loadImages() { 
        try {
            frontFrames = new BufferedImage[4]; // 4 front frames
            backFrames = new BufferedImage[4];  // 4 back frames

            frontFrames[0] = ImageIO.read(getClass().getResource("/ghostNPC_img/easy/ghost1.png"));
            frontFrames[1] = ImageIO.read(getClass().getResource("/ghostNPC_img/easy/ghost2.png"));
            frontFrames[2] = ImageIO.read(getClass().getResource("/ghostNPC_img/easy/ghost3.png"));
            frontFrames[3] = ImageIO.read(getClass().getResource("/ghostNPC_img/easy/ghost4.png"));
            
            backFrames[0] = ImageIO.read(getClass().getResource("/ghostNPC_img/easy/ghost5.png"));
            backFrames[1] = ImageIO.read(getClass().getResource("/ghostNPC_img/easy/ghost6.png"));
            backFrames[2] = ImageIO.read(getClass().getResource("/ghostNPC_img/easy/ghost7.png"));
            backFrames[3] = ImageIO.read(getClass().getResource("/ghostNPC_img/easy/ghost8.png"));

            currentFrames = frontFrames; // Default animation when game starts
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // The ghost compares its position with the player’s position. If the player is to the left/right, the ghost moves left/right, same vertically.
    // The ghost continuously moving toward the player’s position
    // The ghost reduces the distance between itself and the player in both axes
    public void chase(Player player) { // Method that makes the ghost move toward the player's position

        int dx = player.x - x; // Difference in X between player and ghost (horizontal distance)
        int dy = player.y - y; // Difference in Y between player and ghost (vertical distance)

        // Decide whether to move more vertically or horizontally
        if (Math.abs(dy) > Math.abs(dx)) { // If vertical distance is greater → move up/down

            if (dy > 0) { // If player is below the ghost
                y += speed; // Move ghost downward

                // Change animation to FRONT (ghost facing down)
                if (currentFrames != frontFrames) { // Only change if not already using front frames
                    currentFrames = frontFrames; // Set front animation
                    frameIndex = 0; // Reset animation so it starts from first frame
                }

            } else { // If player is above the ghost
                y -= speed; // Move ghost upward

                // Change animation to BACK (ghost facing up)
                if (currentFrames != backFrames) { // Only change if not already using back frames
                    currentFrames = backFrames; // Set back animation
                    frameIndex = 0; // Reset animation
                }
            }

        } else { // If horizontal distance is greater → move left/right

            if (dx > 0) { // If player is to the right
                x += speed; // Move ghost to the right
            } else { // If player is to the left
                x -= speed; // Move ghost to the left
            }
        }

        // Floating effect, increasing/decreasing floating offset
        floatOffset += floatDirection; 
        
        if (floatOffset >= 5 || floatOffset <= -5) { // Change direction when reaching limits
            floatDirection *= -1; // Reverse direction
        }
        
        y += floatDirection * 2; // Apply floating movement 

        frameCounter++; // Animation control

        if (frameCounter > 10 && currentFrames != null) { // lower = faster animation
            frameIndex = (frameIndex + 1) % currentFrames.length;
            frameCounter = 0;
        }
    }

}
