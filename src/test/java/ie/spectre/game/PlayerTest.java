package ie.spectre.game;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PlayerTest {

    @Test
    void playerMovement() {
        Player player = new Player(100, 100);

        player.moveUp();
        assertEquals(96, player.y);

        player.moveDown();
        assertEquals(100, player.y);

        player.moveLeft();
        assertEquals(96, player.x);

        player.moveRight();
        assertEquals(100, player.x);
    }
}