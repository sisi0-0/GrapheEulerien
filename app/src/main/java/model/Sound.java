package model;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineListener;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

import java.io.*;
import java.net.URL;
import java.util.LinkedList;

public class Sound {

    public static boolean soundOff = false;

    private static LinkedList<String> BGM = new LinkedList<String>();
    private static Clip clip;
    private static int currentIndex = 0;
    private static int frameLength = 0;

    public static void btn() {
        try {
            if (!soundOff) {
                File f = new File("src/main/resources/button_click.wav");
                // URL url = this.getClass().getClassLoader().getResource("gameover.wav");
                AudioInputStream audioIn = AudioSystem.getAudioInputStream(f);
                // Get a sound clip resource.
                Clip clip = AudioSystem.getClip();
                // Open audio clip and load samples from the audio input stream.
                clip.open(audioIn);
                clip.start();
            }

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
            if (!soundOff) {
                File f = new File("src/main/resources/warning.wav");
                // URL url = this.getClass().getClassLoader().getResource("gameover.wav");
                AudioInputStream audioIn = AudioSystem.getAudioInputStream(f);
                // Get a sound clip resource.
                Clip clip = AudioSystem.getClip();
                // Open audio clip and load samples from the audio input stream.
                clip.open(audioIn);
                clip.start();
            }
            // Open an audio input stream.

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
            if (!soundOff) {
                File f = new File("src/main/resources/button_click.wav");
                // URL url = this.getClass().getClassLoader().getResource("gameover.wav");
                AudioInputStream audioIn = AudioSystem.getAudioInputStream(f);
                // Get a sound clip resource.
                Clip clip = AudioSystem.getClip();
                // Open audio clip and load samples from the audio input stream.
                clip.open(audioIn);
                clip.start();
            }

        } catch (UnsupportedAudioFileException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    private static void bgMusic(String path) {
        try {
            if (!soundOff) {
                File f = new File(path);
                AudioInputStream audioIn = AudioSystem.getAudioInputStream(f);
                // Get a sound clip resource.
                clip = AudioSystem.getClip();

                // Open audio clip and load samples from the audio input stream.
                clip.open(audioIn);
            }

        } catch (UnsupportedAudioFileException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    public static void iniListofBGM() {
        BGM.add("src/main/resources/Slideshow.wav");
        BGM.add("src/main/resources/Science.wav");
    }

    public static void playMusic() {
        if (clip == null) {
            iniListofBGM();
        }
        bgMusic(BGM.get(0));
        if (!clip.isRunning()) {
            System.out.println("audio play");
            frameLength = clip.getFrameLength();
            clip.setFramePosition(0);
            clip.start();
        }
        clip.addLineListener(new LineListener() {

            @Override
            public void update(LineEvent event) {
                if (event.getFramePosition() == frameLength) {
                    stopMusic();
                    playNextBgm();
                }

            }

        });

    }

    public static void stopMusic() {
        if (clip.isRunning()) {
            clip.stop();
        }
        clip.close();
    }

    public static void playNextBgm() {
        currentIndex = (currentIndex + 1) % BGM.size();
        bgMusic(BGM.get(currentIndex));
        frameLength = clip.getFramePosition();
        clip.start();
    }

    public static void victory() {
        bgMusic("src/main/resources/win.wav");
        clip.start();

    }

    public static void fail() {
        bgMusic("src/main/resources/echec.wav");
        clip.start();
    }

}
