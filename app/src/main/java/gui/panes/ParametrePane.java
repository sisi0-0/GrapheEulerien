package gui.panes;

import gui.*;
import model.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Font;

public class ParametrePane extends JPanel {
    JLabel Title = new JLabel("PARAMETRE");
    JButton retourner = new JButton("retourner");
    JButton son = new JButton("SON");
    JButton indefini = new JButton("A voir");
    JButton infoButton = new JButton("Info");
    View view;
    Database database;
    Font titleFont = new Font("Courier", Font.BOLD, 70);
    Font buttonFont = new Font("Courier", Font.BOLD, 27);
    Color backcolor = new Color(68, 60, 104);
    int TextHeight = 60;
    int TextWight = 300;
    int vgap = 100;
    int hgap = 50;

    public ParametrePane(View view, Database data) {
        this.view = view;
        database = data;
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
        this.setLayout(null);
        setLocationAndSize();
        addComponentsToContainer();
        this.setBackground(backcolor);
        this.setStyle();

    }

    public void setLocationAndSize() {
        retourner.setBounds(10 + hgap, 11, TextWight, TextHeight);
        Title.setBounds(198 + hgap, 25 + vgap, TextWight + 200, TextHeight);
        son.setBounds(268 + hgap, 172 + vgap, TextWight, TextHeight);
        indefini.setBounds(268 + hgap, 285 + vgap, TextWight, TextHeight);
        infoButton.setBounds(268 + hgap, 395 + vgap, TextWight, TextHeight);

    }

    public void addComponentsToContainer() {
        add(Title);
        add(retourner);
        add(son);
        add(indefini);
        add(infoButton);

    }

    public void setTexTFont() {
        Title.setFont(new Font("STHupo", Font.ITALIC, 55));
        son.setFont(new Font("STHupo", Font.PLAIN, 30));
        indefini.setFont(new Font("STHupo", Font.PLAIN, 30));
        infoButton.setFont(new Font("STHupo", Font.PLAIN, 30));

    }

    public void setStyle() {

        for (int i = 0; i < this.getComponentCount(); i++) {
            this.getComponent(i).setFont(buttonFont);
            this.getComponent(i).setForeground(Color.white);
            this.getComponent(i).setBackground(backcolor);
            // panel.getComponent(i).setPreferredSize(new Dimension(300,60));
        }
        Title.setHorizontalAlignment(SwingConstants.CENTER);
        Title.setFont(titleFont);

    }

}
