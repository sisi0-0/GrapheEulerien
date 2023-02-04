package gui;

import java.awt.Color;
import java.io.IOException;

import javax.swing.*;

import model.Court;

import java.awt.*;

public class Jeu extends JFrame {
    GrapheG g;
    private JPanel panel;
    private JPanel navBar;
    private JPanel sideBar;
    private GridBagConstraints c;
    private Court court;

    public Jeu(int width, int height) throws IOException {

        this.court = new Court(1);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("GAME");
        this.setMinimumSize(new Dimension(width, height));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setBackground(new Color(26, 0, 0));

        // ----------------------Container pane------------------
        this.panel = new JPanel();
        this.panel.setBackground(new Color(107, 17, 158));
        this.panel.setLayout(new GridBagLayout());
        c = new GridBagConstraints();

        this.setContentPane(panel);

        // -----------------navbar ---------------------

        navBar = new JPanel();
        navBar.setPreferredSize(new Dimension(width, 80));
        navBar.setBackground(new Color(88, 40, 127));
        this.navBar.setLayout(new GridBagLayout());
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(0, 15, 0, 15);

        g = new GrapheG(3);
        this.panel.add(g);
        this.panel.setVisible(true);
        this.panel.setLayout(null);

        this.addMouseListener(g);
        this.addMouseMotionListener(g);

        // c.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("CHOOSE YOUR MODE");
        title.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 70));
        title.setForeground(new Color(245, 237, 206));

        c.insets = new Insets(0, 30, 160, 30);
        c.gridwidth = 2;
        c.gridx = 0;
        c.gridy = 0;
        this.panel.add(title, c);
        c.gridwidth = 1;

        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        System.out.println(dim.getWidth() + " " + dim.width);
        this.setLocation(dim.width / 2 - this.getSize().width / 2,
                dim.height / 2 - this.getSize().height / 2 - 50);

    }

}
