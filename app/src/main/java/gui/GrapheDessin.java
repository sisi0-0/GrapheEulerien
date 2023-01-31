package gui ;
import java.awt.Color;

import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.util.Random;

import javax.swing.JFrame;
import javax.swing.JPanel;

import model.Graphe;


public class GrapheDessin {
	
	private Sommet[] sommets;
	private Sommet depart ;
	private Sommet arrivee ;
	private boolean pointDepartChoisi ; 
	
    public GrapheDessin (int nbSommets){
    JFrame frame = new JFrame();
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(500, 500);  
        Graphe courant = new Graphe(nbSommets) ;

        JPanel panel = new JPanel() {
            @Override
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                //la création d'un sommet on donnant des coordonnées aléatoirement (x,y)
                    Random rand = new Random();
                    int[] xPos = new int[nbSommets];
                    int[] yPos = new int[nbSommets];
                    Sommet[] sommets = new Sommet[nbSommets];
                    for (int k = 0; k <nbSommets; k++) {
                        boolean validPos = false;
                        while (!validPos) {
                            xPos[k] = rand.nextInt(250);
                            yPos[k] = rand.nextInt(250);
                            validPos = true;
                            for (int j = 0; j < k; j++) {
                            	if (xPos[k] + 100 > xPos[j] && xPos[k] < xPos[j] + 100 && yPos[k] + 100 > yPos[j] && yPos[k] < yPos[j] + 100) {
                            		validPos = false;
                                    break;
                                }
                            }
                        }
                        sommets[k] = new Sommet(k , xPos[k] , yPos[k]);
                        g.setColor(Color.black);
                        System.out.println(sommets[k].getId()+"   "+xPos[k] +"   "+ yPos[k]);
                        g.fillRect(sommets[k].getX(), sommets[k].getY(), 10, 10);
                        //fin de création 
                    }
                    addMouseListener(new MouseAdapter() {
                        public void mousePressed(MouseEvent e) {
                            for (Sommet s : sommets) {
                                if (e.getX() >= s.getX() && e.getX() <= s.getX() + 10
                                    && e.getY() >= s.getY() && e.getY() <= s.getY() + 10) {
                                    depart = s;
                                    arrivee = null;
                                    break;
                                }
                            }
                            if(depart!=null)System.out.println("passee");
                        }
                    });
                    addMouseMotionListener(new MouseMotionAdapter() {
                        public void mouseDragged(MouseEvent e) {
                            for (Sommet s : sommets) {
                            	if (e.getX() >= s.getX() && e.getX() <= s.getX() + 10
                                        && e.getY() >= s.getY() && e.getY() <= s.getY() + 10) {
                                        arrivee = s;
                                        if(arrivee!=null)System.out.println("arrivv");
                                        break;
                                    }
                            }
                        }
                    });
                  //dessiner une ligne entre le point de départ et le point d'arrivée si ces deux points ont été choisis
                    if (depart != null && arrivee != null) {
                        g.setColor(Color.blue);
                        g.drawLine(depart.getX() + 5, depart.getY() + 5, arrivee.getX() + 5, arrivee.getY() + 5);
                        depart=null ; 
                        arrivee =null;
                        repaint();
                    }
                }
            };

    frame.add(panel);
    frame.setVisible(true);    
    panel.repaint();
    }

	public static void main(String args[]){
        GrapheDessin g = new GrapheDessin(4);
    }

}