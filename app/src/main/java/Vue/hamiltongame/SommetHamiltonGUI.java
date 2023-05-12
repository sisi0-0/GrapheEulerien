package Vue.hamiltongame;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.*;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import Abstrait.Abstract;
import model.hamiltongame.CourtHamilton;

public class SommetHamiltonGUI extends JButton{
    private int id;
    private char letter;
    private JLabel label;
    private int x;
    private int y;

    public SommetHamiltonGUI(char letter, CourtHamilton court, int x, int y, int id) {
        this.setFont(new Font("Arial", Font.PLAIN, 10));
        this.setText(String.valueOf(letter));
        this.setLetter(letter);
        this.setX(x);
        this.setY(y);
        this.setId(id);
        this.setBounds(x, y, 50, 50);
        this.setBackground(Color.WHITE);
        

        this.addActionListener(new ActionListener() {   
			public void actionPerformed(ActionEvent arg0) {
				System.out.println("sommet " + id);
                court.addPlay(id);
                if (court.updateSommet(id)) {
                    repaint();
                    if (court.endGame()) {
                        repaint();
                        JOptionPane.showMessageDialog(null, "Bravo vous avez reussi");
                        return;
                    }
                }
			}
            
        });

        revalidate();
        repaint();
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

    // @Override
    // public void paintComponents(Graphics g) {
    //     g.setColor(Color.BLACK);
    //     g.setFont(new Font("Arial", Font.PLAIN, 10));
    //     g.drawString(""+letter, x+2, y+2);
    // }
}
