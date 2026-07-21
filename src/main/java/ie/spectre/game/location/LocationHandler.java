package ie.spectre.game.location;

import ie.spectre.game.Player;
import ie.spectre.game.KeyHandler;
import ie.spectre.game.Obstacle;
import ie.spectre.game.GhostNPC;
import ie.spectre.game.GameSettings;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public abstract class LocationHandler extends JPanel {

    protected Player player1 = new Player(330, 520);
    protected Player player2 = new Player(350, 520);
    protected KeyHandler keyH = new KeyHandler();
    protected ArrayList<Obstacle> obstacles = new ArrayList<>();
    protected ArrayList<GhostNPC> ghosts = new ArrayList<>();
    protected boolean levelPressed = false;
    protected Image background;

    public void movePlayer(Player p, boolean up, boolean down, boolean left, boolean right) {
        int nextX = p.x;
        int nextY = p.y;

        if (up) nextY -= p.speed;
        if (down) nextY += p.speed;
        if (left) nextX -= p.speed;
        if (right) nextX += p.speed;

        Rectangle future = new Rectangle(nextX, nextY, 20, 20);
        boolean collision = false;

        for (Obstacle o : obstacles) {
            if (future.intersects(o.hitbox)) {
                collision = true;
                break;
            }
        }

        if (!collision) {
            p.x = nextX;
            p.y = nextY;
        }
    }

    protected void spawnGhosts() {
        ghosts.clear();
        for (int i = 0; i < GameSettings.ghostEnemies; i++) {
            GhostNPC g = new GhostNPC(
                (int) (Math.random() * 700),
                (int) (Math.random() * 500)
            );
            g.loadImages();
            g.speed = GameSettings.ghostSpeed;
            ghosts.add(g);
        }
    }

    public void resetGhosts() {
        spawnGhosts();
    }

    protected void startGameLoop() {
        new Thread(() -> {
            while (true) {
                updateGame();
                repaint();
                try {
                    Thread.sleep(25);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

    protected abstract void updateGame();
}