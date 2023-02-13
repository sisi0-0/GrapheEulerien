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
    //    private int x;
    //    private int y;
        private final int size=50;
        private Point position;
        private boolean creationEnCours;
    
        public SommetG(int id, int x, int y,boolean c) {
            this.creationEnCours = c ;
            position = new Point(x, y);
            this.setId(id);
            
    //        if(c) {
                addMouseListener(new MouseAdapter() {
                    @Override
                    public void mousePressed(MouseEvent e) {
                      position.x = e.getX();
                      position.y = e.getY();
                    }
                  });
    //        }
            this.setBounds(x, y, size, size);
    //        this.setBackground(Color.BLACK);
        }
    
        
    
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.setColor(Color.BLACK);
            g.fillOval(0, 0, size, size);
        }
        
        public boolean getCreationEnCours() {
            return this.creationEnCours;
        }
        
        public void setCreationEnCours(boolean setC) {
            this.creationEnCours = setC;
        }
        
        
    //    public int getY() {
    //        return position.y;
    //    }
    //
    //    public void setY(int y) {
    //        this.position.y = y;
    //    }
    //
    //    public int getX() {
    //        return position.x;
    //    }
    //
    //    public void setX(int x) {
    //        this.position.x = x;
    //    }
    
        public int getId() {
            return id;
        }
    
        public void setId(int id) {
            this.id = id;
        }
        
}
