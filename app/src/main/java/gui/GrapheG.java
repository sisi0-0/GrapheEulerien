package gui;

import java.awt.event.MouseEvent;

import java.util.LinkedList;
import java.util.Random;

import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.event.MouseInputListener;

import java.awt.*;

import model.Court;

public class GrapheG extends JPanel implements MouseInputListener {
    private LinkedList<SommetG> sommets;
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
        SommetG s = new SommetG(0, (width - 25) / 2, (height - 25) / 2,false);
        sommets.add(s);
        this.add(s);
        int incm = 60;
        boolean gauche = true;
        for (int k = 1; k < court.getGraphe().getNbSommets(); k++) {
            int[] t = position(sommets.get(k - 1).getX(), sommets.get(k - 1).getY(), incm * rand.nextInt(1, 5),
                    gauche);
            s = new SommetG(k, t[0], t[1],false);
            sommets.add(s);
            this.add(s);
            repaint();
            gauche = !gauche;
            // fin de création
        }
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
                    if (court.isRoadToken(i, j)) {
                        gr.setColor(Color.RED);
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
        System.out.println("mouse pressd");
        int x = e.getX();
        int y = e.getY();
        for (SommetG s : sommets) {
            if (x >= (s.getX() + 10) && x <= (s.getX() + 10) + 25 && y >= (s.getY() + 106)
                    && y <= (s.getY() + 106) + 25) {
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

}
