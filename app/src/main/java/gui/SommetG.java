package gui;

import java.awt.Color;

import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.*;

import javax.swing.JLabel;
import javax.swing.JPanel;

public class SommetG extends JPanel {
    private int id;
    private int x;
    private int y;
    private final int size = 25;
    private boolean creationEnCours;
    private JLabel idLabel;

    public SommetG(int id, int x, int y, boolean creationEnCours) {
        // super("", Integer.toString(id));
        this.setFont(Abstract.loadFontBtn());
        this.setForeground(Abstract.textColor);
        this.setBackground(Abstract.appColor);
        this.creationEnCours = creationEnCours;

        this.id = id;
        this.idLabel = new JLabel(Integer.toString(id));
        // this.setLayout(new GridBagLayout());
        // idLabel.setForeground(Color.WHITE);
        // idLabel.setForeground(Abstract.textColor);
        // GridBagConstraints c = new GridBagConstraints();
        // c.fill = GridBagConstraints.HORIZONTAL;
        // c.gridx = 0;
        // c.gridy = 0;
        // this.add(idLabel, c);
        this.x = x;
        this.y = y;

        // this.setBounds(x, y, this.getPreferredSize().width,
        // this.getPreferredSize().height);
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
                    System.out.println("sommet id de editgraphe " + id);
                    if (EditGraphe.getSommet1() == null)
                        EditGraphe.setSommet1(SommetG.this);
                    else if (SommetG.this != EditGraphe.getSommet1())
                        EditGraphe.setSommet2(SommetG.this);

                }
            }
        });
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
        g.fillOval(this.getX(), this.getY(), size, size);
        g.drawString(Integer.toString(id), x + size / 2 - 4, y + size / 2 + 5);
    }

    @Override
    protected void paintComponent(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillOval(this.getX(), this.getY(), size, size);
        g.drawString(Integer.toString(id), 0, 05);
        super.paintComponent(g);
    }

    public boolean contient(int x, int y) {
        return (x >= this.x - size / 2 && x <= this.x + size / 2 &&
                y >= this.y - size / 2 && y <= this.y + size / 2);
    }

    // public void deplacer(int x, int y) {
    // this.x = x;
    // this.y = y;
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
