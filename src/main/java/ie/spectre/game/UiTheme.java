package ie.spectre.game;

import java.awt.*;

public final class UiTheme {

    private UiTheme() {
        
    }

    public static final int SCREEN_WIDTH = 1366;
    public static final int SCREEN_HEIGHT = 768;

    public static final Color BG_DARK = new Color(15, 15, 35);
    public static final Color ACCENT_GREEN = new Color(100, 255, 150);
    public static final Color TEXT_LIGHT = new Color(230, 230, 250);
    public static final Color PANEL_OVERLAY = new Color(30, 30, 50, 220);
    public static final Color BUTTON_BG = new Color(0, 0, 0, 180);

    public static final Font MENU_TITLE_FONT = new Font("Serif", Font.BOLD, 72);
    public static final Font TITLE_FONT = new Font("Serif", Font.BOLD, 48);
    public static final Font SUBTITLE_FONT = new Font("Arial", Font.ITALIC, 18);
    public static final Font BUTTON_FONT = new Font("Arial", Font.BOLD, 20);
    public static final Font HUD_FONT = new Font("Arial", Font.BOLD, 16);
}