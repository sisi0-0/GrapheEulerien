package gui;

import javax.swing.JFrame;

public class Jeu extends JFrame {
    GrapheG g;

    public Jeu(int width, int height) {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(width, height);
        g = new GrapheG(3);
        this.add(g);
        this.setVisible(true);
        this.setLayout(null);
        this.addMouseListener(g);
        this.addMouseMotionListener(g);
    }

}
