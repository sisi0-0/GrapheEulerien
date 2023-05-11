package gui;

import java.util.ArrayList;
import java.util.LinkedList;
import javax.swing.*;
import javax.swing.event.*;

import org.checkerframework.checker.units.qual.C;

import gui.panes.JeuPane;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.AffineTransform;
import java.io.File;

import model.Court;
import model.Database;
import model.Sound;

public class GrapheG extends JPanel implements ActionListener, Escape {
    private LinkedList<SommetG> sommets;
    // Liste qui suavegarde les positions des sommets en fonction de leur indice;
    private LinkedList<SommetG> cheminEulerien = new LinkedList<>();
    private Timer timer;
    private Image finger , rabbit , carrot;
    // private ImageIcon carrot;
    private double x = 0, y = 0, x2 = 0, y2 = 0;
    private double xVelocity = 1, yVelocity = 1;
    private boolean indice = false;
    private int compt = -1;
    private Court court;
    private JeuPane jeu;

    public GrapheG(int width, int height, JeuPane jeu) {
        // ------------ graphe modele ----------------
        this.jeu = jeu;
        this.court = jeu.getCourt();
        // this.requestFocusInWindow();

        System.out.println(court.getGraphe().toString());
        System.out.println("est eulerian " + court.getGraphe().isEulirian());
        // --------grapheG -----------------------
        this.setBounds(0, 80, width, height);
        this.setLayout(null);
        this.setBackground(Color.white);

        sommets = new LinkedList<>();
        drawSommet();
        /// charger l'image du pointeur
        File f = new File("src/main/resources/finger.png");
        finger = new ImageIcon(f.getAbsolutePath()).getImage();
        //charger l'imae de rabbit 
        File r = new File("src/main/resources/rabbit.png");
        rabbit = new ImageIcon(r.getAbsolutePath()).getImage();

        //charger l'image de carot 
        File c = new File("src/main/resources/carrot.png");
        carrot = new ImageIcon(c.getAbsolutePath()).getImage();
        // carrot = new ImageIcon(c.getAbsolutePath());
        timer = new Timer(10, this); // Timer(int delay,ActionListener actionlistener);
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D gr = (Graphics2D) g;
        // drawInteger(gr);
        System.out.println("je suis à la ligne 56");
        gr.setStroke(new BasicStroke(4));
        boolean oriente = court.getGraphe().isOriented();
        Arrete arrete;
        for (int i = 0; i < sommets.size(); i++) {
            for (int j = 0; j < sommets.size(); j++) {
                if (i != j && court.getGraphe().checkArrete(i, j)) {
                    // if(court.isRoadToken(i, j) && court.isRoadToken(j, j))
                    if (court.isRoadToken(i, j)) {
                        System.out.println("les positions sont :: ");
                            System.out.println(court.getPositionString());
                            System.out.println("e weight des arretes  :: ");
                            court.affiche(court.graphWeight);
                            System.out.println("_________________________________");
                        arrete = new Arrete(sommets.get(i).getX(), sommets.get(i).getY(), sommets.get(j).getX(),
                        sommets.get(j).getY(), sommets.get(j).returnSize());
                        arrete.drawArrete(gr, 2);
                        // new Arrete(sommets.get(i).getX(), sommets.get(i).getY(), sommets.get(j).getX(), sommets.get(j).getY(), sommets.get(j).returnSize()).drawArrete(gr,2);
                        if(oriente) {
                            arrete.drawFleche(gr);
                        }
                            // new Arrete(sommets.get(i).getX(), sommets.get(i).getY(), sommets.get(j).getX(), sommets.get(j).getY(), sommets.get(j).returnSize()).drawFleche(gr);
                    } else {
                        new Arrete(sommets.get(i).getX(), sommets.get(i).getY(), sommets.get(j).getX(), sommets.get(j).getY(), sommets.get(j).returnSize()).drawArrete(gr,1);
                        if(oriente)new Arrete(sommets.get(i).getX(), sommets.get(i).getY(), sommets.get(j).getX(), sommets.get(j).getY(), sommets.get(j).returnSize()).drawFleche(gr);  
                    }
                    // gr.drawLine(sommets.get(i).getX() + 10, sommets.get(i).getY() + 25,
                    // sommets.get(j).getX() + 10,
                    // sommets.get(j).getY());
                }
            }
        }
        drawRabbitCarrot(gr);
        if (indice) {
            drawInteger(gr);
            g.drawImage(finger, (int) Math.round(x), (int) Math.round(y), null);
        }
    }

    // @Override
    // public void mouseClicked(MouseEvent e) {
    // }
    //
    // @Override
    // public void mouseEntered(MouseEvent arg0) {
    // }
    //
    // @Override
    // public void mouseExited(MouseEvent arg0) {
    // }
    //
    // @Override
    // public void mousePressed(MouseEvent e) {
    // System.out.println("mouse pressd");
    // int x = e.getX();
    // int y = e.getY();
    // System.out.println("x:" + x + " y : " + y);
    // for (SommetG s : sommets) {
    // System.out.println("SSid == " + s.getId() + " x " + s.getX() + " y : " +
    // s.getY());
    // if (x >= (s.getX()) - 40 && x <= (s.getX()) + 40 && y >= (s.getY() - 80)
    // && y <= (s.getY() + 80) + 40) {
    // System.out.println("sommet " + s.getId());
    // jeuUpdate(s.getId());
    // }
    // }
    // }

    public boolean jeuUpdate(int id) {
        // if(court.getMode() == 2 && court.getEnd() == id ){
        //     return true;
        // }else{
            if (court.updateSommet(id)) {
                repaint();
                jeu.repaint();
                if (court.fini()) {
                    court.getPlayerI(0).incScore(50);
                    court.updateBonus(court.getPlayerScore());
    
                    repaint();
                    Sound.victory();
    
                    JOptionPane.showMessageDialog(null, "Bravo vous avez reussi");
                    try {
                        Thread.sleep(5000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    return true;
                }
            }

        // }
        return false;

    }

    // @Override
    // public void mouseReleased(MouseEvent arg0) {
    // }
    //
    // @Override
    // public void mouseDragged(MouseEvent e) {
    // }
    //
    // @Override
    // public void mouseMoved(MouseEvent arg0) {
    // }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (x == x2)
            updateposition(++compt);
        if (x != x2) {
            x = x + xVelocity;
            // System.out.println("xvelocity:" + xVelocity);
            // System.out.println("x:" + x + "x2:" + x2);
        }
        if (y != y2) {
            y = y + yVelocity;
            // System.out.println("yvelocity:" + yVelocity);
            // System.out.println("y:" + y + "y2:" + y2);
        }
        repaint();
    }

    public void updateCoeff(double x1, double y1, double x2, double y2) {
        xVelocity = (x2 < x1) ? -1 : 1;
        double tmp = 0;
        if (x2 != x1) {
            // System.out.println("x:" + x1 + "x2:" + x2);
            // System.out.println("y:" + y1 + "y2:" + y2);
            tmp = (double) (y2 - y1) / (double) (x2 - x1);
        }
        yVelocity = tmp * xVelocity;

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
        System.out.println("comt:" + compt);
        if (compt + 1 < cheminEulerien.size()) {
            // System.out.println("comt:" + compt);
            x = cheminEulerien.get(compt).getX();
            y = cheminEulerien.get(compt).getY();
            x2 = cheminEulerien.get(compt + 1).getX();
            y2 = cheminEulerien.get(compt + 1).getY();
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

    private void drawRabbitCarrot(Graphics g) {
        Graphics2D gr = (Graphics2D) g;
        if(court.getMode() == 2) {
            int d = court.getStart() ;System.out.println("je suis à la ligne 89 "+sommets.get(d).getX()+ sommets.get(d).getY());
            int e = court.getEnd() ;System.out.println("je suis à la ligne 90 "+sommets.get(e).getX()+ sommets.get(e).getY());
            // g.drawImage(rabbit, sommets.get(d).getX(), sommets.get(d).getY(), null);
            g.drawImage(rabbit, sommets.get(d).getX() - (rabbit.getWidth(null)/2), sommets.get(d).getY() - rabbit.getHeight(null), null);
            g.drawImage(carrot, sommets.get(e).getX() - 3, sommets.get(e).getY() - 3, null);
            
        }
    }

    private void drawInteger(Graphics g) {
        //Le panel coloré 
        
        // super.paintComponent(g);
        Graphics2D gr = (Graphics2D) g;
        for (int i = 0; i < sommets.size(); i++) {
            for (int j = i + 1; j < sommets.size(); j++) {
                if (court.getGraphe().checkArrete(i, j)) {
                        if(court.getMode() == 2) {
                            int milieuX = (sommets.get(i).getX() + sommets.get(j).getX()) / 2;
                            int milieuY = (sommets.get(i).getY() + sommets.get(j).getY()) / 2; 
                            gr.setColor(Color.BLUE);
                            gr.setStroke(new BasicStroke(4));
                            gr.drawString(Integer.toString(court.getWeight(i,j)), milieuX, milieuY);
                            // JPanel coloredPanel = new JPanel();
                            // coloredPanel.setPreferredSize(new Dimension(20, 20)); // définir la taille souhaitée du mini panel coloré
                            // coloredPanel.setBackground(Color.RED);
                            
                            // GridBagConstraints gbc2 = new GridBagConstraints();
                            // gbc2.gridx = milieuX;
                            // gbc2.gridy = milieuY;
                            // gbc2.fill = GridBagConstraints.HORIZONTAL;


                            // JLabel integerLabel = new JLabel(Integer.toString(court.getWeight(i,j)));
                            // coloredPanel.add(integerLabel);

                            // coloredPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 0));
                            // jeu.add(coloredPanel,gbc2);

                        }
                }
            }
        }
    }

    public Court getCourt() {
        return this.court ; 
    }

    private boolean drawSommet() {
        String position = court.getPositionString();
        if (position == null)
            return false;
        int i = 0;
        while (i < position.length()) {
            String id = "", x = "", y = "";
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



                if(court.getMode() == 2 && Integer.parseInt(String.valueOf(id)) == court.getEnd()){
                //     // new Sommet(id,x,y) ;
                //     JButton bouton = new JButton(carrot);
                //     this.add(bouton);
                //     System.out.println("la carrote is here "+ bouton.getX());
                SommetG ss = new SommetG(Integer.parseInt(String.valueOf(id)),
                Integer.parseInt(String.valueOf(x)),
                Integer.parseInt(String.valueOf(y)), false, this);
                sommets.add(ss);
                this.add(ss);
                }else{
                    SommetG s = new SommetG(Integer.parseInt(String.valueOf(id)),
                    Integer.parseInt(String.valueOf(x)),
                    Integer.parseInt(String.valueOf(y)), false, this);
                    sommets.add(s);
                    this.add(s);
                }

            }
            i++;
        }
        return true;
    }

    public Image getCarrot() {
        return carrot;
    }

}
