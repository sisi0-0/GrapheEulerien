package gui.panes;

import gui.*;
import model.*;
import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.HashMap;

import javax.swing.border.TitledBorder;
import javax.swing.border.EtchedBorder;

public class InfoPane extends JPanel {
    JButton retourner;
    JLabel Title = new JLabel("Info du Joueur");
    JPanel panel = new JPanel();
    JLabel img = new JLabel("Photo");
    JLabel idlabel = new JLabel("ID :");
    JLabel pseudolabel = new JLabel("Pseudo : ");
    JLabel niveaulabel = new JLabel("Niveau :");
    JLabel bonuslabel = new JLabel("Bonus :");
    JLabel niveau_actuelle = new JLabel("New label");
    JLabel nbr_indice = new JLabel("New label");
    JLabel ID = new JLabel("New label");
    JLabel pseudo = new JLabel("New label");
    int TextHeight = 60;
    int TextWight = 300;
    int vgap = 50;
    int hgap = 50;

    public InfoPane(View view, Database data) {
        HashMap<String, String> userinfo = data.getUserInfo();
        ID.setText(userinfo.get("id"));
        pseudo.setText(userinfo.get("pseudo"));
        nbr_indice.setText(userinfo.get("nbr_indice"));
        niveau_actuelle.setText(userinfo.get("niveau_actuelle"));
        System.out.println(userinfo.get("img"));
        img.setText("");
        File f = new File("src/main/resources/" + userinfo.get("img"));
        img.setIcon(new ImageIcon(f.getAbsolutePath()));
        this.setLayout(null);
        this.setLocationAndSize();
        this.addComponentsToContainer();

        retourner = new JButton();
        retourner.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Sound.btn();
                view.gotoParametrePane();
            }
        });
        this.setBackground(Abstract.appColor);
        this.setStyle();

    }

    public void setLocationAndSize() {
        retourner.setIcon(Abstract.iconRetour);
        retourner.setBackground(Abstract.appColor);
        retourner.setBorderPainted(false);
        retourner.setBounds(10, 10, Abstract.iconRetour.getIconWidth() + 10, Abstract.iconRetour.getIconHeight() + 10);
        this.retourner.setFocusable(false);
        Title.setBounds(200, 50 + vgap, TextWight + 400, TextHeight);
        vgap += 50;

        panel.setBorder(new TitledBorder(
                new EtchedBorder(EtchedBorder.RAISED, Color.BLACK, Abstract.appColor), "Icon",
                TitledBorder.LEADING, TitledBorder.TOP, Abstract.titleFont1, Abstract.titleColor));
        panel.setBounds(46, 150 + vgap, 300, 300);
        panel.add(img);

        idlabel.setBounds(320 + hgap, 143 + vgap, TextWight, TextHeight);
        pseudolabel.setBounds(320 + hgap, 227 + vgap, TextWight, TextHeight);
        niveaulabel.setBounds(320 + hgap, 310 + vgap, TextWight, TextHeight);
        bonuslabel.setBounds(320 + hgap, 394 + vgap, TextWight, TextHeight);
        niveau_actuelle.setBounds(467 + hgap, 310 + vgap, TextWight, TextHeight);
        nbr_indice.setBounds(467 + hgap, 394 + vgap, TextWight, TextHeight);
        ID.setBounds(467 + hgap, 143 + vgap, TextWight, TextHeight);
        pseudo.setBounds(467 + hgap, 227 + vgap, TextWight, TextHeight);

    }

    public void addComponentsToContainer() {
        add(retourner);
        add(Title);
        add(panel);
        add(idlabel);
        add(pseudolabel);
        add(niveaulabel);
        add(bonuslabel);
        add(niveau_actuelle);
        add(nbr_indice);
        add(ID);
        add(pseudo);
    }

    public void setStyle() {

        for (int i = 1; i < this.getComponentCount(); i++) {
            this.getComponent(i).setFont(Abstract.textFont1);
            this.getComponent(i).setForeground(Abstract.textColor);
            this.getComponent(i).setBackground(Abstract.appColor);
            // panel.getComponent(i).setPreferredSize(new Dimension(300,60));
        }
        Title.setHorizontalAlignment(SwingConstants.CENTER);
        Title.setFont(Abstract.titleFont1);

    }

}
