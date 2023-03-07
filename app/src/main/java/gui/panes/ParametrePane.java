package gui.panes;

import gui.*;
import model.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.*;

public class ParametrePane extends JPanel {
    JLabel Title = new JLabel("Parametre ");
    JButton retourner = Abstract.createbutton("retourner");
    JButton son = Abstract.createbutton("SON");
    JButton indefini = Abstract.createbutton("A voir");
    JButton infoButton = Abstract.createbutton("Info");
    View view;
    Database database;
    private JPanel buttons;
    // int TextHeight = 60;
    // int TextWight = 300;
    // int vgap = 100;
    // int hgap = 50;

    public ParametrePane(View view, Database data) {
        this.view = view;
        database = data;
        this.setLayout(new GridBagLayout());
        this.setBackground(Abstract.appColor);
        this.setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));

        retourner.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                view.goToMenu();
            }
        });
        infoButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                view.gotoInfoPane();
            }
        });

        buttons = new JPanel();
        buttons.setBackground(Abstract.appColor);
        buttons.setLayout(new GridBagLayout());

        addButtons();
        setStyle();
        addElements();

    }

    public void setStyle() {
        Title.setFont(Abstract.titleFont1);
        Title.setForeground(Abstract.titleColor);
        Title.setHorizontalAlignment(JLabel.CENTER);
        // retourner.setBounds(10 + hgap, 11, TextWight, TextHeight);
        // Title.setBounds(198 + hgap, 25 + vgap, TextWight + 200, TextHeight);
        // son.setBounds(268 + hgap, 172 + vgap, TextWight, TextHeight);
        // indefini.setBounds(268 + hgap, 285 + vgap, TextWight, TextHeight);
        // infoButton.setBounds(268 + hgap, 395 + vgap, TextWight, TextHeight);

    }

    private void addButtons() {
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(0, 100, 20, 100);
        c.gridx = 0;
        c.gridy = 0;
        buttons.add(son, c);
        c.gridy++;
        buttons.add(indefini, c);
        c.gridy++;
        buttons.add(infoButton, c);
    }

    private void addElements() {
        GridBagConstraints c = new GridBagConstraints();
        // c.insets = new Insets(0, 0, 10, 0);
        c.gridx = 0;
        c.gridy = 0;
        this.add(retourner, c);
        c.gridy++;
        c.insets = new Insets(100, 100, 10, 100);
        c.gridx++;
        c.gridwidth = 2;
        this.add(Title, c);
        c.gridy++;
        c.gridx--;
        c.gridwidth = 1;
        this.add(buttons, c);
        c.gridx++;
        this.add(new JLabel("    "), c);
    }

}
