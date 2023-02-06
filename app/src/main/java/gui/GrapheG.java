package gui;

import java.awt.event.MouseEvent;
import java.util.LinkedList;
import java.util.Random;

import javax.swing.JPanel;
import javax.swing.event.MouseInputListener;

import java.awt.*;

import model.Graphe;

public class GrapheG extends JPanel implements MouseInputListener {
    private LinkedList<SommetG> sommets;
    private LinkedList<Arrete> arretes;
    Graphe graphe;

    public GrapheG(int width, int height, int nbSommets, boolean direction) {
        // ------------ graphe modele ----------------

        graphe = new Graphe(nbSommets, direction);
        arretes = new LinkedList<>();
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
        this.setBackground(Color.white);

        sommets = new LinkedList<>();
        Random rand = new Random();
        int[] xPos = new int[nbSommets];
        int[] yPos = new int[nbSommets];
        SommetG s = new SommetG(0, (width - 25) / 2, (height - 25) / 2);
        sommets.add(s);
        this.add(s);
        int incm = 100;
        boolean gauche = true;
        Arrete a;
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
        for (int i = 0; i < nbSommets; i++) {
            for (int j = i + 1; j < nbSommets; j++) {
                if (graphe.checkArrete(i, j)) {
                    a = new Arrete(sommets.get(i).getX() + 13, sommets.get(i).getY() + 25, sommets.get(j).getX() + 13,
                            sommets.get(j).getY(), i, j);
                    arretes.add(a);
                    this.add(a);
                }
            }
        }
        this.setVisible(true);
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
        g.setColor(Color.BLACK);
        for (int i = 0; i < sommets.size(); i++) {
            for (int j = i + 1; j < sommets.size(); j++) {
                if (graphe.checkArrete(i, j)) {
                    g.drawLine(sommets.get(i).getX() + 13, sommets.get(i).getY() + 25, sommets.get(j).getX() + 13,
                            sommets.get(j).getY());
                }
            }
        }
    }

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
