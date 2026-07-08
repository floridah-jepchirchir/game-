package ie.spectre.game;
import javax.swing.*;
import java.awt.*;

/**
 * HelpPanel explains how to play the game and shows
 * the controls for both players.
 */
public class HelpPanel extends JPanel  {
    private GameFrame frame;

    public HelpPanel(GameFrame frame) {
        this.frame = frame;
        setLayout(null);
        setBackground(UiTheme.BG_DARK);
        JLabel titleLabel = new JLabel("HOW TO PLAY", SwingConstants.CENTER);
        titleLabel.setFont(UiTheme.TITLE_FONT.deriveFont(40f));
        titleLabel.setForeground(UiTheme.TEXT_LIGHT);
        titleLabel.setBounds(433, 50, 500, 50);
        add(titleLabel);

        JTextArea helpTextArea = new JTextArea();
        helpTextArea.setEditable(false);
        helpTextArea.setLineWrap(true);
        helpTextArea.setWrapStyleWord(true);
        helpTextArea.setFont(UiTheme.BUTTON_FONT);
        helpTextArea.setText(
                "Two players can play at the same time using one keyboard.\n\n" +
                        "Player 1 uses W, A, S, D and F.\n" +
                        "Player 2 uses the arrow keys and L.\n\n" +
                        "Choose characters before starting the game.\n" +
                        "Select a difficulty level in Settings.\n" +
                        "Easy gives 1 friendly AI bot and 1 ghost.\n" +
                        "Medium gives 2 friendly AI bots and 3 ghosts.\n" +
                        "Hard gives 2 friendly AI bots and 5 ghosts."
        );
        JScrollPane scrollPane = new JScrollPane(helpTextArea);
        scrollPane.setBounds(250, 150, 850, 350);
        add(scrollPane);

        JButton backButton = new JButton("Back");
        backButton.setBounds(590, 560, 180, 50);
        backButton.setFont(UiTheme.BUTTON_FONT.deriveFont(18f));
        backButton.addActionListener(e -> frame.showPanel("menu"));
        add(backButton);
    }



}
