package model;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.*;

public class Sound {

    public static boolean soundOff = false;

    public static void btn() {
        try {
            // Open an audio input stream.
            File f = new File("src/main/resources/button_click.wav");
            // URL url = this.getClass().getClassLoader().getResource("gameover.wav");
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(f);
            // Get a sound clip resource.
            Clip clip = AudioSystem.getClip();
            // Open audio clip and load samples from the audio input stream.
            clip.open(audioIn);
            clip.start();
        } catch (UnsupportedAudioFileException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    public static void warning() {
        try {
            // Open an audio input stream.
            File f = new File("src/main/resources/warning.wav");
            // URL url = this.getClass().getClassLoader().getResource("gameover.wav");
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(f);
            // Get a sound clip resource.
            Clip clip = AudioSystem.getClip();
            // Open audio clip and load samples from the audio input stream.
            clip.open(audioIn);
            clip.start();
        } catch (UnsupportedAudioFileException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    public static void GameFinished() {
        try {

            File f = new File("src/main/resources/button_click.wav");
            // URL url = this.getClass().getClassLoader().getResource("gameover.wav");
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(f);
            // Get a sound clip resource.
            Clip clip = AudioSystem.getClip();
            // Open audio clip and load samples from the audio input stream.
            clip.open(audioIn);
            clip.start();
        } catch (UnsupportedAudioFileException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (LineUnavailableException e) {
            e.printStackTrace();
        }
    }

}
