package gui;

import java.awt.Color;

import java.awt.*;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class SommetG extends Abstract.CircleButton {
    private int id;
    private int x;
    private int y;
    private final int size = 40;
    // private Point position;
    private boolean creationEnCours;
    private boolean taken;

    public SommetG(int id, int x, int y, boolean c) {
        super("", Integer.toString(id));
        this.setFont(Abstract.loadFontBtn());
        this.setForeground(Abstract.textColor);
        this.creationEnCours = c;

        this.setId(id);

        this.setBounds(x, y, this.getPreferredSize().width, this.getPreferredSize().height);
        this.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                if (!taken)
                    setBackground(Abstract.appColor);
            }

            public void mouseExited(MouseEvent evt) {
                if (!taken)
                    setBackground(Abstract.btnColor);
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                taken = !taken;
                if (taken)
                    setBackground(Color.RED);
            }
        });
    }

    public void dessiner(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillOval(x, y, size, size);
        g.setColor(Color.WHITE);
        g.drawString(Integer.toString(id), x + size / 2 - 4, y + size / 2 + 5);
    }

    public boolean contient(int x, int y) {
        return (x >= this.x - size / 2 && x <= this.x + size / 2 &&
                y >= this.y - size / 2 && y <= this.y + size / 2);
    }

    public void deplacer(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public boolean isTaken() {
        return taken;
    }

    public boolean getCreationEnCours() {
        return this.creationEnCours;
    }

    public void setCreationEnCours(boolean setC) {
        this.creationEnCours = setC;
        this.creationEnCours = setC;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setX(int x) {
        this.x = x;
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
