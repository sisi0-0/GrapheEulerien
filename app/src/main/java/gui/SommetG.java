package gui;

import java.awt.Color;


import java.awt.Graphics;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class SommetG extends JPanel {
    private int id;
    private int x;
    private int y;
    private final int size=25;
//    private Point position;
    private boolean creationEnCours;

    public SommetG(int id, int x, int y,boolean c) {
    	this.creationEnCours = c ;
//    	position = new Point(x, y);
    	this.setX(x);
    	this.setY(y);
        this.setId(id);
        
        if(c) {
            addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                  SommetG.this.x = e.getX();
                  SommetG.this.y = e.getY();
                }
              });
        }
        this.setBounds(x, y, size, size);
        this.setBackground(Color.BLACK);
    }

    

//    @Override
//    protected void paintComponent(Graphics g) {
//        super.paintComponent(g);
//        g.setColor(Color.BLACK);
//        g.fillOval(0, 0, size, size);
//    }
    
    public boolean getCreationEnCours() {
    	return this.creationEnCours;
    }
    
    public void setCreationEnCours(boolean setC) {
    	this.creationEnCours = setC;
    }
    
    
    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getX() {
        return x;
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

    
    
//    public static void main(String[] args) {
//        JFrame frame = new JFrame("Circle Drawing Example");
//        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        frame.add(new SommetG(1,100,100,true));
//        frame.setVisible(true);
//      }

    public String toString(){
        return "id: "+id+",x : "+x+", y: "+y;
    }
}
