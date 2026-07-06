package ie.spectre.game;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import javax.swing.SwingUtilities;

@Component
public class GameLauncher implements CommandLineRunner {

    @Override
    public void run(String... args) {
        SwingUtilities.invokeLater(() -> {
            GameFrame gameFrame = new GameFrame();
            gameFrame.setVisible(true);
        });
    }
}