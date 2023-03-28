package gui;

import java.awt.*;
import java.io.File;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import java.awt.event.*;
import javax.swing.border.Border;

public class Abstract {
    public static Font titleFont1 = loadTitleFont();
    public static Font textFont1 = loadFont1();
    public static Font textFont2 = loadFont2();
    public static Font textFontG = loadFontG();
    public static Font textFontS = loadFont2();
    public static Font textFontNum = loadFontNum();
    public static Font textFontpix = loadFontPix();
    public static Font textFontFantasy = loadFontFantasy();
    public static Font textFontCelestial = loadFontCelestial();
    public static Font textFontheral = loadFontHeral();
    public static Color appColor = new Color(0, 8, 20); // (68, 60, 104) //(37, 23, 73)
    public static Color textColor = new Color(255, 195, 0); // (255, 251, 235) //(238, 238, 238)
    public static Color titleColor = new Color(255, 214, 10); // (255, 251, 235)
    public static Color btnColor = new Color(0, 29, 61); // (38, 49, 89)
    public static Color btnHColorHover;
    public static int WIDTH = 1000;
    public static int HEIGHT = 800;
    public static int titleSize = 90;
    public static int textSize = 30;
    public static File fileSoundOn = new File("src/main/resources/sonOn.png");
    public static Icon iconSoundOn = new ImageIcon(fileSoundOn.getAbsolutePath());
    public static File fileSoundOff = new File("src/main/resources/sonOff.png");
    public static Icon iconSoundOff = new ImageIcon(fileSoundOff.getAbsolutePath());
    public static Icon iconRetour = new ImageIcon(new File("src/main/resources/retour.png").getAbsolutePath());

    // AncientModernTales-a7Po
    // TheWildBreathOfZelda-15Lv
    // OldSchoolAdventures-42j9
    // Anglocelestial-Z2qq
    // AnglocelestialBold
    // AnglocelestialBoldItalic
    // AnglocelestialItalic
    // FantasyClipart-ZEGZ //des animaux
    // FourthEditionDings-82j0 //sabres
    // Gamingdice-Brz3 // des dés
    // Gamingdicestandard-8532
    // Pixelbroidery-0n0G
    public static Font loadFontBtn() {
        try {
            Font customFont = Font
                    .createFont(Font.TRUETYPE_FONT, new File("src/main/resources/Pixelbroidery-0n0G.ttf"))
                    .deriveFont(12f);
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(customFont);
            // return new Font("Montserrat", Font.BOLD, 10);
            return customFont;
        } catch (Exception e) {
            return new Font("Montserrat", Font.BOLD, 10);
        }
    }

    private static Font loadTitleFont() {
        try {
            Font customFont = Font
                    .createFont(Font.TRUETYPE_FONT, new File("src/main/resources/AnglocelestialBoldItalic.ttf"))
                    .deriveFont(100f);
            return customFont;
        } catch (Exception e) {
            return new Font("Montserrat", Font.BOLD, 80);
        }
    }

    private static Font loadFont1() {
        try {
            // create the font to use. Specify the size!
            Font customFont = Font
                    .createFont(Font.TRUETYPE_FONT, new File("src/main/resources/TheWildBreathOfZelda-15Lv.ttf"))
                    .deriveFont(25f);
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(customFont);
            return customFont;
        } catch (Exception e) {
            return new Font("Montserrat", Font.BOLD, 30);
        }
    }

    private static Font loadFont2() {
        try {
            // create the font to use. Specify the size!
            Font customFont = Font
                    .createFont(Font.TRUETYPE_FONT, new File("src/main/resources/AncientModernTales-a7Po.ttf"))
                    .deriveFont(30f);
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            // register the font
            ge.registerFont(customFont);
            return customFont;
        } catch (Exception e) {
            return new Font("Montserrat", Font.BOLD, 30);
        }
    }

    private static Font loadFontG() {
        try {
            Font customFont = Font
                    .createFont(Font.TRUETYPE_FONT, new File("src/main/resources/AnglocelestialBold.ttf"))
                    .deriveFont(30f);
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(customFont);
            return customFont;
        } catch (Exception e) {
            return new Font("Montserrat", Font.BOLD, 30);
        }
    }


    private static Font loadFontNum() {
        try {
            Font customFont = Font
                    .createFont(Font.TRUETYPE_FONT, new File("src/main/resources/Gamingdicestandard-8532.ttf"))
                    .deriveFont(20f);
            return customFont;
        } catch (Exception e) {
            return new Font("Montserrat", Font.BOLD, 30);
        }
    }

    private static Font loadFontPix() {
        try {
            Font customFont = Font
                    .createFont(Font.TRUETYPE_FONT, new File("src/main/resources/Pixelbroidery-0n0G.ttf"))
                    .deriveFont(40f);
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(customFont);
            return customFont;
        } catch (Exception e) {
            return new Font("Montserrat", Font.BOLD, 40);
        }
    }

    private static Font loadFontCelestial() {
        try {
            Font customFont = Font
                    .createFont(Font.TRUETYPE_FONT, new File("src/main/resources/CelestialBold-01Kv.ttf"))
                    .deriveFont(30f);
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(customFont);
            return customFont;
        } catch (Exception e) {
            return new Font("Montserrat", Font.BOLD, 30);
        }
    }

    private static Font loadFontFantasy() {
        try {
            Font customFont = Font
                    .createFont(Font.TRUETYPE_FONT, new File("src/main/resources/FantasyClipart-ZEGZ.ttf"))
                    .deriveFont(45f);
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(customFont);
            return customFont;
        } catch (Exception e) {
            return new Font("Montserrat", Font.BOLD, 45);
        }
    }

    private static Font loadFontHeral() {
        try {
            Font customFont = Font
                    .createFont(Font.TRUETYPE_FONT, new File("src/main/resources/HeraldicCrests-YE5a.ttf"))
                    .deriveFont(30f);
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(customFont);
            return customFont;
        } catch (Exception e) {
            return new Font("Montserrat", Font.BOLD, 30);
        }
    }

    public static JLabel getDecoDragon() {
        JLabel text = new JLabel("II  II  II  II ");
        text.setFont(textFontFantasy);

        text.setForeground(Color.WHITE);

        return text;
    }

    public static JButton createbutton(String text) {
        JButton btn = new JButton(text);
        btn.setForeground(Abstract.textColor);
        btn.setFont(Abstract.textFontG);
        btn.setBackground(Abstract.btnColor);
        btn.setHorizontalAlignment(JButton.CENTER);
        btn.setBorder(new RoundedBorder(20));
        btn.setPreferredSize(new Dimension(350, 60));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                btn.setBackground(appColor);
            }

            public void mouseExited(MouseEvent evt) {
                btn.setBackground(Abstract.btnColor);
            }
        });
        return btn;
    }

    public static JButton createbuttonJeu(String text, String url) {
        JButton btn = new JButton(text);
        btn.setForeground(Abstract.textColor);
        btn.setHorizontalAlignment(JButton.CENTER);
        if (url != "") {
            System.out.println("urlllll ");
            Icon icon = new ImageIcon(url);
            btn.setIcon(icon);
        } else {
            btn.setPreferredSize(new Dimension(150, 30));
            btn.setBackground(Abstract.btnColor);// new Color(238, 238, 238)
        }
        btn.setBorder(new RoundedBorder(10));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                btn.setBackground(new Color(0, 8, 20));
            }

            public void mouseExited(MouseEvent evt) {
                btn.setBackground(Abstract.btnColor);
            }
        });
        return btn;
    }

    public static JButton createbuttonJeu2(String url) {
        JButton btn = new CircleButton(url, "");
        return btn;
    }

    static class RoundedBorder implements Border {
        private int r;

        RoundedBorder(int r) {
            this.r = r;
        }

        public Insets getBorderInsets(Component c) {
            return new Insets(this.r + 1, this.r + 1, this.r + 2, this.r);
        }

        public boolean isBorderOpaque() {
            return true;
        }

        public void paintBorder(Component c, Graphics g, int x, int y,
                int width, int height) {
            g.drawRoundRect(x, y, width - 1, height - 1, r, r);
        }
    }

    public static class CircleButton extends JButton {
        Color btnC;

        public CircleButton(String url, String txt) {
            super(txt);
            this.setBackground(appColor);
            if (url != "") {
                File file = new File(url);
                setIcon(new ImageIcon(file.getAbsolutePath()));
            }

            setFocusable(false);
            btnC = appColor;
            Dimension size = getPreferredSize();
            size.width = size.height = Math.max(size.width, size.height);
            setPreferredSize(size);
            setContentAreaFilled(false);
            this.addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent evt) {
                    btnC = btnColor;
                }

                public void mouseExited(MouseEvent evt) {
                    btnC = appColor;
                }
            });
        }

        protected void paintComponent(Graphics g) {
            g.setColor(btnC);
            g.fillOval(0, 0, getSize().width - 1, getSize().height - 1);
            super.paintComponent(g);
        }

        protected void paintBorder(Graphics g) {
            g.setColor(textColor);
            g.drawOval(0, 0, getSize().width - 1, getSize().height - 1);
        }
        
    }
    public static Font changeSizeFontG(int width) {
        int textSize=(int)Math.round(width*0.03);
        try {
            Font customFont = Font
                    .createFont(Font.TRUETYPE_FONT, new File("src/main/resources/AnglocelestialBold.ttf"))
                    .deriveFont((float)textSize);
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(customFont);
            return customFont;

        } catch (Exception e) {
            return new Font("Montserrat", Font.BOLD, textSize);
        }
    }
    public static Font changeSizeTitleFont(int width){
        int textSize=(int)Math.round(width*0.08);
        try {
            Font customFont = Font
                    .createFont(Font.TRUETYPE_FONT, new File("src/main/resources/AnglocelestialBoldItalic.ttf"))
                    .deriveFont((float)textSize);
            return customFont;
        } catch (Exception e) {
            return new Font("Montserrat", Font.BOLD, textSize);
        }
    
    }
    public static Font changeSizeFontFantasy(int width) {
    	int textSize=(int)Math.round(width*0.045);
    	try {
            Font customFont = Font
                    .createFont(Font.TRUETYPE_FONT, new File("src/main/resources/FantasyClipart-ZEGZ.ttf"))
                    .deriveFont((float)textSize);
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(customFont);
            return customFont;
        } catch (Exception e) {
            return new Font("Montserrat", Font.BOLD, textSize);
        }
    }
    public static Font changeSizeFontPix(int width) {
    	int textSize=(int)Math.round(width*0.04);

    	try {
            Font customFont = Font
                    .createFont(Font.TRUETYPE_FONT, new File("src/main/resources/Pixelbroidery-0n0G.ttf"))
                    .deriveFont((float)textSize);
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(customFont);
            return customFont;
        } catch (Exception e) {
            return new Font("Montserrat", Font.BOLD, textSize);
        }
    	
    }
    public static Font changeSizeTextFont2(int width) {
    	int textSize=(int)Math.round(width*0.03);
    	try {
            // create the font to use. Specify the size!
            Font customFont = Font
                    .createFont(Font.TRUETYPE_FONT, new File("src/main/resources/AncientModernTales-a7Po.ttf"))
                    .deriveFont((float)textSize);
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            // register the font
            ge.registerFont(customFont);
            return customFont;

        } catch (Exception e) {
            return new Font("Montserrat", Font.BOLD, textSize);
        }
    	
    }
    
}

