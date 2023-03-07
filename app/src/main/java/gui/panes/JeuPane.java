package gui.panes;

import java.io.File;
import java.io.IOException;

import java.net.URISyntaxException;
import java.net.URL;
import javax.swing.*;

import gui.Abstract;
import gui.GrapheG;
import gui.View;
import model.Court;
import model.Database;

import java.awt.*;

public class JeuPane extends JPanel {

    GrapheG g;
    private JPanel navBar;
    private JPanel bottomBar;
    private GridBagConstraints c;
    private Court court;
    private JLabel nomP, pointP;
    private JButton abandon, annuler, indice, recommencer;

    public JeuPane(View view, int nbplayer, int nbSommets, boolean oriente, Database data) {

        this.court = new Court(nbplayer, nbSommets, oriente, data); // init court

        // ----------------------Container pane------------------
        this.setBackground(Color.WHITE);
        this.setLayout(new GridBagLayout());
        c = new GridBagConstraints();

        // -----------------navbar ---------------------

        navBar = new JPanel();
        navBar.setPreferredSize(new Dimension(Abstract.WIDTH, 80));
        navBar.setBackground(new Color(68, 60, 104));
        this.navBar.setLayout(new GridBagLayout());
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(0, 100, 0, 100);

        nomP = new JLabel(court.getPlayerI(0).getNom());
        nomP.setFont(new Font("Courier", Font.BOLD, 35));
        nomP.setForeground(new Color(238, 238, 238));
        c.gridx = 0;
        c.gridy = 0;
        this.navBar.add(nomP, c);

        pointP = new JLabel(Integer.toString(court.getPlayerI(0).getScore()));
        pointP.setFont(new Font("Courier", Font.BOLD, 35));
        pointP.setForeground(new Color(238, 238, 238));// new Color(245, 237, 206)
        c.gridx++;
        this.navBar.add(pointP, c);

        // ------------------------bottomPart -------------------------
        c.insets = new Insets(0, 40, 0, 40);
        bottomBar = new JPanel();
        bottomBar.setPreferredSize(new Dimension(Abstract.WIDTH, 80));
        bottomBar.setBackground(new Color(68, 60, 104));
        this.bottomBar.setLayout(new GridBagLayout());

        abandon = new JButton("Abandon");
        abandon.setFont(new Font("Courier", Font.BOLD, 20));
        abandon.setBackground(new Color(238, 238, 238));
        // Image img = ImageIO.read(getClass().getResource("./Ressources/abandon.png"));
        // Icon icon = new
        // ImageIcon(getClass().getResource("./Ressources/abandon.png"));
        // Icon icon = new
        // ImageIcon("C:/Users/larei/Downloads/2022-al1-gb/app/src/main/Ressources/abandon.png");
        // abandon.setIcon(icon);

        c.gridx = 0;
        c.gridy = 0;
        this.bottomBar.add(abandon, c);

        annuler = new JButton("Annuler");
        annuler.setFont(new Font("Courier", Font.BOLD, 20));
        annuler.setBackground(new Color(238, 238, 238));
        // Icon icon = new ImageIcon("./Ressources/pause.png");
        // // new ImageIcon("../Ressources/pause.png");
        // // new ImageIcon(getClass().getResource("logoo.png"));
        // annuler.setIcon(icon);
        annuler.addActionListener(e -> {
            System.out.println("annuler");
            court.annuler();
            repaint();
            // dispose();
        });
        c.gridx++;
        this.bottomBar.add(annuler, c);

        recommencer = new JButton("Recommencer");
        recommencer.setFont(new Font("Courier", Font.BOLD, 20));
        recommencer.setBackground(new Color(238, 238, 238));
        // Icon icon = new ImageIcon("./Ressources/recommencer.png");
        // recommencer.setIcon(icon);
        recommencer.addActionListener(e -> {
            System.out.println("recommencer");
            court.recommencer();
            repaint();
        });
        c.gridx++;
        this.bottomBar.add(recommencer, c);

        indice = new JButton("Indice");
        indice.setFont(new Font("Courier", Font.BOLD, 20));
        indice.setBackground(new Color(238, 238, 238));
        // Icon icon = new ImageIcon("./Ressources/indice.png");
        // indice.setIcon(icon);

        c.gridx++;
        this.bottomBar.add(indice, c);
        // ------------ un panel tomporaire ------------
        GrapheG grapheTmp = new GrapheG(Abstract.WIDTH,
                Abstract.HEIGHT - 20 - (navBar.getPreferredSize().height * 2),
                court);
        this.addMouseListener(grapheTmp);
        this.addMouseMotionListener(grapheTmp);

        c.gridx = 0;
        c.gridy = 0;
        c.fill = GridBagConstraints.VERTICAL;
        c.insets = new Insets(0, 0, 0, 0);
        this.add(navBar, c);
        c.gridy++;
        this.add(grapheTmp, c);
        c.gridy++;
        this.add(bottomBar, c);

        indice.addActionListener(e -> {
            System.out.println("indice");
            if (court.indice()) {
                // this.pointP.setText(Integer.toString(court.getPlayerI(0).getScore()));
                grapheTmp.afficheindice();
                repaint();
            } else {
                JOptionPane.showMessageDialog(null, "Vos points sont insuffisants");
            }
        });

        abandon.addActionListener(e -> {
            System.out.println("abandon");
            view.goToMenu();
            // Jeu.this.dispose();
            // view.setVisible(true);
            grapheTmp.stopTimer();
        });

        // Dimension dim = Toolkit.getDefaultToolkit().getScreenSize(); // pour mettre
        // au centre de l'ecrant
        // this.setLocation(dim.width / 2 - this.getSize().width / 2,
        // dim.height / 2 - this.getSize().height / 2 - 50);

    }

    @Override
    public void paint(Graphics arg0) {
        // this.nomP.setText(court.getPlayerI(0).getNom());
        this.pointP.setText(Integer.toString(court.getPlayerI(0).getScore()));
        super.paint(arg0);
    }

    // public static void main(String[] args) {
    // try {
    // Jeu j = new Jeu(1000, 800, 1, 4, false);
    // j.pack();
    // j.setVisible(true);
    //
    // EventQueue.invokeLater(() -> {
    // j.setVisible(true);
    // });
    // } catch (Exception e) {
    // e.printStackTrace();
    // JOptionPane.showMessageDialog(null, "This Window is not available
    // rightnow.");
    // }
    // }

}
