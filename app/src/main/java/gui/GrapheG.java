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
    private int x = 0, y = 0, x2 = 0, y2 = 0;
    private int xVelocity = 1;
    private int yVelocity = 1;
    private boolean indice = false;
    private int compt = -1;
    Court court;

    public GrapheG(int width, int height, Court court, String positions) {
        // ------------ graphe modele ----------------
        this.court = court;

        System.out.println(court.getGraphe().toString());
        System.out.println("est eulerian " + court.getGraphe().isEulirian());
        // --------grapheG -----------------------
        this.setBounds(0, 80, width, height);
        this.setLayout(null);
        this.setBackground(Color.white);

        drawSommet(positions);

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
        File f = new File("src/main/resources/finger.jpg");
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
        if (indice) {
            g.drawImage(finger, x, y, null);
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
        System.out.println("x:" + x + " y : " + y);
        for (SommetG s : sommets) {
            System.out.println("SSid == " + s.getId() + " x " + s.getX() + " y : " +
                    s.getY());
            if (x >= (s.getX()) && x <= (s.getX()) + 25 && y >= (s.getY() + 80)
                    && y <= (s.getY() + 80) + 25) {
                System.out.println("sommet " + s.getId());
                if (court.updateSommet(s.getId())) {
                    repaint();
                    // System.out.println("5ra");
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
            // System.out.println("xvelocity:" + xVelocity);
            //
            // System.out.println("x:" + x + "x2:" + x2);
        }
        if (y != y2) {
            y = y + yVelocity;
            // System.out.println("yvelocity:" + yVelocity);
            // System.out.println("y:" + y + "y2:" + y2);

        }

        repaint();

    }

    public void updateCoeff(int x1, int y1, int x2, int y2) {
        xVelocity = (x2 < x1) ? -1 : 1;

        if (x2 != x1) {
            // System.out.println("x:" + x1 + "x2:" + x2);
            // System.out.println("y:" + y1 + "y2:" + y2);
            double coeff = (double) (y2 - y1) / (double) (x2 - x1);
            // System.out.println("coeff:" + coeff);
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

        // System.out.println("yvelocity:" + yVelocity);

    }

    public void afficheindice() {
        indice = true;
        updateCheminIndice();
        timer.start();
        System.out.println("timer declencher");
    }

    public void updateCheminIndice() {
        cheminEulerien.clear();
        LinkedList<Integer> path;
        if (court.getMode() == 1) {
            path = court.getCheminEuclerien();
        } else {
            path = court.dijkstra();
        }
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
        // System.out.println("comt:" + compt);
        if (compt + 1 < cheminEulerien.size()) {
            // System.out.println("comt:" + compt);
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

    private boolean drawSommet(String position) {
        if (position == null)
            return false;
        int i = 0;
        String id = "", x = "", y = "";
        while (i < position.length()) {
            if (position.charAt(i) == '(') {
                i++;
                while (position.charAt(i) != ';') {
                    id += position.charAt(i);
                    i++;
                }
                i++;
                while (position.charAt(i) != ';') {
                    x += position.charAt(i);
                    i++;
                }
                i++;
                while (position.charAt(i) != ')') {
                    y += position.charAt(i);
                    i++;
                }

                SommetG s = new SommetG(Integer.parseInt(String.valueOf(id)), Integer.parseInt(String.valueOf(x)),
                        Integer.parseInt(String.valueOf(y)), false);
                // sommets.add(s);
                System.out.println("x= " + s.getX() + " y = " + s.getY());
            }
            i++;
        }
        return true;
    }

}
