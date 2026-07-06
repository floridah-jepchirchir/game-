package ie.spectre.game;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * MainMenuPanel displays the main menu of the game.
 * It allows the player to start a new game, open settings,
 * select characters, view help, or exit the application.
 *
 * Features:
 * - Animated GIF background for main menu
 * - Difficulty-based backgrounds (Easy/Medium/Hard) that replace the GIF
 * - Pulsing title animation
 * - Hover effects on buttons
 */

public class MainMenuPanel extends JPanel {
    private GameFrame frame;
    private Image backgroundImage;
    private ImageIcon menuGif;
    private boolean useGifBackground = true; // Start with GIF background

    // Animation fields for title pulsing
    private Timer titleAnimationTimer;
    private float titleScale = 1.0f;
    private boolean titleExpanding = true;

    // Screen dimensions
    private static final int SCREEN_WIDTH = 1366;
    private static final int SCREEN_HEIGHT = 768;

    // Colors
    private Color ghostlyWhite = new Color(230, 230, 250, 200);
    private Color eerieGreen = new Color(100, 255, 150);

      
      
public MainMenuPanel(GameFrame frame) {
    this.frame = frame;
    setLayout(null);
    initBackground();
    initTitle();
    initButtons();
}

@Override
public void addNotify() {
    super.addNotify();
    startMenuMusic();
}

private void initBackground() {
    try {
        menuGif = new ImageIcon(getClass().getResource("/menu_images/menu_default_background.gif"));
        menuGif.getImage().getWidth(null);
        System.out.println("✅ Animated background loaded successfully");
    } catch (Exception e) {
        System.out.println("Animated background not found - using static background instead");
        menuGif = null;
    }
}

private void startMenuMusic() {
    SoundManager.playMenuMusic("/menu_sounds/spooky_sound1.wav");
}

private void initTitle() {
    JLabel titleLabel = new JLabel("SPECTRE", SwingConstants.CENTER);
    titleLabel.setFont(new Font("Serif", Font.BOLD, 72));
    titleLabel.setForeground(eerieGreen);
    titleLabel.setBounds(433, 80, 500, 80);
    add(titleLabel);
    startTitleAnimation(titleLabel);
}

private void initButtons() {
    JButton newGameButton = createButton("New Game", 558, 200);
    JButton selectCharacterButton = createButton("Select Character", 558, 280);
    JButton settingsButton = createButton("Settings", 558, 360);
    JButton helpButton = createButton("Controls", 558, 440);
    JButton exitButton = createButton("Exit", 558, 520);

    add(newGameButton);
    add(selectCharacterButton);
    add(settingsButton);
    add(helpButton);
    add(exitButton);

    newGameButton.addActionListener(e -> {
        System.out.println("Navigating to Level Select screen");
        frame.showPanel("levelSelect");
    });
    selectCharacterButton.addActionListener(e -> frame.showPanel("characters"));
    settingsButton.addActionListener(e -> frame.showPanel("settings"));
    helpButton.addActionListener(e -> frame.showPanel("help"));
    exitButton.addActionListener(e -> System.exit(0));
}
      
    /**
     * Starts the pulsing animation for the title text.
     * Creates a breathing effect that makes the title feel alive.
     */
    private void startTitleAnimation(JLabel titleLabel) {
        titleAnimationTimer = new Timer(50, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (titleExpanding) {
                    titleScale += 0.02f;
                    if (titleScale >= 1.15f) {
                        titleExpanding = false;
                    }
                } else {
                    titleScale -= 0.02f;
                    if (titleScale <= 0.95f) {
                        titleExpanding = true;
                    }
                }
                titleLabel.setFont(titleLabel.getFont().deriveFont(72 * titleScale));
            }
        });
        titleAnimationTimer.start();
    }

    /**
     * Loads the appropriate background image based on current difficulty setting.
     * When difficulty changes, this switches from GIF to static background.
     * Easy: abandoned_house.png
     * Medium: hospital.png
     * Hard: graveyard.png
     */
    private void loadDifficultyBackground() {
        String imagePath;

        // Select image based on difficulty from GameSettings
        // GameSettings.difficulty is set in SettingsPanel as: "Easy", "Medium", or "Hard"
        String difficulty = GameSettings.difficulty;

        // Switch from GIF to static background when difficulty is selected
        useGifBackground = false;

        if (difficulty.equals("Medium")) {
            // Medium difficulty - Hospital background
            imagePath = "/menu_images/hospital.png";
        } else if (difficulty.equals("Hard")) {
            // Hard difficulty - Graveyard background
            imagePath = "/menu_images/graveyard.png";
        } else {
            // Easy difficulty (default) - Abandoned House background
            imagePath = "/menu_images/abandoned_house.png";
        }

        try {
            // Load image from the menu_images folder
            backgroundImage = new ImageIcon(getClass().getResource(imagePath)).getImage();
            System.out.println("Loaded difficulty background: " + imagePath);
        } catch (Exception e) {
            System.out.println("Background image not found: " + imagePath);
            backgroundImage = null;
        }
        repaint();
    }

    /**
     * Refreshes the background image when difficulty changes.
     * Call this method after changing GameSettings.difficulty
     * to update the menu background immediately.
     */
    public void refreshBackground() {
        loadDifficultyBackground();
        repaint(); // Force the panel to redraw with the new background
    }

    /**
     * Resets to the default animated GIF background.
     * Call this when returning to the main menu.
     */
    public void resetToGifBackground() {
        useGifBackground = true;
        repaint();
    }

    /**
     * Creates a styled menu button with consistent size and font.
     * Enhanced with hover effects including:
     * - Glowing border on hover
     * - Color change
     * - Font size increase
     *
     * @param text The text to display on the button
     * @param x The x-coordinate position
     * @param y The y-coordinate position
     * @return A styled JButton with hover effects
     */
    private JButton createButton(String text, int x, int y) {
        JButton button = new JButton(text);
        button.setBounds(x, y, 250, 50);
        button.setFont(new Font("Arial", Font.BOLD, 20));
        button.setFocusPainted(false);

        // Enhanced button styling
        button.setBackground(new Color(0, 0, 0, 180));
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(eerieGreen, 2),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Enhanced hover effects
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                // Glowing effect - change color and add thicker border
                button.setBackground(new Color(100, 80, 120, 200));
                button.setForeground(eerieGreen);
                button.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(Color.WHITE, 3),
                        BorderFactory.createEmptyBorder(8, 18, 8, 18)
                ));
                // Scale effect - make button text slightly larger
                button.setFont(new Font("Arial", Font.BOLD, 22));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                // Return to normal state
                button.setBackground(new Color(0, 0, 0, 180));
                button.setForeground(Color.WHITE);
                button.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(eerieGreen, 2),
                        BorderFactory.createEmptyBorder(10, 20, 10, 20)
                ));
                button.setFont(new Font("Arial", Font.BOLD, 20));
            }
        });

        return button;
    }

    /**
     * Paints the component including the background.
     * Shows animated GIF by default, or static difficulty background when selected.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // =========================
        // DRAW BACKGROUND - GIF or Static Image
        // =========================
        if (useGifBackground && menuGif != null) {
            // Draw the animated GIF background stretched to fill the panel
            g2.drawImage(menuGif.getImage(), 0, 0, getWidth(), getHeight(), this);
        } else if (backgroundImage != null) {
            // Draw the difficulty-based static background
            g2.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        } else {
            // Fallback gradient if no image is available
            GradientPaint background = new GradientPaint(
                    0, 0, new Color(15, 15, 35),      // Dark blue-black at top
                    0, getHeight(), new Color(50, 50, 80)  // Lighter purple at bottom
            );
            g2.setPaint(background);
            g2.fillRect(0, 0, getWidth(), getHeight());
        }
    }
}
