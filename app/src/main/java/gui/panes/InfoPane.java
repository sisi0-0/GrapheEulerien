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

public class InfoPane  extends JPanel {
    JButton retourner = new JButton("retourner");
    JLabel Title = new JLabel("Info du Joueur");
    JPanel panel = new JPanel();
    JLabel img = new JLabel("Photo");
    JLabel idlabel = new JLabel("ID :");
    JLabel pseudolabel = new JLabel("Peudo : ");
    JLabel niveaulabel = new JLabel("Niveau :");
    JLabel bonuslabel = new JLabel("Bonus :");
    JLabel niveau_actuelle = new JLabel("New label");
    JLabel nbr_indice = new JLabel("New label");
    JLabel ID = new JLabel("New label");
    JLabel pseudo = new JLabel("New label");

    public InfoPane(View view , Database data){
        HashMap<String,String> userinfo=data.getUserInfo();
        ID.setText(userinfo.get("id"));
        pseudo.setText(userinfo.get("pseudo"));
        nbr_indice.setText(userinfo.get("nbr_indice"));
        niveau_actuelle.setText(userinfo.get("niveau_actuelle"));
        System.out.println(userinfo.get("img"));
        img.setText("");
        String path="./app/src/main/Ressources/"+userinfo.get("img");
        img.setIcon(new ImageIcon(path));
        
        this.setLayout(null);
        this.setLocationAndSize();
        this.addComponentsToContainer();
        this.setTextFont();
        retourner.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
               view.gotoParametrePane(data);
            }
        });
        
    }
    public void setLocationAndSize() {
        retourner.setBounds(10, 11, 78, 34);
        Title.setBounds(239, 29, 277, 89);
        panel.setBorder(new TitledBorder(new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(160, 160, 160)), "Icon", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 0)));
		panel.setBounds(46, 111, 217, 180);
        panel.add(img);
        img.setBounds(6, 16, 205, 158);
        idlabel.setBounds(320, 143, 104, 41);
        pseudolabel.setBounds(320, 227, 141, 41);
        niveaulabel.setBounds(97, 333, 70, 34);
        bonuslabel.setBounds(97, 404, 70, 34);
        niveau_actuelle.setBounds(320, 333, 78, 41);
        nbr_indice.setBounds(320, 401, 78, 40);
        ID.setBounds(467, 143, 104, 41);
        pseudo.setBounds(467, 227, 124, 47);

    }
    public void addComponentsToContainer(){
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
    public void setTextFont(){
        Title.setHorizontalAlignment(SwingConstants.CENTER);
		Title.setFont(new Font("STHupo", Font.ITALIC, 38));

    }












    
}
