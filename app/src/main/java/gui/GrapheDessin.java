package gui ;
import java.awt.Color;
import java.awt.Graphics;
import java.util.Random;

import javax.swing.JFrame;
import javax.swing.JPanel;

import model.Graphe;


public class GrapheDessin {
    public GrapheDessin (int nbSommets){
    JFrame frame = new JFrame();
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(500, 500);  
        Graphe courant = new Graphe(nbSommets) ;

        JPanel panel = new JPanel() {
            @Override
            public void paintComponent(Graphics g) {
                super.paintComponent(g);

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
                    }
            }
        };
    frame.add(panel);
    frame.setVisible(true);    
    panel.repaint();
    }

    public static void main(String args[]){
        GrapheDessin g = new GrapheDessin(3);
    }

}