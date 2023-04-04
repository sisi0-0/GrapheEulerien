package gui;

import java.awt.Font;

// import java.awt.Color;

// import java.awt.Graphics;
import java.awt.event.*;
import java.io.File;

public class SommetG extends Abstract.CircleButton {
    private int id;
    private int x;
    private int y;
    private final int size = 40;
    private boolean creationEnCours;
    // private JLabel idLabel;

    public SommetG(int id, int x, int y, boolean creationEnCours) {
        super("", Integer.toString(id));
        this.setFont(new Font("Montserrat", Font.BOLD, 10));
        // this.setFont(Abstract.loadFontBtn());
        this.setForeground(Abstract.textColor);
        // this.setBackground(Abstract.appColor);
        this.creationEnCours = creationEnCours;

        this.id = id;
        this.x = x;
        this.y = y;
        this.setBounds(x, y, size, size);
        this.addMouseMotionListener(new MouseAdapter() {
            public void mouseDragged(MouseEvent e) {
                if (creationEnCours) {
                    int newX = SommetG.this.getX() + e.getX() - SommetG.this.x;
                    int newY = SommetG.this.getY() + e.getY() - SommetG.this.y;
                    SommetG.this.setLocation(newX, newY);
                    // SommetG.this.x = newX;
                    // SommetG.this.y = newY;
                }

            }
        });

        this.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                if (creationEnCours) {
                    SommetG.this.x = e.getX();
                    SommetG.this.y = e.getY();
                }
            }
        });

        repaint();
    }

    // public void dessiner(Graphics g) {
    // g.setColor(Color.white);
    // g.fillOval(this.getX(), this.getY(), size, size);
    // g.drawString(Integer.toString(id), x + size / 2 - 4, y + size / 2 + 5);
    // }

    // @Override
    // public void paintComponents(Graphics g) {
    // super.paintComponent(g);
    // g.setColor(Color.black);
    // g.fillOval(this.getX(), this.getY(), size + 10, size + 10);
    // g.drawString(Integer.toString(id), this.getX() + 12, this.getY() + 12);
    // dessiner(g);
    // }

    public boolean getCreationEnCours() {
        return this.creationEnCours;
    }

    public void setCreationEnCours(boolean setC) {
        this.creationEnCours = setC;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String toString() {
        return "id: " + id + ",x : " + x + ", y: " + y;
    }
}
