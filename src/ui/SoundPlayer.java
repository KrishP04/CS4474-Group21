package ui;

import javax.sound.sampled.*;
import java.awt.*;
import java.io.File;

public class SoundPlayer {

    public static void playSound(String path, boolean enabled) {
        if (!enabled) {
            return;
        }

        try {
            File soundFile = new File(path);
            if (!soundFile.exists()) {
                Toolkit.getDefaultToolkit().beep();
                return;
            }

            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(soundFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            clip.start();
        } catch (Exception e) {
            Toolkit.getDefaultToolkit().beep();
        }
    }

    public static void playCorrect(boolean enabled) {
        playSound("assets/sounds/correct.wav", enabled);
    }

    public static void playWrong(boolean enabled) {
        playSound("assets/sounds/wrong.wav", enabled);
    }

    public static void playHint(boolean enabled) {
        playSound("assets/sounds/hint.wav", enabled);
    }

    public static void playCelebrate(boolean enabled) {
        playSound("assets/sounds/celebrate.wav", enabled);
    }
}