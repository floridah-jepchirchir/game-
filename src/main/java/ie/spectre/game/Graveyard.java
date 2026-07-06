package ie.spectre.game;
import javax.swing.*;//This import is used to create a GUI window and panel.
import java.awt.*;//This import is used for drawing graphics.
import java.awt.event.*;//This import is used to detect keyboard input.
import java.awt.geom.Point2D;//This import is used to create a circular gradient for fog effect.
import java.awt.RadialGradientPaint;//This import has been used for fog and lighting effect.
import java.util.ArrayList;//This import has been used  to store multiple obstacles.
import java.awt.Image;//This import has been used to store and draw images.
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

public class Graveyard extends JPanel{
	
    //Following are the objects from other classes.
    Player player1 = new Player(330, 520); // Player 1 (WASD)
    Player player2 = new Player(350, 520); // Player 2 (Arrow keys)

    KeyHandler keyH = new KeyHandler(); // Handles ALL keyboard input

    ArrayList<Obstacle> obstacles = new ArrayList<>(); // Stores all walls/objects
    ArrayList<GhostNPC> ghosts = new ArrayList<>(); // Stores all ghosts
    boolean levelPressed = false;
    
    int startX, startY, endX, endY;
    boolean drawing = false; //For drawing obstacles

    Image background; // Graveyard image
    BufferedImage[][] upFrames = new BufferedImage[2][];
    BufferedImage[][] downFrames = new BufferedImage[2][];
    BufferedImage[][] leftFrames = new BufferedImage[2][];
    BufferedImage[][] rightFrames = new BufferedImage[2][];
    int[] frameIndex = {0, 0};
    int[] animationCounter = {0, 0};
    int[] horizontalDirection = {0, 0};
    boolean[] facingUp = {false, false};

    int fogRadius = 100; // Controls how far players can see

    //Following is a Constructor
    public Graveyard() {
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

        //Following codes are responsible for loading the graveyard image.
        try {
            background = javax.imageio.ImageIO.read(
                    getClass().getResource("/Maps/graveyard.png")
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        loadSelectedCharacterSprites();
        //<--Collision Map-->
        //These rectangles match the graveyard layout visually.
        //Following are the codes for Borders.
        obstacles.add(new Obstacle(0,0,800,20));
        obstacles.add(new Obstacle(0, 580, 800, 20));
        obstacles.add(new Obstacle(0, 0, 20, 600));
        obstacles.add(new Obstacle(780, 0, 20, 600));
        //Following are the codes for stone obstacles.
        obstacles.add(new Obstacle(143, 506, 40, 31));
        obstacles.add(new Obstacle(180, 497, 66, 42));
        //Following are the codes for church obstacle.
        obstacles.add(new Obstacle(364, 106, 102, 80));
        obstacles.add(new Obstacle( 430, 68, 33, 38));
        obstacles.add(new Obstacle( 361, 71, 38, 29));
        obstacles.add(new Obstacle( 382, 4, 5, 62));
        obstacles.add(new Obstacle(444, 15, 7, 47));
        obstacles.add(new Obstacle(456, 48, 7, 14));
        obstacles.add(new Obstacle( 360, 64, 3, 1));
        obstacles.add(new Obstacle( 363, 48, 10, 16));
        obstacles.add(new Obstacle( 405, 77, 12, 23));
        //Following is the code for pit obstacle.
        obstacles.add(new Obstacle(230, 269, 41, 12));
        //Following are the codes for fence obstacles.
        obstacles.add(new Obstacle(476, 572, 308, 26));
        obstacles.add(new Obstacle( 5, 571, 325, 24));
        //Following are the codes for hut obstacle.
        obstacles.add(new Obstacle( 702, 63, 89, 43));
        obstacles.add(new Obstacle( 713, 34, 68, 23));
        obstacles.add(new Obstacle( 699, 44, 13, 14));
        //Following are the codes for street light obstacles.
        obstacles.add(new Obstacle( 303, 477, 2, 42));
        obstacles.add(new Obstacle(497, 488, 4, 31));
        //Following are the codes for tree obstacles.
        obstacles.add(new Obstacle(207, 453, 3, 35));
        obstacles.add(new Obstacle( 81, 499, 16, 35));
        obstacles.add(new Obstacle( 609, 494, 14, 37));
        obstacles.add(new Obstacle( 695, 496, 8, 32));
        obstacles.add(new Obstacle(736, 503, 0, 27));
        obstacles.add(new Obstacle(739, 506, 4, 23));
        obstacles.add(new Obstacle(520, 74, 31, 55));
        obstacles.add(new Obstacle( 278, 348, 27, 53));
        //Following are the codes for cross obstacles.
        obstacles.add(new Obstacle( 116, 275, 5, 54));
        obstacles.add(new Obstacle( 106, 287, 26, 2));
        obstacles.add(new Obstacle( 679, 276, 7, 56));
        obstacles.add(new Obstacle( 665, 288, 31, 1));

        //Following are the codes for the graveyard obstacles.
        obstacles.add(new Obstacle(53, 138, 28, 6));
        obstacles.add(new Obstacle(54, 227, 37, 7));
        obstacles.add(new Obstacle(55, 301, 31, 5));
        obstacles.add(new Obstacle(150, 276, 32, 4));
        obstacles.add(new Obstacle(141, 184, 28, 7));
        obstacles.add(new Obstacle(247, 191, 35, 7));
        obstacles.add(new Obstacle(194, 336, 37, 9));
        obstacles.add(new Obstacle(276, 330, 25, 8));
        obstacles.add(new Obstacle( 591, 116, 32, 5));
        obstacles.add(new Obstacle(500, 235, 26, 7));
        obstacles.add(new Obstacle(569, 295, 31, 7));
        obstacles.add(new Obstacle(699, 276, 32, 6));
        obstacles.add(new Obstacle(626, 218, 34, 5));
        obstacles.add(new Obstacle(628, 211, 35, 9));
        obstacles.add(new Obstacle(708, 180, 37, 7));
        obstacles.add(new Obstacle(60, 105, 20, 29));
        obstacles.add(new Obstacle(55, 193, 31, 33));
        obstacles.add(new Obstacle(61, 267, 22, 30));
        obstacles.add(new Obstacle(145, 153, 23, 28));
        obstacles.add(new Obstacle(253, 160, 26, 30));
        obstacles.add(new Obstacle(153, 239, 26, 34));
        obstacles.add(new Obstacle(197, 303, 28, 31));
        obstacles.add(new Obstacle(277, 296, 23, 32));
        obstacles.add(new Obstacle( 236, 217, 24, 33));
        obstacles.add(new Obstacle(230, 250, 31, 7));
        obstacles.add(new Obstacle( 594, 85, 28, 31));
        obstacles.add(new Obstacle( 502, 206, 21, 27));
        obstacles.add(new Obstacle(634, 183, 25, 31));
        obstacles.add(new Obstacle(572, 263, 24, 34));
        obstacles.add(new Obstacle( 706, 247, 23, 26));
        obstacles.add(new Obstacle( 710, 243, 16, 11));
        obstacles.add(new Obstacle(718, 149, 22, 30));
        obstacles.add(new Obstacle(710, 147, 32, 30));

        for (int i = 0; i < GameSettings.ghostEnemies; i++) { // Create ghosts based on difficulty
        	GhostNPC g = new GhostNPC(
        	        (int)(Math.random() * 700),
        	        (int)(Math.random() * 500)
        	    );
            g.loadImages();
        	    g.speed = GameSettings.ghostSpeed; // APPLY SPEED

        	    ghosts.add(g);
        }
        
        new Thread(() -> {
            while (true) {
                updateGame();//This code updates the logic.
                repaint();//This code redraws the screen.
                try {
                    Thread.sleep(25);//25 FPS
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }
    //Following is the method to update the game logic.
    public void updateGame() {
        //Following codes are responsible for moving the player using KeyHandler input.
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
//Following are the codes for the situation where Player-2 is a ghost and presses right shift -> Convert Player-1.
        if(keyH.player2Ghost && keyH.p2Convert && distance < 25){
            keyH.player1Ghost = true;
            System.out.println("Player 1 converted into ghost!");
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

        //Following are the codes for fog flicker effect. Kinda gives a horror feel ;)
        fogRadius = 80 + (int) (Math.random() * 40);
        
        if (keyH.p1Convert && !levelPressed) {
            GameSettings.increaseLevel();
            resetGhosts();
            levelPressed = true;
        }

        if (!keyH.p1Convert) {
            levelPressed = false;
        }
        
    }
    //Following is the method to move player and also includes collision with obstacles.
    public void movePlayer(Player p, boolean up, boolean down, boolean left, boolean right) {
        int nextX = p.x;
        int nextY = p.y;
        //Following are the codes for movement logic.
        if(up) nextY -= p.speed;
        if(down) nextY += p.speed;
        if(left) nextX -= p.speed;
        if(right) nextX += p.speed;

        //Following are the codes to check future position of collision.
        Rectangle future = new Rectangle(nextX, nextY, 20,20);
        boolean collision = false;
        //Following codes check for collision with every obstacle.
        for(Obstacle o : obstacles){
            if(future.intersects(o.hitbox)){
                collision = true;
                break;
            }
        }
        // Following codes make the player  move only if no collision happened.
        if(!collision){
            p.x = nextX;
            p.y = nextY;
        }
    }
    //Following codes are responsible for drawing everything.
    @Override
    protected void paintComponent (Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g.drawImage(background, 0, 0, 800, 600, null);//This code draws background image.

        //Following codes are responsible for drawing player-1.
        if(keyH.player1Ghost){
            g.setColor(Color.RED); // Ghost = red
        } else {
            g.setColor(Color.BLUE); // Human = blue
        }
        drawSelectedCharacter(g2, player1, 0);
        drawPlayerLabel(g2, player1, GameSettings.getPlayerCharacterLabel(1));
        //Following codes are responsible for drawing player-2.
        if(keyH.player2Ghost){
            g.setColor(Color.RED); // Ghost = red
        } else {
            g.setColor(Color.GREEN); // Human = green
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

        drawFog(g2);
    }

 /*       drawFog(g2);//This code draws the fog of war.
        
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

    //Following is a method of fog of war system.
    public void drawFog(Graphics2D g2){
        float[] dist = {0.0f, 1.0f};

        Color[] colors = {
                new Color(0,0,0,0),   // Fully visible center
                new Color(0,0,0,100)  // Dark edges
        };

        // Following codes make sure that fog centered between both players
        int centerX = (player1.x + player2.x) / 2;
        int centerY = (player1.y + player2.y) / 2;

        RadialGradientPaint fog = new RadialGradientPaint(
                new Point2D.Float(centerX, centerY),
                fogRadius,
                dist,
                colors
        );

        g2.setPaint(fog);
        // Following code Covers entire screen with darkness
        g2.fillRect(0, 0, getWidth(), getHeight());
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

