package ie.spectre.game;
import javax.swing.*;//This import is used to create a GUI window and panel.
import java.awt.*;//This import is used for drawing graphics.
import java.awt.event.*;//This import is used to detect keyboard input.
import java.util.ArrayList;//This import has been used  to store multiple obstacles.
import java.io.File;//This import is used to access file system.
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

public class AbandonedHosp extends JPanel{
	
	//Following are the objects from other classes.
    Player player1 = new Player(330, 520); // Player 1 (WASD)
    Player player2 = new Player(350, 520); // Player 2 (Arrow keys)

    KeyHandler keyH = new KeyHandler(); // Handles ALL keyboard input

    ArrayList<Obstacle> obstacles = new ArrayList<>(); // Stores all walls/objects
    ArrayList<GhostNPC> ghosts = new ArrayList<>(); // Stores all ghosts
    boolean levelPressed = false;
    
    //For drawing obstacles
    int startX, startY, endX, endY;
    boolean drawing = false; 
    
    private Image background; // Abandoned hospital image
    private BufferedImage[][] upFrames = new BufferedImage[2][];
    private BufferedImage[][] downFrames = new BufferedImage[2][];
    private BufferedImage[][] leftFrames = new BufferedImage[2][];
    private BufferedImage[][] rightFrames = new BufferedImage[2][];
    private int[] frameIndex = {0, 0};
    private int[] animationCounter = {0, 0};
    private int[] horizontalDirection = {0, 0};
    private boolean[] facingUp = {false, false};
    
    public AbandonedHosp() { //Constructor
    	
    	setPreferredSize(new Dimension(800, 600));//This code sets the screen size.
        setFocusable(true);//This code allows keyboard input.
        addKeyListener(keyH);//This code links KeyHandler.java class to this panel.
        
        // Mouse position tracker
        addMouseListener(new MouseAdapter() {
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
        });
        
        //Following codes are responsible for loading the hospital image.
        try {
        	background = new ImageIcon(getClass().getResource("/Maps/abandonedhosp.png")).getImage();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }

        loadSelectedCharacterSprites();
        
        //Set obstacles to add collision effect when players hit objects
        //Surrounding wall obstacles
        obstacles.add(new Obstacle(0, 0, 800, 1));
        obstacles.add(new Obstacle(0, 0, 1, 600));
        obstacles.add(new Obstacle(797, 1, 2, 209));
        obstacles.add(new Obstacle(608, 211, 191, 3));
        obstacles.add(new Obstacle(593, 360, 205, 3));
        obstacles.add(new Obstacle(795, 361, 3, 235));
        obstacles.add(new Obstacle(1, 596, 795, 3));
        obstacles.add(new Obstacle(797, 214, 2, 146)); //Exit
        
        //Waiting space
        //Chair
        obstacles.add(new Obstacle(609, 0, 190, 26));
        obstacles.add(new Obstacle(610, 187, 189, 26));
        //Saline bag
        obstacles.add(new Obstacle(594, 148, 2, 14));
        obstacles.add(new Obstacle(590, 156, 7, 7));
        obstacles.add(new Obstacle(597, 148, 3, 7));
        
        //Bathroom
        obstacles.add(new Obstacle(556, 412, 3, 126));//Wall
        obstacles.add(new Obstacle(777, 362, 20, 26)); //Trash bin
        //Cubicle partitions
        obstacles.add(new Obstacle(619, 437, 122, 2));
        obstacles.add(new Obstacle(608, 537, 125, 1));
        obstacles.add(new Obstacle(683, 438, 1, 99));
        obstacles.add(new Obstacle(620, 488, 114, 3));
        //Sinks
        obstacles.add(new Obstacle(595, 365, 34, 22));
        obstacles.add(new Obstacle(765, 576, 34, 20));
        //Toilets
        obstacles.add(new Obstacle(627, 456, 24, 11));
        obstacles.add(new Obstacle(651, 449, 9, 26));
        obstacles.add(new Obstacle(659, 499, 10, 25));
        obstacles.add(new Obstacle(636, 506, 23, 12));
        obstacles.add(new Obstacle(691, 454, 10, 25));
        obstacles.add(new Obstacle(701, 460, 20, 13));
        obstacles.add(new Obstacle(692, 500, 9, 28));
        obstacles.add(new Obstacle(701, 507, 22, 13));
        
        //Surgery room
        obstacles.add(new Obstacle(0, 436, 63, 5)); //Surgery lamp
        obstacles.add(new Obstacle(237,381, 16, 23)); //Small grey trolley
        //Surgery bed
        obstacles.add(new Obstacle(15, 492, 104, 20));
        obstacles.add(new Obstacle(53, 513, 18, 15));
        obstacles.add(new Obstacle(43, 524, 37, 8));
        //Monitor
        obstacles.add(new Obstacle(314, 342, 21, 66));
        obstacles.add(new Obstacle(304, 368, 7, 32));
        obstacles.add(new Obstacle(309, 362, 5, 6));
        //Big grey trolley
        obstacles.add(new Obstacle(248, 352, 36, 23));
        obstacles.add(new Obstacle(247, 373, 29, 10));
        //Small trolley 2
        obstacles.add(new Obstacle(251, 407, 18, 12));
        obstacles.add(new Obstacle(256, 420, 6, 5));
        obstacles.add(new Obstacle(262, 400, 15, 12));
        //Wall
        obstacles.add(new Obstacle(60, 336, 298, 4));
        obstacles.add(new Obstacle(358, 337, 1, 179));
        //Medical Equipment
        obstacles.add(new Obstacle(227, 507, 11, 70));
        obstacles.add(new Obstacle(237, 512, 11, 72));
        obstacles.add(new Obstacle(247,522, 7, 45));
        obstacles.add(new Obstacle(255, 527, 12, 17));
        obstacles.add(new Obstacle(227, 578, 9, 7));
        //Syringe
        obstacles.add(new Obstacle(99, 535, 8, 8));
        obstacles.add(new Obstacle(105, 529, 6, 6));
        obstacles.add(new Obstacle(111, 527, 4, 5));
        
        //Reception
        obstacles.add(new Obstacle(417, 10, 30, 19)); //Chair
        //Counter
        obstacles.add(new Obstacle(347, 0, 53, 28));
        obstacles.add(new Obstacle(361, 29, 48, 22));
        obstacles.add(new Obstacle(375, 53, 122, 15));
        obstacles.add(new Obstacle(389, 68, 86, 12));
        obstacles.add(new Obstacle(410, 79, 55, 7));
        obstacles.add(new Obstacle(478, 0, 31, 52));
        obstacles.add(new Obstacle(509, 1, 18, 13));
        obstacles.add(new Obstacle(510, 14, 13, 13));
        obstacles.add(new Obstacle(509, 44, 4, 2));
        obstacles.add(new Obstacle(511, 34, 4, 7));
        obstacles.add(new Obstacle(510, 27, 9, 7));
        
        //Bed space
        //Middle beds
        obstacles.add(new Obstacle(143, 103, 21, 91));
        obstacles.add(new Obstacle(165, 124, 18, 49));
        obstacles.add(new Obstacle(183, 124, 12, 39));
        obstacles.add(new Obstacle(163, 172, 8, 19));
        obstacles.add(new Obstacle(131, 124, 41, 65));
        obstacles.add(new Obstacle(114, 143, 20, 17));
        obstacles.add(new Obstacle(145, 93, 19, 9));
        obstacles.add(new Obstacle(195, 133, 8,4));
        obstacles.add(new Obstacle(123, 161, 8, 7));
        obstacles.add(new Obstacle(155, 192, 8, 8));
        obstacles.add(new Obstacle(123, 131, 6, 10));       
        //Upper right bed
        obstacles.add(new Obstacle(231, 2, 39, 56));
        obstacles.add(new Obstacle(272, 23, 38, 25));
        obstacles.add(new Obstacle(220, 29, 9, 7));
        obstacles.add(new Obstacle(262, 53, 9, 8));
        obstacles.add(new Obstacle(271, 48, 6, 8));
        //Lower left bed
        obstacles.add(new Obstacle(22, 200, 17, 38));
        obstacles.add(new Obstacle(27, 232, 70, 10));
        obstacles.add(new Obstacle(39, 198, 22, 31));
        obstacles.add(new Obstacle(36, 187, 7, 13));
        obstacles.add(new Obstacle(61, 205, 18, 27));
        obstacles.add(new Obstacle(72, 200, 7, 30));
        obstacles.add(new Obstacle(63, 240, 32, 12));
        obstacles.add(new Obstacle(76, 252, 18, 5));
        obstacles.add(new Obstacle(94, 246, 5, 4));
        obstacles.add(new Obstacle(35, 243, 23, 2));
        //Upper left bed
        obstacles.add(new Obstacle(1, 19, 34, 70));
        obstacles.add(new Obstacle(35, 38, 15, 50));
        obstacles.add(new Obstacle(50, 48, 3, 36));
        obstacles.add(new Obstacle(52, 68, 10, 13));
        obstacles.add(new Obstacle(52, 51, 6, 13));
        obstacles.add(new Obstacle(58, 56, 5, 4));
        
        //Hallways
        //Wheelchair 1
        obstacles.add(new Obstacle(711, 248, 8, 55));
        obstacles.add(new Obstacle(718, 251, 29, 62));
        obstacles.add(new Obstacle(733, 245, 15, 64));
        obstacles.add(new Obstacle(747, 260, 12, 45));
        obstacles.add(new Obstacle(757, 280, 6, 25));
        obstacles.add(new Obstacle(747, 306, 9, 2));
        //Wheelchair 2
        obstacles.add(new Obstacle(373, 161, 21, 61));
        obstacles.add(new Obstacle(359, 168, 13, 52));
        obstacles.add(new Obstacle(351, 188, 7, 30));
        obstacles.add(new Obstacle(394, 176, 9, 36));
        obstacles.add(new Obstacle(403, 178, 5, 26));
        obstacles.add(new Obstacle(375, 156, 6, 4));
        obstacles.add(new Obstacle(394, 157, 9, 6));
        //IV stands
        obstacles.add(new Obstacle(467, 264, 26, 5));
        obstacles.add(new Obstacle(477, 259, 21, 3));
        obstacles.add(new Obstacle(481, 263, 18, 12));
        obstacles.add(new Obstacle(483, 276, 17, 4));
        obstacles.add(new Obstacle(484, 279, 15, 13));
        obstacles.add(new Obstacle(488, 292, 11, 3));
        obstacles.add(new Obstacle(490, 295, 10, 5));
        obstacles.add(new Obstacle(492, 301, 12, 3));
        obstacles.add(new Obstacle(493, 305, 11, 3));
        obstacles.add(new Obstacle(495, 310, 12, 3));
        obstacles.add(new Obstacle(495, 313, 13, 6));
        obstacles.add(new Obstacle(497, 320, 11, 2));
        obstacles.add(new Obstacle(499, 323, 11, 5));
        obstacles.add(new Obstacle(499, 328, 14, 5));
        obstacles.add(new Obstacle(503, 333, 13, 8));
        obstacles.add(new Obstacle(504, 342, 12, 5));
        obstacles.add(new Obstacle(505, 348, 13, 3));
        obstacles.add(new Obstacle(507, 352, 12, 1));
        obstacles.add(new Obstacle(507, 354, 15, 4));
        obstacles.add(new Obstacle(495, 360, 12, 1));
        obstacles.add(new Obstacle(499, 354, 8, 3));
        //Walker
        obstacles.add(new Obstacle(363, 405, 15, 49));
        obstacles.add(new Obstacle(378, 416, 13, 6));
        obstacles.add(new Obstacle(391, 406, 15, 46));
        obstacles.add(new Obstacle(387, 424, 3, 33));
        //Monitor
        obstacles.add(new Obstacle(499, 532, 20, 53));
        obstacles.add(new Obstacle(489, 548, 10, 12));
        obstacles.add(new Obstacle(484, 554, 6, 6));
        obstacles.add(new Obstacle(493, 560, 4, 28));
        obstacles.add(new Obstacle(499, 583, 19, 13));

        
               for (int i = 0; i < GameSettings.ghostEnemies; i++) {
            GhostNPC g = new GhostNPC(
                (int)(Math.random() * 700),
                (int)(Math.random() * 500)
            );
            g.loadImages();
            g.speed = GameSettings.ghostSpeed;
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
        
        //Extra polish
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                            RenderingHints.VALUE_INTERPOLATION_BILINEAR);

        g2.drawImage(background, 0, 0, this);
        
        // draw existing obstacles
        g.setColor(Color.RED);
        for (Obstacle o : obstacles) {
            g.drawRect(o.x, o.y, o.width, o.height);
        }

        // draw preview while dragging
        if (drawing) {
            g.setColor(Color.YELLOW);
            g.drawRect(startX, startY, endX - startX, endY - startY);
        }
        
        //Player 1 drawing
        if(keyH.player1Ghost) {
        	g.setColor(Color.RED); // Red coloured as Ghost
        } else {
        	g.setColor(Color.BLUE); //Blue coloured as Human
        }
        drawSelectedCharacter(g2, player1, 0);
        drawPlayerLabel(g2, player1, GameSettings.getPlayerCharacterLabel(1));
        
        //Player 2 drawing
        //Player 1 drawing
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
        for (GhostNPC ghost : ghosts) {  // Ghost AI (chase nearest player)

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
         // Following codes make the player  move only if no collision happened.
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

        for (int i = 0; i < GameSettings.ghostEnemies; i++) {

            GhostNPC g = new GhostNPC(
                (int)(Math.random() * 700),
                (int)(Math.random() * 500)
            );
            g.loadImages();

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
