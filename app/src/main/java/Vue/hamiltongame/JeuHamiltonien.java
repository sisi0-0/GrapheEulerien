package Vue.hamiltongame;

import java.io.IOException;

import javax.swing.*;

import Abstrait.Abstract;
import Controller.ViewController;
import model.Sound;
import model.hamiltongame.CourtHamilton;

import java.awt.*;

public class JeuHamiltonien extends JPanel {
    GrapheHamiltonienGUI g;
    private JPanel panel;
    private JPanel navBar;
    private JPanel bottomBar;
    private GridBagConstraints c;
    private CourtHamilton court;
    private JLabel nomP, pointP;
    private JButton abandon, valider, recommencer;
    private int level = 1;

    public JeuHamiltonien(ViewController view) {
        this.court = new CourtHamilton(); // init court
        this.setMinimumSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));

        // ----------------------Container pane------------------
        this.setLayout(null);
        this.setBackground(Color.WHITE);
        this.setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));
        c = new GridBagConstraints();

        // -----------------navbar ---------------------

        navBar = new JPanel();
        navBar.setLayout(null);
        navBar.setBounds(0, 0, Abstract.WIDTH, 80);
        navBar.setBackground(Abstract.appColor);
        this.navBar.setLayout(new GridBagLayout());
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(0, 100, 0, 100);

        nomP = Abstract.textJlabel(court.getPlayer().getNom(), 40);
        c.gridx = 0;
        c.gridy = 0;
        this.navBar.add(nomP, c);

        pointP = Abstract.textJlabel(String.valueOf(court.getPlayer().getScore()), 40);
        c.gridx++;
        this.navBar.add(pointP, c);

        // ------------------------bottomPart -------------------------
        c.insets = new Insets(0, 40, 0, 40);
        bottomBar = new JPanel();
        bottomBar.setBackground(Abstract.appColor);
        this.bottomBar.setBounds(0, Abstract.HEIGHT - 115, Abstract.WIDTH, 80);
        this.bottomBar.setLayout(new GridBagLayout());

        abandon = Abstract.createbuttonJeu2("src/main/resources/exit.png", "");
        c.gridx = 0;
        c.gridy = 0;
        this.bottomBar.add(abandon, c);

        valider = Abstract.createbuttonJeu2("", "Valider");
        c.gridx++;
        this.bottomBar.add(valider, c);

        recommencer = Abstract.createbuttonJeu2("src/main/resources/recommencer.png", "");
        c.gridx++;
        this.bottomBar.add(recommencer, c);

        GrapheHamiltonienGUI grapheTmp = new GrapheHamiltonienGUI(Abstract.WIDTH, bottomBar.getY() - navBar.getHeight(), court);

        abandon.addActionListener(e -> {
            Sound.btn();
            System.out.println("abandon");
            view.goToMenu();
            view.setVisible(true);
        });


        valider.addActionListener(e -> {
            Sound.btn();
            court.computePlay();
            court.newStart();
            repaint();
            if (court.endGame()) {
              JOptionPane.showMessageDialog(null, "Bravo vous avez reussi");
              // JeuHamiltonien.this.dispose();
              // view.setVisible(true);
              level++;
              CourtHamilton nextLevel = new CourtHamilton(level);
              this.court = nextLevel;
              grapheTmp.setCourt(nextLevel);
              repaint();
            }
        });

        recommencer.addActionListener(e -> {
            Sound.btn();
            System.out.println("recommencer");
            court.recommencer();
            repaint();
            revalidate();
        });

        // ------------ un panel tomporaire ------------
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

        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize(); // pour mettre au centre de l'ecrant
        this.setLocation(dim.width / 2 - this.getSize().width / 2,
                dim.height / 2 - this.getSize().height / 2 - 50);

    }

    @Override
    public void paint(Graphics arg0) {
        // this.nomP.setText(court.getPlayerI(0).getNom());
        this.pointP.setText(Integer.toString(court.getPlayer().getScore()));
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

    public JPanel getPanel() {
        return this.panel;
    }

}