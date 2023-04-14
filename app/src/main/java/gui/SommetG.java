package gui;

import java.awt.Font;
import java.awt.event.*;

import gui.panes.CreationGraphe;
import model.Court;

public class SommetG extends Abstract.CircleButton {
    private int id;
    private int x;
    private int y;
    private final int size = 40;
    private boolean creationEnCours;
    private GrapheG grapheG;

    public SommetG(int id, int x, int y, boolean creationEnCours, GrapheG grapheG) {
        super("", Integer.toString(id));
        this.setFont(new Font("Montserrat", Font.BOLD, 10));
        this.setForeground(Abstract.textColor);
        this.creationEnCours = creationEnCours;

        this.grapheG = grapheG;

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
                }

            }
        });

        this.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                if (creationEnCours) {
                    SommetG.this.x = e.getX();
                    SommetG.this.y = e.getY();
                    System.out.println("sommet pressed ");
                    System.out.println(CreationGraphe.premier + " " + CreationGraphe.second);
                    if (CreationGraphe.premier == null) {

                        CreationGraphe.premier = SommetG.this;
                        System.out.println("premiere");
                    } else {
                        if (CreationGraphe.premier != SommetG.this) {
                            CreationGraphe.second = SommetG.this;
                            System.out.println("secooond");
                        } else {
                            CreationGraphe.reInitSommet();
                            System.out.println("iniit");
                        }
                    }
                } else { // dans le mode jeu
                    System.out.println("sommet clicked jeu");
                    grapheG.jeuUpdate(id);
                }
            }

            public void mouseExited(MouseEvent e) {
                setFocusable(false);
            }
        });

        repaint();
    }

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
