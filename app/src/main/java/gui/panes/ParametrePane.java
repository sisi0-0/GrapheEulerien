package gui.panes;

import gui.*;
import model.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.*;

public class ParametrePane extends JPanel {
    JLabel title = new JLabel("Parametre ");
    JLabel ligne = Abstract.getDecoDragon();
    JButton retourner, son, indefini, infoButton;
    View view;
    Database database;
    private JPanel boutons;

    public ParametrePane(View view, Database data) {
        this.view = view;
        database = data;
        this.setLayout(null);
        this.setBackground(Abstract.appColor);
        this.setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));

        this.retourner = new JButton();
        retourner.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Sound.btn();
                view.goToMenu();
            }
        });

        title.setFont(Abstract.titleFont1);
        title.setForeground(Abstract.titleColor);
        title.setHorizontalAlignment(JLabel.CENTER);

        this.son = Abstract.createbutton("SON");
        this.son.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // View.soundBool = !View.soundBool;
            }
        });

        indefini = Abstract.createbutton("A voir");
        indefini.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Sound.btn();
                System.out.println("indefini");
            }
        });

        infoButton = Abstract.createbutton("Information");
        infoButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Sound.btn();
                view.gotoInfoPane();
            }
        });

        boutons = new JPanel();

        setStyle();
        addElements();

    }

    private void setStyle() {
        retourner.setIcon(Abstract.iconRetour);
        retourner.setBackground(Abstract.appColor);
        retourner.setBorderPainted(false);
        retourner.setBounds(10, 10, Abstract.iconRetour.getIconWidth() + 10, Abstract.iconRetour.getIconHeight() + 10);
        this.retourner.setFocusable(false);

        title.setBounds(Abstract.WIDTH / 2 - 400, retourner.getY() + 60, 800, 100);
        this.ligne.setBounds(200, this.title.getY() + this.title.getHeight(), Abstract.WIDTH, 50);
        this.add(ligne);

        boutons.setBackground(Abstract.appColor);
        boutons.setBounds((Abstract.WIDTH / 2) - 200, ligne.getY() + ligne.getHeight() + 40, 400, 400);

    }

    private void addButtons() {
        boutons.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(0, 100, 20, 100);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridx = 0;
        c.gridy = 0;
        boutons.add(son, c);
        c.gridy++;
        boutons.add(indefini, c);
        c.gridy++;
        boutons.add(infoButton, c);
    }

    private void addElements() {
        addButtons();
        this.add(retourner);
        this.add(title);
        this.add(boutons);
    }

}
