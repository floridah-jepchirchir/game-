package ie.spectre.game;
import javax.swing.*;//This import is used to create a GUI window and panel.
import java.awt.*;//This import is used for drawing graphics.
import java.awt.event.*;//This import is used to detect keyboard input.
import java.util.ArrayList;//This import has been used  to store multiple obstacles.
import java.io.File;//This import is used to access file system.
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
/*To help with locating obstacles coordinate
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;*/

public class House extends JPanel{
	
	//Following are the objects from other classes.
    Player player1 = new Player(330, 520); // Player 1 (WASD)
    Player player2 = new Player(350, 520); // Player 2 (Arrow keys)

    KeyHandler keyH = new KeyHandler(); // Handles ALL keyboard input

    ArrayList<Obstacle> obstacles = new ArrayList<>(); // Stores all walls/objects
    ArrayList<GhostNPC> ghosts = new ArrayList<>(); // Stores all ghosts
    boolean levelPressed = false;

    int startX, startY, endX, endY;
    boolean drawing = false; //For drawing obstacles
    
    private Image background; // House image
    private BufferedImage[][] upFrames = new BufferedImage[2][];
    private BufferedImage[][] downFrames = new BufferedImage[2][];
    private BufferedImage[][] leftFrames = new BufferedImage[2][];
    private BufferedImage[][] rightFrames = new BufferedImage[2][];
    private int[] frameIndex = {0, 0};
    private int[] animationCounter = {0, 0};
    private int[] horizontalDirection = {0, 0};
    private boolean[] facingUp = {false, false};
    
    public House() { //Constructor
    	
    	setPreferredSize(new Dimension(800, 600));//This code sets the screen size.
        setFocusable(true);//This code allows keyboard input.
        addKeyListener(keyH);//This code links KeyHandler.java class to this panel.
        // Mouse position tracker
        /*addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                startX = e.getX();
                startY = e.getY();
                drawing = true;
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                endX = e.getX();
                endY = e.getY();
                //calculation
                int x = Math.min(startX, endX);
                int y = Math.min(startY, endY);
                int width = Math.abs(endX - startX);
                int height = Math.abs(endY - startY);

             // ADD obstacle
                obstacles.add(new Obstacle(x, y, width, height));

                // PRINT values
                System.out.println("Obstacle: " + x + ", " + y + ", " + width + ", " + height);

                drawing = false;
                repaint();
            }
        });*/
        
        //Following codes are responsible for loading the house image.
        try {
        	background = new ImageIcon(getClass().getResource("/Maps/house.png")).getImage();;
	    } catch (Exception e) {
	        e.printStackTrace();
	    }

        loadSelectedCharacterSprites();
        
        //Set obstacles to add collision effect when players hit objects
        //Surrounding wall obstacles
        obstacles.add(new Obstacle(0, 0, 20, 599));
        obstacles.add(new Obstacle(0, 0, 799, 55));
        obstacles.add(new Obstacle(788, 4, 20, 599));
        obstacles.add(new Obstacle(0, 587, 800, 13));
        obstacles.add(new Obstacle(175, 560, 154, 30));
        obstacles.add(new Obstacle(16, 560, 58, 24));
        obstacles.add(new Obstacle(62, 561, 13, 30));
        obstacles.add(new Obstacle(74, 563, 21, 20));
        obstacles.add(new Obstacle(94, 564, 2, 21));
        obstacles.add(new Obstacle(19, 231, 123, 2));
        obstacles.add(new Obstacle(22, 191, 118, 36));
        obstacles.add(new Obstacle(21, 190, 119, 1));
        obstacles.add(new Obstacle(203, 190, 129, 2));
        obstacles.add(new Obstacle(202, 228, 123, 1));
        obstacles.add(new Obstacle(325, 191, 2, 38));
        obstacles.add(new Obstacle(199, 230, 124, 3));
        obstacles.add(new Obstacle(336, 80, 19, 3));
        obstacles.add(new Obstacle(335, 82, 22, 3));
        obstacles.add(new Obstacle(504, 56, 27, 12));
        obstacles.add(new Obstacle(531, 57, 4, 11));
        obstacles.add(new Obstacle(523, 173, 265, 23));
        obstacles.add(new Obstacle(522, 434, 265, 15));
        obstacles.add(new Obstacle(334, 54, 22, 24));
        obstacles.add(new Obstacle(355, 55, 5, 29));
        obstacles.add(new Obstacle(524, 127, 10, 41));
        obstacles.add(new Obstacle(524, 168, 10, 4));
        obstacles.add(new Obstacle(505, 126, 19, 91));
        obstacles.add(new Obstacle(489, 216, 34, 77));
        obstacles.add(new Obstacle(488, 343, 38, 103));
        obstacles.add(new Obstacle(361, 436, 162, 14));
        obstacles.add(new Obstacle(323, 381, 40, 69));
        obstacles.add(new Obstacle(334, 132, 23, 84));
        obstacles.add(new Obstacle(199, 190, 5, 42));
        obstacles.add(new Obstacle(323, 188, 30, 143));
        obstacles.add(new Obstacle(353, 216, 138, 10));
        obstacles.add(new Obstacle(352, 224, 11, 106));
        
        //Living room
        obstacles.add(new Obstacle(67, 318, 87, 30)); //Television
        obstacles.add(new Obstacle(59, 348, 100, 24)); //TV stand
        obstacles.add(new Obstacle(347, 452, 61, 47)); //Fireplace
        //Bookcase
        obstacles.add(new Obstacle(227, 236, 97, 76));
        obstacles.add(new Obstacle(297, 313, 9, 4));
        obstacles.add(new Obstacle(234, 312,4, 2));
        obstacles.add(new Obstacle(239, 312, 4, 3));
        obstacles.add(new Obstacle(232, 312, 4, 4));
        //Coat hanger
        obstacles.add(new Obstacle(45, 550, 22, 14));
        obstacles.add(new Obstacle(54, 476, 3, 70));
        obstacles.add(new Obstacle(45, 481, 6, 35));
        //Chair and coffee table
        obstacles.add(new Obstacle(107, 389, 46, 38));
        obstacles.add(new Obstacle(153, 390, 6, 35));
        obstacles.add(new Obstacle(65, 407, 50, 30));
        obstacles.add(new Obstacle(82, 400, 21, 7));
        
        obstacles.add(new Obstacle(210, 467, 15, 87));//Plant
        
        //Kitchen 
        obstacles.add(new Obstacle(739, 477, 23, 32)); //Machine washing
        obstacles.add(new Obstacle(766, 495, 13, 15));//Laundry basket
        obstacles.add(new Obstacle(642, 451, 24, 58));//Fridge
        obstacles.add(new Obstacle(692, 552, 18, 30)); //Trash bin
        //Stove
        obstacles.add(new Obstacle(575, 452, 43, 24));
        obstacles.add(new Obstacle(569, 479, 58, 27));
        //Dining table
        obstacles.add(new Obstacle(471, 513, 54, 59));
        obstacles.add(new Obstacle(450, 536, 20, 17));
        obstacles.add(new Obstacle(527, 534, 19, 18));
        obstacles.add(new Obstacle(524, 548, 4, 6));
        
        //Bathroom 1
        obstacles.add(new Obstacle(359, 225, 130, 68)); //Wall
        obstacles.add(new Obstacle(363, 295, 32, 2)); //Remaining sink
        obstacles.add(new Obstacle(415, 343, 28, 29)); //Laundry basket
        //Toilet
        obstacles.add(new Obstacle(447, 404, 41, 20));
        obstacles.add(new Obstacle(473, 388, 14, 46));
        
        //Bedroom 1
        obstacles.add(new Obstacle(524, 196, 261, 73)); //Wall
        obstacles.add(new Obstacle(720, 270, 53, 27)); //Vanity desk
        //Chair and table
        obstacles.add(new Obstacle(739, 375, 40, 57));
        obstacles.add(new Obstacle(735, 384, 3, 21));
        //Workspace
        obstacles.add(new Obstacle(545, 400, 58, 32));
        obstacles.add(new Obstacle(549, 376, 55, 59));
        obstacles.add(new Obstacle(551, 357, 13, 19));
        
        //Bedroom 2
        obstacles.add(new Obstacle(19, 15, 314, 67)); //Wall
        obstacles.add(new Obstacle(19, 133, 60, 52)); //Workspace
        //Bed
        obstacles.add(new Obstacle(108, 80, 79, 31)); 
        obstacles.add(new Obstacle(102, 89, 3, 29));
        obstacles.add(new Obstacle(184, 104, 4, 14));
        //Cot
        obstacles.add(new Obstacle(264, 133, 71, 56));
        obstacles.add(new Obstacle(255, 148, 75, 41));
        
        //Bathroom 2
        obstacles.add(new Obstacle(357, 54, 90, 24)); //Bathtub
        obstacles.add(new Obstacle(435, 111, 17, 27)); // Laundry basket
        //Toilet
        obstacles.add(new Obstacle(457, 190, 46, 22));
        obstacles.add(new Obstacle(475, 162, 26, 53));
        obstacles.add(new Obstacle(463, 187, 12, 2));
        //Sink
        obstacles.add(new Obstacle(362, 173, 49, 40));
        obstacles.add(new Obstacle(385, 146, 23, 65));
        
        //Bedroom 3
        obstacles.add(new Obstacle(533, 52, 254, 10)); //Wall
        obstacles.add(new Obstacle(593, 59, 26, 9)); //Vanity desk
        obstacles.add(new Obstacle(631, 103, 28, 26)); //Pet bed
        //Bed
        obstacles.add(new Obstacle(641, 61, 78, 31));
        obstacles.add(new Obstacle(628, 72, 89, 20));
        //Closet
        obstacles.add(new Obstacle(734, 18, 4, 48));
        obstacles.add(new Obstacle(759, 15, 6, 52));
        //Workspace
        obstacles.add(new Obstacle(735, 114, 52, 62));
        obstacles.add(new Obstacle(728, 123, 60, 49));
        
  
        GhostNPC g = new GhostNPC(
    (int)(Math.random() * 700),
    (int)(Math.random() * 500)
);
g.loadImages();
g.speed = GameSettings.ghostSpeed;
ghosts.add(g);

        	    g.speed = GameSettings.ghostSpeed; // 🔴 APPLY SPEED

        	    ghosts.add(g);
        }
        //Game looping
        //Run code continuously
        new Thread(() -> {
            while (true) { 
                updateGame();
                repaint();
                try {
                    Thread.sleep(25);
                } catch ( InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                            RenderingHints.VALUE_INTERPOLATION_BILINEAR);

        g2.drawImage(background, 0, 0, this);
        
        /*
        // draw existing obstacles
        g.setColor(Color.RED);
        for (Obstacle o : obstacles) {
            g.drawRect(o.x, o.y, o.width, o.height);
        }

        // draw preview while dragging
        if (drawing) {
            g.setColor(Color.YELLOW);
            g.drawRect(startX, startY, endX - startX, endY - startY);
        }*/
        
        //Player 1 drawing
        if(keyH.player1Ghost) {
        	g.setColor(Color.RED); // Red coloured as Ghost
        } else {
        	g.setColor(Color.BLUE); //Blue coloured as Human
        }
        drawSelectedCharacter(g2, player1, 0);
        drawPlayerLabel(g2, player1, GameSettings.getPlayerCharacterLabel(1));
        
        //Player 2 drawing
        if(keyH.player2Ghost) {
        	g.setColor(Color.RED); // Red coloured as Ghost
        } else {
        	g.setColor(Color.GREEN); //Green coloured as Human
        }
        drawSelectedCharacter(g2, player2, 1);
        drawPlayerLabel(g2, player2, GameSettings.getPlayerCharacterLabel(2));
        
        for (GhostNPC ghost : ghosts) { // Draw ghost
        	if (ghost.currentFrames != null && ghost.currentFrames[ghost.frameIndex] != null) {
                g.drawImage(ghost.currentFrames[ghost.frameIndex], // Current animation frame
                    ghost.x,ghost.y,40,60,null);// Draws animated ghost image at ghost position
            } else {
                g.setColor(Color.WHITE);
                g.fillOval(ghost.x, ghost.y, 20, 20);
            }
        }
    }


    //Method to update game logic
    public void updateGame(){
        //Moving player using keyHandler input
        movePlayer(player1, keyH.p1Up, keyH.p1Down, keyH.p1Left, keyH.p1Right);
        movePlayer(player2, keyH.p2Up, keyH.p2Down, keyH.p2Left, keyH.p2Right);
        updatePlayerAnimation(0, keyH.p1Up, keyH.p1Down, keyH.p1Left, keyH.p1Right);
        updatePlayerAnimation(1, keyH.p2Up, keyH.p2Down, keyH.p2Left, keyH.p2Right);
        
      //<--Conversion System-->
        double distance = Math.hypot(player1.x - player2.x, player1.y - player2.y);//This is the distance between the players.
        //Following are the codes for the situation where Player-1 is a ghost and presses C -> Convert Player-2
        if(keyH.player1Ghost && keyH.p1Convert && distance < 25){
            keyH.player2Ghost = true;
            System.out.println("Player 2 converted into ghost!");
        }
        
        for (GhostNPC ghost : ghosts) { // Ghost AI (chase nearest player)

            double dist1 = Math.hypot(player1.x - ghost.x, player1.y - ghost.y);
            double dist2 = Math.hypot(player2.x - ghost.x, player2.y - ghost.y);

            if (dist1 < dist2) {
                ghost.chase(player1);
            } else {
                ghost.chase(player2);
            }
        }
        
        if (keyH.p1Convert && !levelPressed) { // Key to test level up (temporally)
            GameSettings.increaseLevel();
            resetGhosts();
            levelPressed = true;
        }

        if (!keyH.p1Convert) {
            levelPressed = false;
        }

    }
    
    //Method to move player (including collision)
    public void movePlayer(Player p, boolean up, boolean down, boolean left, boolean right) {
    	 int nextX = p.x;
         int nextY = p.y;
         //Following are the codes for movement logic.
         if(up) nextY -= p.speed;
         if(down) nextY += p.speed;
         if(left) nextX -= p.speed;
         if(right) nextX += p.speed;
         
         //Check future collision
         Rectangle future = new Rectangle(nextX, nextY, 20,20);
         boolean collision = false;
         // Following codes make the player move only if no collision happened.
         for(Obstacle o : obstacles){
             if(future.intersects(o.hitbox)){
                 collision = true;
                 break;
             }
         }

         if(!collision){
             p.x = nextX;
             p.y = nextY;
         }

    }
    
    public void resetGhosts() { // Method to update difficulty

        ghosts.clear();
GhostNPC g = new GhostNPC(
    (int)(Math.random() * 700),
    (int)(Math.random() * 500)
);
g.loadImages();
g.speed = GameSettings.ghostSpeed;
ghosts.add(g);
                (int)(Math.random() * 500)
            );

            g.speed = GameSettings.ghostSpeed;

            ghosts.add(g);
        }
    }

    private void loadSelectedCharacterSprites() {
        upFrames[0] = loadCharacterFrames(GameSettings.getUpFramePaths(GameSettings.player1Character));
        downFrames[0] = loadCharacterFrames(GameSettings.getDownFramePaths(GameSettings.player1Character));
        leftFrames[0] = loadCharacterFrames(GameSettings.getLeftFramePaths(GameSettings.player1Character));
        rightFrames[0] = loadCharacterFrames(GameSettings.getRightFramePaths(GameSettings.player1Character));

        upFrames[1] = loadCharacterFrames(GameSettings.getUpFramePaths(GameSettings.player2Character));
        downFrames[1] = loadCharacterFrames(GameSettings.getDownFramePaths(GameSettings.player2Character));
        leftFrames[1] = loadCharacterFrames(GameSettings.getLeftFramePaths(GameSettings.player2Character));
        rightFrames[1] = loadCharacterFrames(GameSettings.getRightFramePaths(GameSettings.player2Character));
    }

    private BufferedImage[] loadCharacterFrames(String[] paths) {
        BufferedImage[] frames = new BufferedImage[paths.length];
        for (int i = 0; i < paths.length; i++) {
            try {
                frames[i] = ImageIO.read(getClass().getResource(paths[i]));
            } catch (Exception e) {
                frames[i] = null;
            }
        }
        return frames;
    }

    private void updatePlayerAnimation(int playerIndex, boolean up, boolean down, boolean left, boolean right) {
        boolean moving = up || down || left || right;

        if (up && !down) {
            facingUp[playerIndex] = true;
            horizontalDirection[playerIndex] = 0;
        } else if (down && !up) {
            facingUp[playerIndex] = false;
            horizontalDirection[playerIndex] = 0;
        } else if (left && !right) {
            horizontalDirection[playerIndex] = -1;
        } else if (right && !left) {
            horizontalDirection[playerIndex] = 1;
        }

        if (moving) {
            animationCounter[playerIndex]++;
            if (animationCounter[playerIndex] >= 6) {
                animationCounter[playerIndex] = 0;
                frameIndex[playerIndex] = (frameIndex[playerIndex] + 1) % downFrames[playerIndex].length;
            }
        } else {
            animationCounter[playerIndex] = 0;
            frameIndex[playerIndex] = 0;
        }
    }

    private BufferedImage getCurrentFrame(int playerIndex) {
        BufferedImage[] frames;
        if (horizontalDirection[playerIndex] < 0) {
            frames = leftFrames[playerIndex];
        } else if (horizontalDirection[playerIndex] > 0) {
            frames = rightFrames[playerIndex];
        } else if (facingUp[playerIndex]) {
            frames = upFrames[playerIndex];
        } else {
            frames = downFrames[playerIndex];
        }

        if (frames == null || frames.length == 0) {
            return null;
        }
        return frames[frameIndex[playerIndex] % frames.length];
    }

    private void drawSelectedCharacter(Graphics2D g2, Player player, int playerIndex) {
        BufferedImage currentFrame = getCurrentFrame(playerIndex);
        if (currentFrame != null) {
            g2.drawImage(currentFrame, player.x - 12, player.y - 24, 48, 48, null);
        } else {
            g2.fillOval(player.x, player.y, 20, 20);
        }
    }

    private void drawPlayerLabel(Graphics2D g2, Player player, String label) {
        FontMetrics metrics = g2.getFontMetrics();
        int labelX = player.x - 4;
        int labelY = Math.max(18, player.y - 8);
        int backgroundWidth = metrics.stringWidth(label) + 8;

        g2.setColor(new Color(0, 0, 0, 170));
        g2.fillRoundRect(labelX, labelY - metrics.getAscent(), backgroundWidth, metrics.getHeight(), 8, 8);
        g2.setColor(Color.WHITE);
        g2.drawString(label, labelX + 4, labelY);
    
    
    }

}
