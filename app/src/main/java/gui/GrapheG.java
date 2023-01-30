package gui;

import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.util.Random;

import javax.swing.JPanel;
import javax.swing.event.MouseInputListener;
import java.awt.Color;

import model.Graphe;

public class GrapheG extends JPanel implements MouseInputListener {
    private SommetG[] sommets;
    private SommetG depart;
    private SommetG arrivee;
    private boolean pointDepartChoisi;
    Graphe<SommetG> courant;

    public GrapheG(int nbSommets) {
        // this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(500, 500);
        courant = new Graphe<SommetG>(nbSommets);
        this.setLayout(null);

        sommets = new SommetG[nbSommets];
        Random rand = new Random();
        int[] xPos = new int[nbSommets];
        int[] yPos = new int[nbSommets];
        for (int k = 0; k < nbSommets; k++) {
            boolean validPos = false;
            while (!validPos) {
                xPos[k] = rand.nextInt(250);
                yPos[k] = rand.nextInt(250);
                validPos = true;
                for (int j = 0; j < k; j++) {
                    if (xPos[k] + 100 > xPos[j] && xPos[k] < xPos[j] + 100 && yPos[k] + 100 > yPos[j]
                            && yPos[k] < yPos[j] + 100) {
                        validPos = false;
                        break;
                    }
                }
            }
            sommets[k] = new SommetG(k, xPos[k], yPos[k]);
            System.out.println(sommets[k].getId() + "   " + xPos[k] + "   " + yPos[k]);
            this.add(sommets[k]);
            // fin de création
        }
        this.setVisible(true);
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

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        g.setColor(Color.lightGray);
        for (int i = 0; i < courant.getNbSommets(); i++) {
            for (int j = i + 1; j < courant.getNbSommets(); j++) {
                if (courant.checkArrete(i, j)) {
                    g.drawLine(sommets[i].getX() + 5, sommets[i].getY() + 5, sommets[j].getX() + 5,
                            sommets[j].getY() + 5);
                }
            }
        }
        repaint();
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        System.out.println("mouse clicked");
        for (SommetG s : sommets) {
            if (e.getX() >= s.getX() && e.getX() <= s.getX() + 10
                    && e.getY() >= s.getY() && e.getY() <= s.getY() + 10) {
                depart = s;
                arrivee = null;
                break;
            }
        }
        if (depart != null)
            System.out.println("passee");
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
        // System.out.println("mouse pressedn");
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
    public void mouseReleased(MouseEvent arg0) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseDragged(MouseEvent e) {
        for (SommetG s : sommets) {
            if (e.getX() >= s.getX() && e.getX() <= s.getX() + 10
                    && e.getY() >= s.getY() && e.getY() <= s.getY() + 10) {
                arrivee = s;
                if (arrivee != null)
                    System.out.println("arrivv");
                break;
            }
        }
    }

    @Override
    public void mouseMoved(MouseEvent arg0) {
        // TODO Auto-generated method stub

    }

}
