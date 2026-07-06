package ie.spectre.game;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * LevelSelectPanel allows players to choose which map to play.
 * When a level is selected, the game starts immediately with the chosen difficulty.
 *
 * Available levels:
 * - EASY: Abandoned House map (1 AI teammate, 1 Ghost)
 * - MEDIUM: Haunted Hospital map (2 AI teammates, 3 Ghosts)
 * - HARD: Dark Graveyard map (2 AI teammates, 5 Ghosts)
 */
public class LevelSelectPanel extends JPanel {
    private GameFrame frame;

    public LevelSelectPanel(GameFrame frame) {
        this.frame = frame;
        setLayout(null);
        setBackground(new Color(15, 15, 35));

        // =========================
        // TITLE SECTION
        // =========================
        JLabel titleLabel = new JLabel("SELECT LEVEL", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 48));
        titleLabel.setForeground(new Color(100, 255, 150));
        titleLabel.setBounds(383, 40, 600, 70);
        add(titleLabel);

        // Subtitle under title
        JLabel subtitleLabel = new JLabel("Choose your difficulty to begin the nightmare", SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("Arial", Font.ITALIC, 18));
        subtitleLabel.setForeground(new Color(190, 190, 210));
        subtitleLabel.setBounds(383, 110, 600, 30);
        add(subtitleLabel);

        // =========================
        // LEVEL CARDS WITH IMAGE PREVIEWS (ALL IMAGES IN /Maps/ FOLDER)
        // =========================

        // Easy Level Card - Abandoned House
        createLevelCard("EASY", "Abandoned House",
                "• 1 Friendly AI Teammate\n• 1 Ghost Enemy\n• Wide open spaces\n• Perfect for beginners",
                "/Maps/abandonedhosp.png",
                "/Maps/abandonedhosp.png",
                150, 160, new Color(100, 200, 100));

        // Medium Level Card - Haunted Hospital
        createLevelCard("MEDIUM", "Haunted Hospital",
                "• 2 Friendly AI Teammates\n• 3 Ghost Enemies\n• Tight corridors\n• Strategic gameplay needed",
                "/Maps/house.png",
                "/Maps/house.png",
                150, 280, new Color(255, 200, 100));

        // Hard Level Card - Dark Graveyard
        createLevelCard("HARD", "Dark Graveyard",
                "• 2 Friendly AI Teammates\n• 5 Ghost Enemies\n• Limited visibility\n• Intense horror experience",
                "/Maps/graveyard.png",
                "/Maps/graveyard.png",
                150, 400, new Color(255, 100, 100));

        // =========================
        // BACK BUTTON
        // =========================
        JButton backButton = createBackButton();
        add(backButton);
    }

    /**
     * Creates a level selection card with preview image and game info.
     * Each card contains:
     * - Level name and title
     * - Description of AI and ghost counts
     * - Map preview image
     * - Play button to start the game
     *
     * @param level The difficulty level name (EASY, MEDIUM, HARD)
     * @param title The map title (Abandoned House, Haunted Hospital, Dark Graveyard)
     * @param description Text describing AI teammates and ghost count
     * @param mapPath Path to the map background image for gameplay
     * @param previewPath Path to the preview image to display
     * @param x X-coordinate position on panel
     * @param y Y-coordinate position on panel
     * @param accentColor Color theme for the card (green for Easy, yellow for Medium, red for Hard)
     */
    private void createLevelCard(String level, String title, String description,
                                 String mapPath, String previewPath, int x, int y, Color accentColor) {
        // Main card panel
        JPanel card = new JPanel(null);
        card.setBounds(x, y, 1066, 120);
        card.setBackground(new Color(30, 30, 50, 220));
        card.setBorder(BorderFactory.createLineBorder(accentColor, 2));

        // Level name and title label
        JLabel levelLabel = new JLabel(level + " - " + title);
        levelLabel.setFont(new Font("Serif", Font.BOLD, 24));
        levelLabel.setForeground(accentColor);
        levelLabel.setBounds(20, 15, 400, 30);
        card.add(levelLabel);

        // Description text area
        JTextArea descArea = new JTextArea(description);
        descArea.setFont(new Font("Arial", Font.PLAIN, 13));
        descArea.setForeground(Color.WHITE);
        descArea.setBackground(new Color(30, 30, 50, 220));
        descArea.setEditable(false);
        descArea.setBounds(20, 45, 400, 65);
        card.add(descArea);

        // =========================
        // MAP PREVIEW IMAGE
        // =========================
        JLabel previewLabel = new JLabel();
        previewLabel.setHorizontalAlignment(SwingConstants.CENTER);
        previewLabel.setBounds(680, 15, 160, 90);
        previewLabel.setBorder(BorderFactory.createLineBorder(accentColor, 2));
        previewLabel.setBackground(new Color(20, 20, 40));
        previewLabel.setOpaque(true);

        // Load and scale the preview image
        try {
            ImageIcon originalIcon = new ImageIcon(getClass().getResource(previewPath));
            // Scale image to fit preview area
            Image scaledImage = originalIcon.getImage().getScaledInstance(155, 85, Image.SCALE_SMOOTH);
            previewLabel.setIcon(new ImageIcon(scaledImage));
            previewLabel.setText(""); // Remove placeholder text
            System.out.println("✅ Loaded preview for: " + title);
        } catch (Exception e) {
            // If image not found, show placeholder text
            previewLabel.setText("NO\nPREVIEW");
            previewLabel.setFont(new Font("Arial", Font.BOLD, 14));
            previewLabel.setForeground(Color.GRAY);
            System.out.println("❌ Preview image not found: " + previewPath);
        }
        card.add(previewLabel);

        // =========================
        // PLAY BUTTON
        // =========================
        JButton playButton = new JButton("PLAY NOW");
        playButton.setBounds(880, 35, 130, 50);
        playButton.setFont(new Font("Arial", Font.BOLD, 18));
        playButton.setBackground(accentColor);
        playButton.setForeground(Color.BLACK);
        playButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover effect for play button
        playButton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                playButton.setBackground(Color.WHITE);
                playButton.setForeground(Color.BLACK);
                playButton.setFont(new Font("Arial", Font.BOLD, 20));
            }
            public void mouseExited(MouseEvent e) {
                playButton.setBackground(accentColor);
                playButton.setForeground(Color.BLACK);
                playButton.setFont(new Font("Arial", Font.BOLD, 18));
            }
        });

        final String selectedLevel = level;

        // Action: set difficulty and start the game
        playButton.addActionListener(e -> {
            GameSettings.difficulty = selectedLevel;
            System.out.println("🎮 Starting game with difficulty: " + selectedLevel + " - " + title);
            frame.startGame(selectedLevel);
        });

        card.add(playButton);
        add(card);
    }

    /**
     * Creates the BACK TO MENU button with hover effects.
     * Returns to the main menu when clicked.
     *
     * @return Styled back button
     */
    private JButton createBackButton() {
        JButton backButton = new JButton("BACK TO MENU");
        backButton.setBounds(530, 550, 300, 50);
        backButton.setFont(new Font("Arial", Font.BOLD, 18));
        backButton.setBackground(new Color(40, 40, 60));
        backButton.setForeground(Color.WHITE);
        backButton.setBorder(BorderFactory.createLineBorder(new Color(100, 255, 150), 2));
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover effect for back button
        backButton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                backButton.setBackground(new Color(100, 255, 150));
                backButton.setForeground(Color.BLACK);
                backButton.setFont(new Font("Arial", Font.BOLD, 20));
            }
            public void mouseExited(MouseEvent e) {
                backButton.setBackground(new Color(40, 40, 60));
                backButton.setForeground(Color.WHITE);
                backButton.setFont(new Font("Arial", Font.BOLD, 18));
            }
        });

        // Action: return to main menu
        backButton.addActionListener(e -> frame.showPanel("menu"));
        return backButton;
    }
}
