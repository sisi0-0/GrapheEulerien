package gui;

import java.awt.Color;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import java.net.URISyntaxException;
import java.net.URL;
import javax.swing.*;

import model.Court;

import java.awt.*;

public class Jeu extends JFrame {
    GrapheG g;
    private JPanel panel;
    private JPanel navBar;
    private JPanel bottomBar;
    private GridBagConstraints c;
    private Court court;

    public Jeu(int width, int height, int nb) throws IOException, URISyntaxException {

        this.court = new Court(nb);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("GAME");
        this.setMinimumSize(new Dimension(width, height));

        // ----------------------Container pane------------------
        this.panel = new JPanel();
        this.panel.setBackground(Color.WHITE);
        this.panel.setLayout(new GridBagLayout());
        c = new GridBagConstraints();

        this.setContentPane(panel);

        // -----------------navbar ---------------------

        navBar = new JPanel();
        navBar.setPreferredSize(new Dimension(width, 80));
        navBar.setBackground(new Color(88, 40, 127));
        this.navBar.setLayout(new GridBagLayout());
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(0, 100, 0, 100);

        JLabel nomP = new JLabel(court.getPlayerI(0).getNom());
        nomP.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 35));
        nomP.setForeground(new Color(245, 237, 206));
        c.gridx = 0;
        c.gridy = 0;
        this.navBar.add(nomP, c);

        JLabel pointP = new JLabel(Integer.toString(court.getPlayerI(0).getScore()));
        pointP.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 35));
        pointP.setForeground(new Color(245, 237, 206));
        c.gridx++;
        this.navBar.add(pointP, c);

        // ------------------------bottomPart -------------------------
        c.insets = new Insets(0, 40, 0, 40);
        bottomBar = new JPanel();
        bottomBar.setPreferredSize(new Dimension(width, 80));
        bottomBar.setBackground(new Color(88, 40, 127));
        this.bottomBar.setLayout(new GridBagLayout());

        JButton retour = new JButton("Retour");
        retour.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        URL resource = getClass().getClassLoader().getResource("retour.png");
        if (resource == null) {
            throw new IllegalArgumentException("file not found!");
        } else {

            // failed if files have whitespaces or special characters
            // return new File(resource.getFile());

            new File(resource.toURI());
            System.out.println("YAAAY");
        }
        // Image img = ImageIO.read(getClass().getResource("./Ressources/retour.png"));
        // Icon icon = new ImageIcon(getClass().getResource("./Ressources/retour.png"));
        // Icon icon = new
        // ImageIcon("C:/Users/larei/Downloads/2022-al1-gb/app/src/main/Ressources/retour.png");
        // retour.setIcon(icon);
        retour.addActionListener(e -> {
            System.out.println("retour");
            // dispose();
        });
        c.gridx = 0;
        c.gridy = 0;
        this.bottomBar.add(retour, c);

        JButton annuler = new JButton("Annuler");
        annuler.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        // annuler.setPreferredSize(new Dimension(200, 30));
        // Icon icon = new ImageIcon("./Ressources/pause.png");
        // // new ImageIcon("../Ressources/pause.png");
        // // new ImageIcon(getClass().getResource("logoo.png"));
        // annuler.setIcon(icon);
        annuler.addActionListener(e -> {
            System.out.println("annuler");
            // dispose();
        });
        c.gridx++;
        this.bottomBar.add(annuler, c);

        JButton recommencer = new JButton("Recommencer");
        recommencer.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        // Icon icon = new ImageIcon("./Ressources/recommencer.png");
        // recommencer.setIcon(icon);
        recommencer.addActionListener(e -> {
            System.out.println("recommencer");
            // dispose();
        });
        c.gridx++;
        this.bottomBar.add(recommencer, c);

        JButton indice = new JButton("Indice");
        indice.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        // Icon icon = new ImageIcon("./Ressources/indice.png");
        // indice.setIcon(icon);
        indice.addActionListener(e -> {
            System.out.println("indice");
            // dispose();
        });
        c.gridx++;
        this.bottomBar.add(indice, c);
        // ------------ un panel tomporaire ------------
        JPanel grapheTmp = new JPanel();
        grapheTmp.setPreferredSize(new Dimension(width, height - 20 - (navBar.getPreferredSize().height * 2)));
        grapheTmp.setBackground(Color.WHITE);
        // this.addMouseListener(g);
        // this.addMouseMotionListener(g);

        // c.fill = GridBagConstraints.HORIZONTAL;
        c.gridx = 0;
        c.gridy = 0;
        c.fill = GridBagConstraints.VERTICAL;
        c.insets = new Insets(0, 0, 0, 0);
        this.getContentPane().add(navBar, c);
        c.gridy++;
        this.getContentPane().add(grapheTmp, c);
        c.gridy++;
        this.getContentPane().add(bottomBar, c);

        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize(); // pour mettre au centre de l'ecrant
        this.setLocation(dim.width / 2 - this.getSize().width / 2,
                dim.height / 2 - this.getSize().height / 2 - 50);

    }

    // public static void main(String[] args) {
    // try {
    //
    // Jeu j = new Jeu(1000, 800, 1);
    // j.pack();
    // j.setVisible(true);
    //
    // EventQueue.invokeLater(() -> {
    // j.setVisible(true);
    // });
    // } catch (Exception e) {
    // e.printStackTrace();
    // JOptionPane.showMessageDialog(null, "This Window is not available right
    // now.");
    // }
    // }

    public JPanel getPanel() {
        return this.panel;
    }

}
