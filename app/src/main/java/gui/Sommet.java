package gui;

import javax.swing.* ;
import java.awt.*;
import java.util.Random ;
public class Sommet {

    public Sommet(int nbSommets) {
        //il faut y avoir juste l'objet sommet et puis tout le reste dans Graphe
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);

        JPanel panel = new JPanel() {
            @Override
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(Color.RED);
                g.fillRect(50, 50 , 50 , 50);
                g.setColor(Color.BLUE);
                g.fillRect(125, 125, 50 , 50);
                g.setColor(Color.GREEN);
                g.fillRect(100, 200, 50, 50);
                g.drawLine(50, 50, 100, 200);
                Random rand = new Random();
                int[] xPos = new int[nbSommets];
                int[] yPos = new int[nbSommets];
                for (int i = 0; i <nbSommets; i++) {
                    boolean validPos = false;
                    while (!validPos) {
                        xPos[i] = rand.nextInt(250);
                        yPos[i] = rand.nextInt(250);
                        validPos = true;
                        for (int j = 0; j < i; j++) {
                            if (xPos[i] + 10 > xPos[j] && xPos[i] < xPos[j] + 10 && yPos[i] + 10 > yPos[j] && yPos[i] < yPos[j] + 10) {
                                validPos = false;
                                break;
                            }
                        }
                    }
                    g.setColor(Color.black);
                    g.fillRect(xPos[i], yPos[i], 10, 10);
                }
            }
        };
        
        frame.add(panel);
        frame.setVisible(true);
        
	}

}