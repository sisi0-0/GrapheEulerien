package gui.panes;

import gui.*;
import model.*;
import javax.swing.*;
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

    public ParametrePane(View view,Database data){
        this.view=view;
        database=data;
        retourner.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
               view.goToMenu(data);
            }
        });
        infoButton.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
               view.gotoInfoPane(data);
            }
        });
        this.setLayout(null);
        setLocationAndSize();
        addComponentsToContainer();
        setTexTFont();


    }
    public void setLocationAndSize() {
        Title.setBounds(198, 25, 320, 98);
        retourner.setBounds(642, 11, 89, 45);
        son.setBounds(268, 172, 201, 64);
        indefini.setBounds(268, 285, 201, 64);
        infoButton.setBounds(268, 395, 201, 71);


    }
    public void addComponentsToContainer() {
        add(Title);
        add(retourner);
        add(son);
        add(indefini);
        add(infoButton);

    }
    public void setTexTFont(){
        Title.setFont(new Font("STHupo", Font.ITALIC, 55));
		son.setFont(new Font("STHupo", Font.PLAIN, 30));
        indefini.setFont(new Font("STHupo", Font.PLAIN, 30));
        infoButton.setFont(new Font("STHupo", Font.PLAIN, 30));


    }


    
}
