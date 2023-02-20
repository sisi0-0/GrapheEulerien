package gui;

import java.awt.Color;
import javax.swing.JPanel;

public class SommetG extends JPanel {
    private int id;
    private int x;
    private int y;

    public SommetG(int id, int x, int y) {
        this.setId(id);
        this.setX(x);
        this.setY(y);
        this.setBounds(x, y, 25, 25);
        this.setBackground(Color.LIGHT_GRAY);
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
    public String toString(){
        return "id: "+id+",x : "+x+", y: "+y;
    }
}
