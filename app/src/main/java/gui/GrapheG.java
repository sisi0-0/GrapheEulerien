package gui;

import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.util.LinkedList;
import java.util.Random;

import javax.swing.JPanel;
import javax.swing.event.MouseInputListener;
import javax.swing.plaf.DimensionUIResource;

import java.awt.Color;
import java.awt.Dimension;

import model.Graphe;

public class GrapheG extends JPanel implements MouseInputListener {
    private LinkedList<SommetG> sommets;
    // private SommetG depart;
    // private SommetG arrivee;
    // private boolean pointDepartChoisi;
    Graphe graphe;

    public GrapheG(int width, int height, int nbSommets, boolean direction) {
        // ------------ graphe modele ----------------

        graphe = new Graphe(nbSommets, direction);
        System.out.println(graphe.toString());
        // System.out.println(g.allConnected());
        System.out.println("est eulerian " + graphe.isEulirian());
        while (graphe.isEulirian() == 0) {
            graphe = new Graphe(nbSommets, direction);
            System.out.println(graphe.toString());
            // System.out.println(g.allConnected());
            System.out.println("est eulerian " + graphe.isEulirian());
        }

        // --------grapheG -----------------------
        this.setPreferredSize(new Dimension(width, height));
        this.setLayout(null);
        this.setBackground(Color.green);

        sommets = new LinkedList<>();
        Random rand = new Random();
        int[] xPos = new int[nbSommets];
        int[] yPos = new int[nbSommets];
        SommetG s = new SommetG(0, (width - 25) / 2, (height - 25) / 2);
        sommets.add(s);
        this.add(s);
        repaint();
        int incm = 100;
        boolean gauche = true;
        for (int k = 1; k < nbSommets; k++) {
            int[] t = position(sommets.get(k - 1).getX(), sommets.get(k - 1).getY(), incm, gauche);
            // boolean validPos = false;
            // while (!validPos) {
            // xPos[k] = rand.nextInt(250);
            // yPos[k] = rand.nextInt(250);
            // validPos = true;
            // for (int j = 0; j < k; j++) {
            // if (xPos[k] + 50 > xPos[j] && xPos[k] < xPos[j] + 50 && yPos[k] + 50 >
            // yPos[j]
            // && yPos[k] < yPos[j] + 50) {
            // validPos = false;
            // break;
            // }
            // }
            // }
            s = new SommetG(k, t[0], t[1]);
            sommets.add(s);
            this.add(s);
            repaint();
            gauche = !gauche;
            // fin de création
        }
        // dessiner une ligne entre le point de départ et le point d'arrivée si ces deux
        // points ont été choisis
        // if (depart != null && arrivee != null) {
        // g.setColor(Color.blue);
        // g.drawLine(depart.getX() + 5, depart.getY() + 5, arrivee.getX() + 5,
        // arrivee.getY() + 5);
        // depart = null;
        // arrivee = null;
        // repaint();
        // }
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

    // @Override
    // public void paint(Graphics g) {
    // super.paint(g);
    // g.setColor(Color.lightGray);
    // for (int i = 0; i < graphe.getNbSommets(); i++) {
    // for (int j = i + 1; j < courant.getNbSommets(); j++) {
    // if (courant.checkArrete(i, j)) {
    // g.drawLine(sommets[i].getX() + 5, sommets[i].getY() + 5, sommets[j].getX() +
    // 5,
    // sommets[j].getY() + 5);
    // }
    // }
    // }
    // repaint();
    // }

    @Override
    public void mouseClicked(MouseEvent e) {
        // System.out.println("mouse clicked");
        // for (SommetG s : sommets) {
        // if (e.getX() >= s.getX() && e.getX() <= s.getX() + 10
        // && e.getY() >= s.getY() && e.getY() <= s.getY() + 10) {
        // depart = s;
        // arrivee = null;
        // break;
        // }
        // }
        // if (depart != null)
        // System.out.println("passee");
    }

    @Override
    public void mouseEntered(MouseEvent arg0) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseExited(MouseEvent arg0) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mousePressed(MouseEvent e) {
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

}
