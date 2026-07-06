package ie.spectre.game;
import javax.swing.*;
import java.awt.*;

public class SettingsPanel extends JPanel {

    private GameFrame frame;
    private JLabel difficultyInfoLabel;

    public SettingsPanel(GameFrame frame) {
        this.frame = frame;
        setLayout(null);
        setBackground(UiTheme.BG_DARK);
        // =========================
        // Title Section!
        // =========================
        JLabel titleLabel = new JLabel("SETTINGS", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 40));
       titleLabel.setFont(UiTheme.TITLE_FONT.deriveFont(40f));
        titleLabel.setForeground(UiTheme.TEXT_LIGHT);
        
        add(titleLabel);

        // =========================
        // Volume Section
        // =========================
        JLabel volumeLabel = new JLabel("Volume:");
        volumeLabel.setForeground(UiTheme.TEXT_LIGHT);
volumeLabel.setFont(UiTheme.BUTTON_FONT.deriveFont(22f)); 
        volumeLabel.setBounds(280, 140, 150, 30);
        add(volumeLabel);

        JSlider volumeSlider = new JSlider(0, 100, GameSettings.volume);
        volumeSlider.setBounds(430, 140, 300, 40);
        volumeSlider.addChangeListener(e -> {
            GameSettings.volume = volumeSlider.getValue();
            SoundManager.updateBackgroundVolume(); // Update sound volume in real-time
        });
        add(volumeSlider);

        // =========================
        // Difficulty Section
        // =========================
        JLabel difficultyLabel = new JLabel("Difficulty:");
        difficultyLabel.setForeground(Color.WHITE);
        difficultyLabel.setFont(new Font("Arial", Font.BOLD, 22));
        difficultyLabel.setBounds(280, 230, 150, 30);
        add(difficultyLabel);

        JButton easyButton = createCardButton("Easy", 430, 220);
        JButton mediumButton = createCardButton("Medium", 590, 220);
        JButton hardButton = createCardButton("Hard", 750, 220);

        add(easyButton);
        add(mediumButton);
        add(hardButton);

        difficultyInfoLabel = new JLabel("Easy: 1 Friendly AI Bot, 1 Ghost Enemy");
       difficultyInfoLabel.setForeground(UiTheme.TEXT_LIGHT);
      difficultyInfoLabel.setFont(UiTheme.SUBTITLE_FONT);
        difficultyInfoLabel.setBounds(430, 300, 550, 30);
        add(difficultyInfoLabel);

        // Default difficulty selection
        highlightSelectedDifficulty(easyButton, mediumButton, hardButton);

        // =========================
        // Easy Button Action
        // =========================
        easyButton.addActionListener(e -> {
            GameSettings.difficulty = "Easy";
            GameSettings.friendlyBots = 1;
            GameSettings.ghostEnemies = 1;
            difficultyInfoLabel.setText("Easy: 1 Friendly AI Bot, 1 Ghost Enemy");
            highlightSelectedDifficulty(easyButton, mediumButton, hardButton);

            // Refresh the menu background to show Easy background
            frame.mainMenuPanel.refreshBackground();
        });

        // =========================
        // Medium Button Action
        // =========================
        mediumButton.addActionListener(e -> {
            GameSettings.difficulty = "Medium";
            GameSettings.friendlyBots = 2;
            GameSettings.ghostEnemies = 3;
            difficultyInfoLabel.setText("Medium: 2 Friendly AI Bots, 3 Ghost Enemies");
            highlightSelectedDifficulty(mediumButton, easyButton, hardButton);

            // Refresh the menu background to show Medium background
            frame.mainMenuPanel.refreshBackground();
        });

        // =========================
        // Hard Button Action
        // =========================
        hardButton.addActionListener(e -> {
            GameSettings.difficulty = "Hard";
            GameSettings.friendlyBots = 2;
            GameSettings.ghostEnemies = 5;
            difficultyInfoLabel.setText("Hard: 2 Friendly AI Bots, 5 Ghost Enemies");
            highlightSelectedDifficulty(hardButton, easyButton, mediumButton);

            // Refresh the menu background to show Hard background
            frame.mainMenuPanel.refreshBackground();
        });

        // =========================
        // Controls Section
        // =========================
        JLabel controlsLabel = new JLabel("Controls:");
        controlsLabel.setForeground(Color.WHITE);
        controlsLabel.setFont(new Font("Arial", Font.BOLD, 22));
        controlsLabel.setBounds(280, 370, 150, 30);
        add(controlsLabel);

        JTextArea controlsArea = new JTextArea();
        controlsArea.setEditable(false);
        controlsArea.setFont(new Font("Monospaced", Font.PLAIN, 16));
        controlsArea.setText(
                "Player 1:\n" +
                        "W - Up\nA - Left\nS - Down\nD - Right\nF - Action\n\n" +
                        "Player 2:\n" +
                        "Up Arrow - Up\nLeft Arrow - Left\nDown Arrow - Down\nRight Arrow - Right\nL - Action"
        );

        JScrollPane controlsScrollPane = new JScrollPane(controlsArea);
        controlsScrollPane.setBounds(430, 370, 350, 180);
        add(controlsScrollPane);

        // =========================
        // Screen Size Section
        // =========================
        JLabel screenSizeLabel = new JLabel(
    "Screen Size: " + UiTheme.SCREEN_WIDTH + " x " + UiTheme.SCREEN_HEIGHT);
     screenSizeLabel.setForeground(UiTheme.TEXT_LIGHT);
     screenSizeLabel.setFont(UiTheme.BUTTON_FONT);
        screenSizeLabel.setBounds(430, 580, 300, 30);
        add(screenSizeLabel);

        // =========================
        // Back Button
        // =========================
        JButton backButton = createCardButton("Back", 580, 640);
        backButton.addActionListener(e -> frame.showPanel("menu"));
        add(backButton);
    }

    /**
     * Creates styled buttons used for difficulty and navigation.
     *
     * @param text The text to display on the button
     * @param x The x-coordinate position
     * @param y The y-coordinate position
     * @return A styled JButton
     */
    private JButton createCardButton(String text, int x, int y) {
        JButton button = new JButton(text);
        button.setFont(UiTheme.BUTTON_FONT.deriveFont(18f));
// Keep white/black card style for now — different from main menu buttons
        button.setForeground(Color.BLACK);
        button.setOpaque(true);
        button.setBorderPainted(false);
        return button;
    }

    /**
     * Highlights the selected difficulty button and resets the others.
     *
     * @param selectedButton The button that was selected
     * @param otherButtonOne First other button to reset
     * @param otherButtonTwo Second other button to reset
     */
    private void highlightSelectedDifficulty(JButton selectedButton, JButton otherButtonOne, JButton otherButtonTwo) {
        selectedButton.setBackground(new Color(120, 200, 120)); // Green highlight for selected
        selectedButton.setBackground(UiTheme.ACCENT_GREEN);
        otherButtonOne.setBackground(Color.WHITE);
        otherButtonOne.setForeground(Color.BLACK);

        otherButtonTwo.setBackground(Color.WHITE);
        otherButtonTwo.setForeground(Color.BLACK);
    }
}