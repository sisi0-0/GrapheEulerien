package gui;

import java.awt.Color;

import java.awt.*;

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
        // this.setBackground(Abstract.appColor);
        this.creationEnCours = c;

        this.setId(id);

        if (c) {
            addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    SommetG.this.x = e.getX();
                    SommetG.this.y = e.getY();
                }
            });
        }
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

    public boolean isTaken() {
        return taken;
    }

    public boolean getCreationEnCours() {
        return this.creationEnCours;
    }

    public void setCreationEnCours(boolean setC) {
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
