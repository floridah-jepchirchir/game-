package ie.spectre.game;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

public class GamePanel extends JPanel implements KeyListener {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int SIZE = 96;

    int playerX = 100;
    int playerY = 100;

    int frameIndex = 0;
    int animCounter = 0;

    boolean up = false;
    int dirX = 0;

    BufferedImage[] upFrames;
    BufferedImage[] downFrames;
    BufferedImage[] leftFrames;
    BufferedImage[] rightFrames;

    boolean w, a, s, d;

    public GamePanel() {

        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        loadImages();

        new Thread(() -> {
            while (true) {
                update();
                repaint();

                try {
                    Thread.sleep(40);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

    private void update() {

        boolean movingVert = false;

        if (w && !s) {
            playerY -= 2;
            up = true;
            dirX = 0;
            movingVert = true;
        }

        if (s && !w) {
            playerY += 2;
            up = false;
            dirX = 0;
            movingVert = true;
        }

        if (a && !d) {
            playerX -= 2;
            dirX = -1;
        }

        if (d && !a) {
            playerX += 2;
            dirX = 1;
        }

        if (!movingVert && (a || d)) {
            up = false;
        }

        clamp();
        animate();
    }

    private void loadImages() {

        upFrames = new BufferedImage[]{
                load("Players/up1_p1.png"),
                load("Players/up2_p1.png"),
                load("Players/up3_p1.png"),
                load("Players/up4_p1.png")
        };

        downFrames = new BufferedImage[]{
                load("Players/down1_p1.png"),
                load("Players/down2_p1.png"),
                load("Players/down3_p1.png"),
                load("Players/down4_p1.png")
        };

        leftFrames = new BufferedImage[]{
                load("Players/left1_p1.png"),
                load("Players/left2_p1.png"),
                load("Players/left3_p1.png"),
                load("Players/left4_p1.png")
        };

        rightFrames = new BufferedImage[]{
                load("Players/right1_p1.png"),
                load("Players/right2_p1.png"),
                load("Players/right3_p1.png"),
                load("Players/right4_p1.png")
        };
    }

    private BufferedImage load(String path) {
        try {
            return ImageIO.read(getClass().getResourceAsStream("/" + path));
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("❌ Missing: " + path);
            return null;
        }
    }

    private void animate() {
        animCounter++;

        if (animCounter >= 6) {
            animCounter = 0;

            if (w || a || s || d) {
                frameIndex++;
            } else {
                frameIndex = 0;
            }
        }
    }

    private BufferedImage frame() {

        BufferedImage[] set;

        if (dirX < 0) set = leftFrames;
        else if (dirX > 0) set = rightFrames;
        else set = up ? upFrames : downFrames;

        if (set == null) return null;

        return set[frameIndex % set.length];
    }

    private void clamp() {
        if (playerX < 0) playerX = 0;
        if (playerY < 30) playerY = 30;
        if (playerX > WIDTH - SIZE) playerX = WIDTH - SIZE;
        if (playerY > HEIGHT - SIZE) playerY = HEIGHT - SIZE;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        BufferedImage img = frame();

        if (img != null) {
            g.drawImage(img, playerX, playerY, SIZE, SIZE, null);
        } else {
            g.setColor(Color.RED);
            g.fillRect(playerX, playerY, 40, 40);
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_W -> w = true;
            case KeyEvent.VK_A -> a = true;
            case KeyEvent.VK_S -> s = true;
            case KeyEvent.VK_D -> d = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_W -> w = false;
            case KeyEvent.VK_A -> a = false;
            case KeyEvent.VK_S -> s = false;
            case KeyEvent.VK_D -> d = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }
}
             