package gui;

import javax.swing.JFrame;

public class Jeu extends JFrame {
    public Jeu() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1000, 600);
        GrapheG g = new GrapheG(3);
        this.add(g);
        this.setVisible(true);
        this.setLayout(null);
        this.addMouseListener(g);
        this.addMouseMotionListener(g);
    }

    public static void main(String args[]) {
        Jeu g = new Jeu();
    }
}
