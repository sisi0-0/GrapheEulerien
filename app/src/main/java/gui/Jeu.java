package gui;

import java.io.File;
import java.io.IOException;

import java.net.URISyntaxException;
import java.net.URL;
import javax.swing.*;

import model.Court;
import model.Database;

import java.awt.*;

public class Jeu extends JFrame {
    GrapheG grapheTmp;
    private JPanel panel;
    private JPanel navBar;
    private JPanel bottomBar;
    private Court court;
    private JLabel nomP, pointP;
    private JButton abandon, annuler, indice, recommencer;

    public Jeu(View view, int nbplayer, int nbSommets, boolean oriente, Database data)
            throws IOException, URISyntaxException {

        this.court = new Court(nbplayer, nbSommets, oriente, data); // init court

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("GAME");
        this.setMinimumSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));

        // ----------------------Container pane------------------
        this.panel = new JPanel();
        this.panel.setBackground(Abstract.appColor);

        // -----------------navbar ---------------------

        nomP = new JLabel(court.getPlayerI(0).getNom());// data.getUserInfo().get("pseudo")
        nomP.setFont(Abstract.textFontpix);
        nomP.setForeground(Abstract.textColor);

        pointP = new JLabel(data.getUserInfo().get("nbr_indice"));// Integer.toString(court.getPlayerI(0).getScore())
        pointP.setFont(Abstract.textFont2);
        pointP.setForeground(Abstract.textColor);// new Color(245, 237, 206)

        // ------------------------bottomPart -------------------------

        abandon = Abstract.createbuttonJeu("Abandon", "");// "src/main/resources/abandon.png"
        // abandon.setFont(new Font("Courier", Font.BOLD, 20));
        // abandon.setBackground(new Color(238, 238, 238));
        URL resource = getClass().getClassLoader().getResource("retour.png");
        if (resource == null) {
            throw new IllegalArgumentException("file not found!");
        } else {
            // return new File(resource.getFile());
            new File(resource.toURI());
            System.out.println("YAAAY file");
        }
        // Image img = ImageIO.read(getClass().getResource("./Ressources/abandon.png"));
        // Icon icon = new
        // ImageIcon(getClass().getResource("./Ressources/abandon.png"));
        // Icon icon = new
        // ImageIcon("C:/Users/larei/Downloads/2022-al1-gb/app/src/main/Ressources/abandon.png");
        // abandon.setIcon(icon);

        annuler = Abstract.createbuttonJeu("Annuler", "");
        // annuler = new JButton("Annuler");
        // annuler.setFont(new Font("Courier", Font.BOLD, 20));
        // annuler.setBackground(new Color(238, 238, 238));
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

        recommencer = Abstract.createbuttonJeu("Recommencer", "");
        // recommencer.setFont(new Font("Courier", Font.BOLD, 20));
        // recommencer.setBackground(new Color(238, 238, 238));
        // Icon icon = new ImageIcon("./Ressources/recommencer.png");
        // recommencer.setIcon(icon);
        recommencer.addActionListener(e -> {
            System.out.println("recommencer");
            court.recommencer();
            repaint();
        });
        indice = Abstract.createbuttonJeu("Indice", "");
        // indice.setFont(new Font("Courier", Font.BOLD, 20));
        // indice.setBackground(new Color(238, 238, 238));
        // Icon icon = new ImageIcon("./Ressources/indice.png");
        // indice.setIcon(icon);

        c.gridx++;
        this.bottomBar.add(indice, c);
        // ------------ un panel tomporaire ------------
        grapheTmp = new GrapheG(Abstract.WIDTH, Abstract.HEIGHT - 20 - (navBar.getPreferredSize().height * 2), court);
        this.addMouseListener(grapheTmp);
        this.addMouseMotionListener(grapheTmp);

        c.gridx = 0;
        c.gridy = 0;
        c.fill = GridBagConstraints.VERTICAL;
        c.insets = new Insets(0, 0, 0, 0);
        this.getContentPane().add(navBar, c);
        c.gridy++;
        this.getContentPane().add(grapheTmp, c);
        c.gridy++;
        this.getContentPane().add(bottomBar, c);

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
            Jeu.this.dispose();
            view.setVisible(true);
            grapheTmp.stopTimer();
        });

        addElementsNav();
        addElements();
        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize(); // pour mettre au centre de l'ecrant
        this.setLocation(dim.width / 2 - this.getSize().width / 2,
                dim.height / 2 - this.getSize().height / 2 - 50);

    }

    @Override
    public void paint(Graphics arg0) {
        // this.nomP.setText(court.getPlayerI(0).getNom());
        this.pointP.setText(Integer.toString(court.getPlayerI(0).getScore()));
        super.paint(arg0);
    }

    private void addElements() {
        this.panel.setLayout(new GridBagLayout());
        this.panel.setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.VERTICAL;
        c.gridx = 0;
        c.gridy = 0;
        c.insets = new Insets(-100, 0, 0, 0);
        this.panel.add(navBar, c);
        c.insets = new Insets(0, 0, 0, 0);
        c.gridy++;
        this.panel.add(grapheTmp, c);

        c.gridy++;
        this.panel.add(bottomBar, c);
        this.setContentPane(panel);
    }

    private void addElementsNav() {
        navBar = new JPanel();
        navBar.setPreferredSize(new Dimension(Abstract.WIDTH, 80));
        navBar.setBackground(Abstract.appColor);
        this.navBar.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(0, 100, 0, 100);
        c.gridx = 0;
        c.gridy = 0;
        this.navBar.add(nomP, c);
        c.gridx++;
        this.navBar.add(pointP, c);
    }

    private void addElementsbottom() {
        bottomBar = new JPanel();
        bottomBar.setPreferredSize(new Dimension(Abstract.WIDTH, 80));
        bottomBar.setBackground(Abstract.appColor);
        this.bottomBar.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(0, 40, 0, 40);
        c.gridx = 0;
        c.gridy = 0;
        this.bottomBar.add(abandon, c);
        c.gridx++;
        this.bottomBar.add(annuler, c);
        c.gridx++;
        this.bottomBar.add(recommencer, c);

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

    public JPanel getPanel() {
        return this.panel;
    }

}
