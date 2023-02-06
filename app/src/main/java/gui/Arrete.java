package gui;

import javax.swing.ComponentInputMap;
import javax.swing.JPanel;
import java.awt.*;

public class Arrete extends JPanel {
    int x0, x1, y0, y1, s, d;
    Graphics gr;
    boolean clicked;

    public Arrete(int x0, int y0, int x1, int y1, int s, int d) {
        this.setLayout(null);
        this.x0 = x0;
        this.y0 = y0;
        this.x1 = x1;
        this.y1 = y1;
        this.s = s;
        this.d = d;
        clicked = false;
        repaint();

    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawLine(x0, y0, x1, y1);
        g.setColor(Color.BLACK);
        repaint();
        System.out.println("looooooooooooooooooo");
    }

    public boolean clique() {
        if (!clicked) {
            clicked = true;
            gr.setColor(Color.RED);
            return false;
        }
        return true;
    }
}
