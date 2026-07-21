package ie.spectre.game;
import javax.swing.*;
import java.awt.*;
import ie.spectre.game.location.AbandonedHosp;
import ie.spectre.game.location.House;
import ie.spectre.game.location.Graveyard;

/**
 * GameFrame is the main application window.
 * It uses CardLayout to switch between the menu screens.
 */

public class GameFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel containerPanel;

    // Make mainMenuPanel a class field so other panels can access it
    public MainMenuPanel mainMenuPanel;
    public LevelSelectPanel levelSelectPanel;

    public GameFrame() {
        setTitle("Spectre");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        cardLayout = new CardLayout();
        containerPanel = new JPanel(cardLayout);

        // Create all menu panels (store mainMenuPanel as class field)
        mainMenuPanel = new MainMenuPanel(this);
        SettingsPanel settingsPanel = new SettingsPanel(this);
        HelpPanel helpPanel = new HelpPanel(this);
        CharacterSelectPanel characterSelectPanel = new CharacterSelectPanel(this);
        levelSelectPanel = new LevelSelectPanel(this);

        // Add panels to CardLayout container
        containerPanel.add(mainMenuPanel, "menu");
        containerPanel.add(settingsPanel, "settings");
        containerPanel.add(helpPanel, "help");
        containerPanel.add(characterSelectPanel, "characters");
        containerPanel.add(levelSelectPanel, "levelSelect");

        add(containerPanel);
        setSize(GameSettings.screenWidth, GameSettings.screenHeight);
        setLocationRelativeTo(null);
    }

    /**
     * Changes the visible screen inside the window.
     *
     * @param panelName The name of the panel to show ("menu", "settings", "help", "characters", "levelSelect")
     */
    public void showPanel(String panelName) {
        cardLayout.show(containerPanel, panelName);
    }

    /**
     * Starts the game with the selected difficulty.
     * Launches the appropriate game panel based on difficulty:
     * - EASY → AbandonedHosp (Abandoned Hospital map)
     * - MEDIUM → House (House map)
     * - HARD → Graveyard (Graveyard map)
     *
     * @param difficulty The selected difficulty ("EASY", "MEDIUM", or "HARD")
     */
    public void startGame(String difficulty) {
        System.out.println("╔═══════════════════════════════════════╗");
        System.out.println("║         STARTING GAME                  ║");
        System.out.println("╚═══════════════════════════════════════╝");
        System.out.println("📌 Difficulty parameter received: '" + difficulty + "'");

        // Set AI bot counts based on difficulty (UPPERCASE)
        switch (difficulty) {
            case "EASY":
                GameSettings.friendlyBots = 1;
                GameSettings.ghostEnemies = 1;
                GameSettings.ghostSpeed = 2;
                System.out.println("✅ Settings applied for EASY mode");
                break;
            case "MEDIUM":
                GameSettings.friendlyBots = 2;
                GameSettings.ghostEnemies = 3;
                GameSettings.ghostSpeed = 3;
                System.out.println("✅ Settings applied for MEDIUM mode");
                break;
            case "HARD":
                GameSettings.friendlyBots = 2;
                GameSettings.ghostEnemies = 5;
                GameSettings.ghostSpeed = 4;
                System.out.println("✅ Settings applied for HARD mode");
                break;
            default:
                GameSettings.friendlyBots = 1;
                GameSettings.ghostEnemies = 1;
                GameSettings.ghostSpeed = 2;
                System.out.println("⚠️ Unknown difficulty: '" + difficulty + "' - using EASY defaults");
                break;
        }

        // Set the difficulty in GameSettings
        GameSettings.difficulty = difficulty;

        // Launch the appropriate game panel based on difficulty
        JFrame gameWindow = new JFrame("SPECTRE - " + difficulty + " Mode");
        gameWindow.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        gameWindow.setResizable(false);

        // Create the correct game panel based on difficulty
        JPanel gamePanel = null;

        System.out.println("\n🎮 Creating game panel for: " + difficulty);

        if (difficulty.equals("EASY")) {
            gamePanel = new AbandonedHosp();
            System.out.println("   ✅ Created AbandonedHosp instance");
            System.out.println("   📦 Class: " + gamePanel.getClass().getName());
        } else if (difficulty.equals("MEDIUM")) {
            gamePanel = new House();
            System.out.println("   ✅ Created House instance");
            System.out.println("   📦 Class: " + gamePanel.getClass().getName());
        } else if (difficulty.equals("HARD")) {
            gamePanel = new Graveyard();
            System.out.println("   ✅ Created Graveyard instance");
            System.out.println("   📦 Class: " + gamePanel.getClass().getName());
        } else {
            System.out.println("   ❌ ERROR: No matching difficulty found!");
            return;
        }

        gameWindow.add(gamePanel);
        gameWindow.pack();
        gameWindow.setLocationRelativeTo(null);
        gameWindow.setVisible(true);

        System.out.println("\n📊 GAME CONFIGURATION:");
        System.out.println("   🎮 Game Window: SPECTRE - " + difficulty + " Mode");
        System.out.println("   🤝 Friendly AI Bots: " + GameSettings.friendlyBots);
        System.out.println("   👻 Ghost Enemies: " + GameSettings.ghostEnemies);
        System.out.println("   ⚡ Ghost Speed: " + GameSettings.ghostSpeed);
        System.out.println("   🗺️ Map Level: " + difficulty);
        System.out.println("\n✅ Game started successfully!\n");
    }
}
    
    