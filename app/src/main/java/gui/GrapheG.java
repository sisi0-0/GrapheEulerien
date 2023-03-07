package gui;

import java.util.LinkedList;
import java.util.Random;

import javax.swing.*;
import javax.swing.event.*;

import java.awt.*;
import java.awt.event.*;
import java.io.File;

import model.Court;

public class GrapheG extends JPanel implements MouseInputListener, ActionListener {
    private LinkedList<SommetG> sommets;
    // Liste qui suavegarde les positions des sommets en fonction de leur indice;
    private LinkedList<SommetG> cheminEulerien = new LinkedList<>();
    private Timer timer;
    private Image finger;
    private int x = 0;
    private int y = 0;
    private int x2 = 0;
    private int y2 = 0;
    private int xVelocity = 1;
    private int yVelocity = 1;
    private boolean indice = false;
    private int compt = -1;
    Court court;
    // private LinkedList<Graphics2D> arretes;

    public GrapheG(int width, int height, Court court) {
        // ------------ graphe modele ----------------
        this.court = court;
        // this.graphe = graphe; // init graphe avec court.getGraphe()

        System.out.println(court.getGraphe().toString());
        System.out.println("est eulerian " + court.getGraphe().isEulirian());
        // --------grapheG -----------------------
        this.setPreferredSize(new Dimension(width, height));
        this.setLayout(null);
        this.setBackground(Color.white);

        sommets = new LinkedList<>();
        Random rand = new Random();
        SommetG s = new SommetG(0, (width - 25) / 2, (height - 25) / 2, false);
        sommets.add(s);
        this.add(s);
        int incm = 60;
        boolean gauche = true;
        for (int k = 1; k < court.getGraphe().getNbSommets(); k++) {
            int[] t = position(sommets.get(k - 1).getX(), sommets.get(k - 1).getY(), incm * rand.nextInt(1, 5),
                    gauche);
            s = new SommetG(k, t[0], t[1], false);
            sommets.add(s);
            this.add(s);
            repaint();
            gauche = !gauche;
            // fin de création
        }

        /// charger l'image du pointeur
        File f = new File("src/main/resources/gui/finger.jpg");
        finger = new ImageIcon(f.getAbsolutePath()).getImage();
        timer = new Timer(20, this); // Timer(int delay,ActionListener actionlistener);

    }

    private int[] position(int debutx, int debuty, int incr, boolean gauche) {
        int[] tab = new int[2];
        tab[0] = debutx;
        tab[1] = debuty;
        Random rand = new Random();
        int rd = rand.nextInt(3);
        if (gauche) {
            incr = -incr;
        }

        switch (rd) {
            case 0:
                tab[0] += incr;
                break;
            case 1:
                tab[1] += incr;
                break;

            case 2:
                tab[0] += incr;
                tab[1] += incr;
                break;
        }
        return tab;
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D gr = (Graphics2D) g;
        for (int i = 0; i < sommets.size(); i++) {
            for (int j = i + 1; j < sommets.size(); j++) {
                if (court.getGraphe().checkArrete(i, j)) {
                    System.out.println("iddd");
                    if (court.isRoadToken(i, j)) {
                        gr.setColor(Color.RED);
                        System.out.println("reed");
                        gr.setStroke(new BasicStroke(4));
                    } else {
                        gr.setColor(Color.LIGHT_GRAY);
                        gr.setStroke(new BasicStroke(2));
                    }
                    gr.drawLine(sommets.get(i).getX() + 10, sommets.get(i).getY() + 25,
                            sommets.get(j).getX() + 10,
                            sommets.get(j).getY());

                }
            }
        }
        if (indice) {
            g.drawImage(finger, x, y, null);
        }

        // updateCheminIndice();

    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mouseEntered(MouseEvent arg0) {
    }

    @Override
    public void mouseExited(MouseEvent arg0) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
        // System.out.println("mouse pressd");
        int x = e.getX();
        int y = e.getY();
        System.out.println("x:" + x + " y : " + y);
        for (SommetG s : sommets) {
            System.out.println("SSid == " + s.getId() + " x " + s.getX() + " Sy : " + s.getY());
            if (x >= (s.getX() + 9) && x <= (s.getX() + 10) + 25 && y >= (s.getY() + 96)
                    && y <= (s.getY() + 96) + 25) {
                System.out.println("sommet " + s.getId());
                if (court.updateSommet(s.getId())) {
                    repaint();
                    System.out.println("5ra");
                    if (court.fini()) {
                        court.getPlayerI(0).incScore(50);
                        repaint();
                        JOptionPane.showMessageDialog(null, "Bravo vous avez reussi");
                        return;
                    }
                }
            }
        }
    }

    @Override
    public void mouseReleased(MouseEvent arg0) {
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        // for (SommetG s : sommets) {
        // if (e.getX() >= s.getX() && e.getX() <= s.getX() + 10
        // && e.getY() >= s.getY() && e.getY() <= s.getY() + 10) {
        // arrivee = s;
        // if (arrivee != null)
        // System.out.println("arrivv");
        // break;
        // }
        // }
    }

    @Override
    public void mouseMoved(MouseEvent arg0) {
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (x == x2 && y == y2) {
            updateposition(++compt);
        }

        if (x != x2) {
            x = x + xVelocity;
            System.out.println("xvelocity:" + xVelocity);

            System.out.println("x:" + x + "x2:" + x2);
        }
        if (y != y2) {
            y = y + yVelocity;
            System.out.println("yvelocity:" + yVelocity);
            System.out.println("y:" + y + "y2:" + y2);

        }

        repaint();

    }

    public void updateCoeff(int x1, int y1, int x2, int y2) {
        xVelocity = (x2 < x1) ? -1 : 1;

        if (x2 != x1) {
            System.out.println("x:" + x1 + "x2:" + x2);
            System.out.println("y:" + y1 + "y2:" + y2);
            double coeff = (double) (y2 - y1) / (double) (x2 - x1);
            System.out.println("coeff:" + coeff);
            if (coeff < 0 && coeff > -1.0)
                yVelocity = -1;
            else if (coeff > 0 && coeff < 1.0)
                yVelocity = 1;
            else
                yVelocity = (int) coeff;
            yVelocity *= xVelocity;
        } else {
            yVelocity = (y2 < y) ? -1 : 1;
        }

        System.out.println("yvelocity:" + yVelocity);

    }

    public void afficheindice() {
        indice = true;
        updateCheminIndice();
        timer.start();
        System.out.println("timer declencher");
    }

    public void updateCheminIndice() {
        cheminEulerien.clear();
        LinkedList<Integer> path = court.getCheminEuclerien();
        for (int i : path) {
            for (SommetG s : sommets) {
                if (s.getId() == i) {
                    cheminEulerien.add(s);
                }
            }
        }
        System.out.println("chemin retourne par Court :" + path);
        System.out.println("chemin mis à jour avec les positions sur le graph:" + cheminEulerien);
        System.out.println(sommets);
    }

    public void updateposition(int compt) {
        System.out.println("comt:" + compt);
        if (compt + 1 < cheminEulerien.size()) {
            System.out.println("comt:" + compt);
            x = cheminEulerien.get(compt).getX() + 10;
            y = cheminEulerien.get(compt).getY() + 25;
            x2 = cheminEulerien.get(compt + 1).getX() + 10;
            y2 = cheminEulerien.get(compt + 1).getY() + 25;
            updateCoeff(x, y, x2, y2);
        } else {
            indice = false;
            this.compt = -1;
            stopTimer();
        }

    }

    public void stopTimer() {
        timer.stop();
    }

}
