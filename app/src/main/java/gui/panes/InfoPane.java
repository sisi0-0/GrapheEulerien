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
import javax.swing.plaf.InsetsUIResource;
import javax.swing.border.EtchedBorder;

public class InfoPane  extends JPanel {
    JButton retourner = new JButton("retourner");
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
    Font titleFont = new Font("Courier", Font.BOLD, 70);
    Font buttonFont = new Font("Courier", Font.BOLD, 27);
    Color backcolor=new Color(68, 60, 104);
    int TextHeight=60;
    int TextWight=300;
    int vgap=50;
    int hgap=50;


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
        retourner.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
               view.gotoParametrePane(data);
            }
        });
        this.setBackground(backcolor);
        this.setStyle();
        
    }
    public void setLocationAndSize() {
        retourner.setBounds(10, 11, TextWight, TextHeight);
        Title.setBounds(200, 50+vgap, TextWight+400, TextHeight);
        vgap+=50;

        panel.setBorder(new TitledBorder(new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(160, 160, 160)), "Icon", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 0)));
        panel.setBounds(46, 111+vgap, 300,300 );
        panel.add(img);
        
        idlabel.setBounds(350+hgap, 143+vgap, TextWight, TextHeight);
        pseudolabel.setBounds(350+hgap, 227+vgap,TextWight, TextHeight);
        niveaulabel.setBounds(97, 333+200, TextWight, TextHeight);
        bonuslabel.setBounds(97, 404+200, TextWight, TextHeight);
        niveau_actuelle.setBounds(330, 333+200, TextWight, TextHeight);
        nbr_indice.setBounds(330, 401+200, TextWight, TextHeight);
        ID.setBounds(467+hgap, 143+vgap, TextWight, TextHeight);
        pseudo.setBounds(467+hgap, 227+vgap, TextWight, TextHeight);
    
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
    public void setStyle(){
       
        for(int i=0;i<this.getComponentCount();i++){
            this.getComponent(i).setFont(buttonFont);
            this.getComponent(i).setForeground(Color.white);
            this.getComponent(i).setBackground(backcolor);
            //panel.getComponent(i).setPreferredSize(new Dimension(300,60));
        }
        Title.setHorizontalAlignment(SwingConstants.CENTER);
        Title.setFont(titleFont);
    
    }

}









    

