package Vue.hamiltongame;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.*;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class SommetHamiltonGUI extends JPanel {
    private int id;
    private char letter;
    private JLabel label;
    private int x;
    private int y;

    public SommetHamiltonGUI(char letter, int x, int y, int id) {
        this.setLetter(letter);
        this.setX(x);
        this.setY(y);
        this.setId(id);
        this.setBounds(x, y, 25, 25);
        this.setBackground(Color.LIGHT_GRAY);
        Font labelFont = new Font("Courier", Font.BOLD, 14);
        this.label = new JLabel(""+letter);
        label.setFont(labelFont);
        this.add(label);
        revalidate();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        // TODO Auto-generated method stub
        super.paintComponent(g);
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

    public char getLetter() {
        return letter;
    }

    public void setLetter(char letter) {
        this.letter = letter;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
