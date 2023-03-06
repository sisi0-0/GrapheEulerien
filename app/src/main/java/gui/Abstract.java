package gui;

import java.awt.*;
import java.io.File;

public class Abstract {
    public static Font textFont = loadFont1();
    public static Font textFont2 = loadFont2();
    public static Font titleFont1 = loadTitleFont();

    public static Color appColor = new Color(68, 60, 104); // rgb(37, 23, 73)
    public static Color textColor = new Color(238, 238, 238); // rgb(255, 251, 235)
    public static Color titleColor; // rgb(38, 49, 89)
    public static Color btnHoverColor;

    public static int WIDTH = 1000;
    public static int HEIGHT = 800;

    public static int titleSize = 80;
    public static int btnSize = 27;

    private static Font loadFont1() {
        try {
            // create the font to use. Specify the size!
            Font customFont = Font
                    .createFont(Font.TRUETYPE_FONT, new File("src/main/resources/TheWildBreathOfZelda-15Lv.ttf"))
                    .deriveFont(12f);
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            System.out.println("FOOOOOOOOONT");
            // register the font
            ge.registerFont(customFont);
            return customFont;

        } catch (Exception e) {
            return new Font("Montserrat", Font.BOLD, 12);
        }
    }

    private static Font loadTitleFont() {
        try {
            Font customFont = Font
                    .createFont(Font.TRUETYPE_FONT, new File("src/main/resources/TheWildBreathOfZelda-15Lv.ttf"))
                    .deriveFont(80f);
            return customFont;
            // AncientModernTales-a7Po //TheWildBreathOfZelda-15Lv
            // //OldSchoolAdventures-42j9
            // Anglocelestial-Z2qq
            // AnglocelestialBold
            // AnglocelestialBoldItalic
            // AnglocelestialItalic
            // FantasyClipart-ZEGZ
            // FourthEditionDings-82j0
            // Gamingdice-Brz3
            // Gamingdicestandard-8532
            // Pixelbroidery-0n0G
        } catch (Exception e) {
            return new Font("Montserrat", Font.BOLD, 80);
        }
    }

    private static Font loadFont2() {
        try {
            // create the font to use. Specify the size!
            Font customFont = Font
                    .createFont(Font.TRUETYPE_FONT, new File("src/main/resources/AncientModernTales-a7Po.ttf"))
                    .deriveFont(12f);
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            System.out.println("FOOOOOOOOONT");
            // register the font
            ge.registerFont(customFont);
            return customFont;

        } catch (Exception e) {
            return new Font("Montserrat", Font.BOLD, 12);
        }
    }

}
