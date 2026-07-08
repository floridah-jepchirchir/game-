package ie.spectre.game;


import javax.swing.*;
import java.awt.*;

/**
 * CharacterSelectPanel allows Player 1 and Player 2
 * to choose characters before starting the game.
 */

public class CharacterSelectPanel extends JPanel {
    private GameFrame frame;
    private JLabel playerOneSelectionLabel;
    private JLabel playerTwoSelectionLabel;

    public CharacterSelectPanel(GameFrame frame) {
        this.frame = frame;
        setLayout(null);
       setBackground(UiTheme.BG_DARK);
        JLabel titleLabel = new JLabel("SELECT CHARACTERS", SwingConstants.CENTER);
       titleLabel.setFont(UiTheme.TITLE_FONT.deriveFont(36f));
        titleLabel.setForeground(UiTheme.TEXT_LIGHT);
        titleLabel.setBounds(383, 40, 600, 50);
        add(titleLabel);

        playerOneSelectionLabel = new JLabel(GameSettings.getPlayerSelectionText(1));
        playerOneSelectionLabel.setForeground(UiTheme.TEXT_LIGHT);
       playerOneSelectionLabel.setFont(UiTheme.BUTTON_FONT.deriveFont(22f));
        playerOneSelectionLabel.setBounds(180, 120, 250, 30);
        add(playerOneSelectionLabel);

        playerTwoSelectionLabel = new JLabel(GameSettings.getPlayerSelectionText(2));
        playerTwoSelectionLabel.setForeground(UiTheme.TEXT_LIGHT);
         playerTwoSelectionLabel.setFont(UiTheme.BUTTON_FONT.deriveFont(22f));
        playerTwoSelectionLabel.setBounds(930, 120, 250, 30);
        add(playerTwoSelectionLabel);

        addCharacterButton(GameSettings.MALE_CHARACTER, 350, 220);
        addCharacterButton(GameSettings.FEMALE_CHARACTER, 760, 220);

        JButton backButton = new JButton("Back");
        backButton.setBounds(590, 620, 180, 50);
        backButton.setFont(UiTheme.BUTTON_FONT.deriveFont(18f));
        backButton.addActionListener(e -> frame.showPanel("menu"));
        add(backButton);
    }
    /**
     * Creates a character button and assigns it to Player 1 or Player 2.
     */
    private void addCharacterButton(String characterName, int x, int y) {
        JButton characterButton = new JButton(characterName);
        characterButton.setBounds(x, y, 150, 150);
        characterButton.setFont(UiTheme.BUTTON_FONT);
        characterButton.setFocusPainted(false);

        characterButton.addActionListener(e -> {
            String[] options = {"Player 1", "Player 2"};
            int selectedOption = JOptionPane.showOptionDialog(
                    this,
                    "Assign " + characterName + " to which player?",
                    "Character Selection",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    options,
                    options[0]
            );
            if (selectedOption == 0) {
                GameSettings.player1Character = characterName;
                playerOneSelectionLabel.setText(GameSettings.getPlayerSelectionText(1));
            } else if (selectedOption == 1) {
                GameSettings.player2Character = characterName;
                playerTwoSelectionLabel.setText(GameSettings.getPlayerSelectionText(2));
            }
        });

        add(characterButton);
    }



}
