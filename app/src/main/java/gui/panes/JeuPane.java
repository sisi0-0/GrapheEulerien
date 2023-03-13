package gui.panes;

import javax.swing.*;
import gui.Abstract;
import gui.GrapheG;
import gui.View;
import model.Court;
import model.Database;

import java.awt.*;

public class JeuPane extends JPanel {
    GrapheG grapheTmp;
    private JPanel navBar;
    private JPanel bottomBar;
    private Court court;
    private JLabel nomP, pointP;
    private JButton abandon, annuler, indice, recommencer;

    public JeuPane(View view, int nbplayer, int nbSommets, boolean oriente, Database data) {

        this.court = new Court(nbplayer, nbSommets, oriente, data); // init court

        // ----------------------Container pane------------------
        this.setLayout(null);
        this.setBackground(Color.RED);

        // -----------------navbar ---------------------

        nomP = new JLabel(court.getPlayerI(0).getNom());// data.getUserInfo().get("pseudo")
        nomP.setFont(Abstract.textFontpix);
        nomP.setForeground(Abstract.textColor);

        pointP = new JLabel(data.getUserInfo().get("nbr_indice"));// Integer.toString(court.getPlayerI(0).getScore())
        pointP.setFont(Abstract.textFont2);
        pointP.setForeground(Abstract.textColor);// new Color(245, 237, 206)

        // ------------------------bottomPart -------------------------

        abandon = Abstract.createbuttonJeu("Abandon", "");// "src/main/resources/abandon.png"
        // Image img = ImageIO.read(getClass().getResource("./Ressources/abandon.png"));
        // Icon icon = new
        // ImageIcon(getClass().getResource("./Ressources/abandon.png"));
        // Icon icon = new
        // ImageIcon("C:/Users/larei/Downloads/2022-al1-gb/app/src/main/Ressources/abandon.png");
        // abandon.setIcon(icon);

        annuler = Abstract.createbuttonJeu("Annuler", "");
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
        // Icon icon = new ImageIcon("./Ressources/recommencer.png");
        // recommencer.setIcon(icon);
        recommencer.addActionListener(e -> {
            System.out.println("recommencer");
            court.recommencer();
            repaint();
        });
        indice = Abstract.createbuttonJeu("Indice", "");
        // Icon icon = new ImageIcon("./Ressources/indice.png");
        // indice.setIcon(icon);

        // ------------ panel GRAPHE------------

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
            grapheTmp.stopTimer();
        });

        addElementsNav();

        grapheTmp = new GrapheG(Abstract.WIDTH, Abstract.HEIGHT - 170, court); // - 20 -
                                                                               // (navBar.getPreferredSize().height * 2)
        addElementsbottom();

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
        this.setLayout(null);
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.VERTICAL;
        c.gridx = 0;
        c.gridy = 0;
        c.insets = new Insets(0, 0, 0, 0);
        this.add(navBar);
        c.gridy++;
        this.add(grapheTmp);
        this.addMouseListener(grapheTmp);
        this.addMouseMotionListener(grapheTmp);

        c.gridy++;
        this.add(bottomBar);
    }

    private void addElementsNav() {
        navBar = new JPanel();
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
        JLabel deco = new JLabel("99");
        deco.setForeground(Abstract.textColor);
        deco.setFont(Abstract.textFontFantasy);
        // c.gridx++;
        c.insets = new Insets(0, 160, 0, 0);
        this.navBar.add(deco, c);
        this.navBar.setBounds(0, 0, Abstract.WIDTH, 80);
    }

    private void addElementsbottom() {
        bottomBar = new JPanel();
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
        c.gridx++;
        this.bottomBar.add(indice, c);
        this.bottomBar.setBounds(0, Abstract.HEIGHT - 100, Abstract.WIDTH, 80);

    }

}
