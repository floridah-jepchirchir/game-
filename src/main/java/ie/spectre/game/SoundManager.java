package ie.spectre.game;
import javax.sound.sampled.*;
import java.io.IOException;
import java.net.URL;

/**
 * SoundManager handles looping menu background sound.
 */
public class SoundManager {

    private static Clip backgroundClip;

    /**
     * Plays looping background music for the menu.
     */
    public static void playMenuMusic(String resourcePath) {
        stopMenuMusic();

        // If sound is disabled in settings, do not play anything
        if (!GameSettings.soundEnabled) {
            System.out.println("Sound is disabled in settings");
            return;
        }

        try {
            URL soundURL = SoundManager.class.getResource(resourcePath);

            if (soundURL == null) {
                System.out.println("❌ Sound file not found: " + resourcePath);
                return;
            }

            System.out.println("✅ Sound file found: " + soundURL.getPath());

            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(soundURL);

            // Print audio format info
            AudioFormat format = audioInputStream.getFormat();
            System.out.println("   Audio format: " + format.getEncoding());
            System.out.println("   Sample rate: " + format.getSampleRate() + " Hz");

            backgroundClip = AudioSystem.getClip();
            backgroundClip.open(audioInputStream);

            setVolume(backgroundClip, GameSettings.volume);
            backgroundClip.loop(Clip.LOOP_CONTINUOUSLY);
            backgroundClip.start();

            System.out.println("✅ Sound is now playing!");

        } catch (UnsupportedAudioFileException e) {
            System.out.println("❌ Unsupported audio format!");
            System.out.println("   Your file must be PCM WAV format");
            System.out.println("   Error: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("❌ IO Error: " + e.getMessage());
        } catch (LineUnavailableException e) {
            System.out.println("❌ Audio line unavailable: " + e.getMessage());
        }
    }

    /**
     * Stops the current menu music if it is already playing.
     */
    public static void stopMenuMusic() {
        if (backgroundClip != null) {
            backgroundClip.stop();
            backgroundClip.close();
            backgroundClip = null;
        }
    }

    /**
     * Updates the menu music volume when the slider changes.
     */
    public static void updateBackgroundVolume() {
        if (backgroundClip != null && backgroundClip.isOpen()) {
            setVolume(backgroundClip, GameSettings.volume);
        }
    }

    /**
     * Sets sound volume using a 0 to 100 scale.
     */
    private static void setVolume(Clip clip, int volumePercent) {
        try {
            FloatControl gainControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);

            if (volumePercent <= 0) {
                gainControl.setValue(gainControl.getMinimum());
                return;
            }

            float min = gainControl.getMinimum();
            float max = gainControl.getMaximum();
            float range = max - min;
            float gain = min + (range * (volumePercent / 100.0f));
            gainControl.setValue(gain);
        } catch (IllegalArgumentException e) {
            System.out.println("Volume control not supported.");
        }
    }
}
