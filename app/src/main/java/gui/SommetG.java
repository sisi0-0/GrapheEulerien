package gui;

import java.awt.Color;

import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JPanel;

public class SommetG extends JPanel {
    private int id;
    private int x;
    private int y;
    private final int size = 20;
    private boolean creationEnCours;
    private boolean taken = false;

    public SommetG(int id, int x, int y, boolean c) {
        // super("", Integer.toString(id));
        this.setFont(Abstract.loadFontBtn());
        this.setForeground(Abstract.textColor);
        this.setBackground(Abstract.appColor);
        this.creationEnCours = c;

        this.id = id;

        // this.setBounds(x, y, this.getPreferredSize().width,
        // this.getPreferredSize().height);
        this.setBounds(x, y, size, size);
        // this.addMouseListener(new MouseAdapter() {
        // // public void mouseEntered(MouseEvent evt) {
        // // System.out.println("mouse entered " + taken);
        // // if (!taken)
        // // setBackground(Abstract.appColor);
        // // }
        // //
        // // public void mouseExited(MouseEvent evt) {
        // // System.out.println("mouse exited " + taken);
        // // if (!taken)
        // // setBackground(Abstract.btnColor);
        // // }
        //
        // public void mousePressed(MouseEvent evt) {
        // System.out.println("mouse pressed" + taken);
        // taken = !taken;
        // // if (taken)
        // SommetG.super.btnC = Color.RED;
        // // SommetG.this.setBackground(Color.RED);
        // // if (court.updateSommet(getId())) {
        // // repaint();
        // // System.out.println("5ra");
        // // if (court.fini()) {
        // // court.getPlayerI(0).incScore(50);
        // // repaint();
        // // JOptionPane.showMessageDialog(null, "Bravo vous avez reussi");
        // // return;
        // // }
        // // }
        // }
        // });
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

    public void setTaken(boolean v) {
        taken = v;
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
