package ie.spectre.game;
public class GameSettings {

    public static final String MALE_CHARACTER = "Male";
    public static final String FEMALE_CHARACTER = "Female";
    public static final String[] AVAILABLE_CHARACTERS = {MALE_CHARACTER, FEMALE_CHARACTER};
    public static final String EASY = "EASY";
    public static final String MEDIUM = "MEDIUM";
    public static final String HARD = "HARD";

    // ============================================
    // DIFFICULTY SETTINGS
    // ===========================================
    // Possible values: "EASY", "MEDIUM", "HARD"
    // This determines which background image is shown and AI bot difficulty
    public static String difficulty = EASY;

    // ============================================
    // SOUND SETTINGS
    // ============================================
    public static int volume = 50;              // Volume level from 0 to 100
    public static boolean soundEnabled = true;  // Toggle sound on/off

    // ============================================
    // CHARACTER SELECTIONS
    // ============================================
    // Stores which character each player has selected
    public static String player1Character = MALE_CHARACTER;
    public static String player2Character = FEMALE_CHARACTER;

    // ============================================
    // AI BOT SETTINGS
    // ============================================
    // These values change based on difficulty level
    public static int friendlyBots = 1;    // AI teammates on player's side
    public static int ghostEnemies = 1;     // Ghost opponents

    // ============================================
    // SCREEN SETTINGS
    // ============================================
    public static int screenWidth = 1366;   // Game window width
    public static int screenHeight = 768;    // Game window height

    // ============================================
    // LEVEL SYSTEM (For gameplay progression)
    // ============================================
    public static int level = 1;             // Current game level
    public static int ghostSpeed = 2;        // Speed of ghost enemies

    // ============================================
    // MAP SETTINGS (For level/map selection)
    // ============================================
    // Stores the path to the current map image
    // Default: Abandoned House map (Easy difficulty)
    public static String currentMapPath = "/Maps/abandonedhosp.png";

    public static String[] getUpFramePaths(String characterName) {
        return isFemaleCharacter(characterName)
                ? new String[]{"/Players/up1_p2.png", "/Players/up2_p2.png", "/Players/up3_p2.png", "/Players/up4_p2.png"}
                : new String[]{"/Players/up1_p1.png", "/Players/up2_p1.png", "/Players/up3_p1.png", "/Players/up4_p1.png"};
    }

    public static String[] getDownFramePaths(String characterName) {
        return isFemaleCharacter(characterName)
                ? new String[]{"/Players/down1_p2.png", "/Players/down2_p2.png", "/Players/down3_p2.png", "/Players/down4_p2.png"}
                : new String[]{"/Players/down1_p1.png", "/Players/down2_p1.png", "/Players/down3_p1.png", "/Players/down4_p1.png"};
    }

    public static String[] getLeftFramePaths(String characterName) {
        return isFemaleCharacter(characterName)
                ? new String[]{"/Players/left1_p2.png", "/Players/left2_p2.png", "/Players/left3_p2.png", "/Players/left4_p2.png"}
                : new String[]{"/Players/left1_p1.png", "/Players/left2_p1.png", "/Players/left3_p1.png", "/Players/left4_p1.png"};
    }

    public static String[] getRightFramePaths(String characterName) {
        return isFemaleCharacter(characterName)
                ? new String[]{"/Players/right1_p2.png", "/Players/right2_p2.png", "/Players/right3_p2.png", "/Players/right4_p2.png"}
                : new String[]{"/Players/right1_p1.png", "/Players/right2_p1.png", "/Players/right3_p1.png", "/Players/right4_p1.png"};
    }

    public static String getPlayerSelectionText(int playerNumber) {
        return "Player " + playerNumber + ": " + getCharacterName(playerNumber);
    }

    public static String getPlayerCharacterLabel(int playerNumber) {
        return "P" + playerNumber + " - " + getCharacterName(playerNumber);
    }

    private static String getCharacterName(int playerNumber) {
        String characterName = playerNumber == 1 ? player1Character : player2Character;
        if (characterName == null || characterName.equalsIgnoreCase("None")) {
            return MALE_CHARACTER;
        }
        return characterName;
    }

    private static boolean isFemaleCharacter(String characterName) {
        return FEMALE_CHARACTER.equalsIgnoreCase(characterName);
    }

    /**
     * Increases the game level and adjusts difficulty accordingly.
     * When level increases:
     * - More ghosts appear (based on current level)
     * - Ghosts move faster (based on current level)
     */
    public static void increaseLevel() {

        level++;

        // Increase difficulty based on level
        ghostEnemies = 1 + level;      // More ghosts spawn as level increases
        ghostSpeed = 2 + level;        // Ghosts move faster as level increases

        System.out.println("LEVEL UP --> Level: " + level);
    }
}
