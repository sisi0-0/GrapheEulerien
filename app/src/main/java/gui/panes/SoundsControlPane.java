package gui.panes;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.sound.sampled.FloatControl;
import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import gui.Abstract;
import gui.View;
import gui.panes.Actions.Echape;
import gui.panes.Actions.Retour;
import model.Sound;

public class SoundsControlPane extends JPanel {
	JLabel title=Abstract.titreJlabel("Sounds Controls", Abstract.titleSize);
	JLabel ligne=Abstract.getDecoDragon();
	JSlider BGMControl=new JSlider(-40,6);
	JSlider effetControl=new JSlider(-40,6);
	Action echape, retourArr;
	View view;
	JButton retourner;
	
	public SoundsControlPane(View view) {
		this.view=view;
		this.setLayout(null);
		title.setBounds(Abstract.WIDTH / 2 - 500, 60, 1000, 100);
		this.add(title);
	    ligne.setBounds(200, this.title.getY() + this.title.getHeight() + 25, Abstract.WIDTH+200, 100);
	    this.add(ligne);
	    //BGM//
	    BGMControl.addChangeListener(new ChangeListener() {

			@Override
			public void stateChanged(ChangeEvent e) {
				if(BGMControl.getValue() == -40.0) {
					Sound.setBGMVolume(-80.0f);
				}
				Sound.setBGMVolume((float)BGMControl.getValue());
				
			}
	    	
	    });
	    JLabel BGM=Abstract.gameJlabel("BGM Sound ", Abstract.textSize);
	    BGMControl.setBounds(200+Abstract.bntWidth, ligne.getY()+ligne.getHeight()+25, 200, 40);
	    BGMControl.setValue(6);
	    BGMControl.setBackground(Abstract.appColor);
	    BGM.setBounds(10,ligne.getY()+ligne.getHeight()+25 ,Abstract.bntWidth ,Abstract.btnheight );
	    this.add(BGM);
	    this.add(BGMControl);
	    
	    this.setBackground(Abstract.appColor);
	   
	    
	    
	    //EFFET//
	    
	    effetControl.addChangeListener(new ChangeListener() {

			@Override
			public void stateChanged(ChangeEvent e) {
				if(effetControl.getValue() == -40.0) {
					Sound.seteffetVolume(-80.0f);
				}
				Sound.seteffetVolume((float)effetControl.getValue());
				
			}
	    	
	    });
	    JLabel effet=Abstract.gameJlabel("Effet Sound ", Abstract.textSize);
	    effetControl.setBounds(200+Abstract.bntWidth, BGM.getY()+BGM.getHeight()+25, 200, 40);
	    effetControl.setBackground(Abstract.appColor);
	    effetControl.setValue(6);
	    effet.setBounds(10,BGM.getY()+BGM.getHeight()+25 ,Abstract.bntWidth,Abstract.btnheight );
	    this.add(effet);
	    this.add(effetControl);
	    
	    this.retourner = new JButton();
        retourner.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Retour.retourArriere(view, SoundsControlPane.this);
            }
        });
	    retourner.setIcon(Abstract.iconRetour);
        retourner.setBackground(Abstract.appColor);
        retourner.setBorderPainted(false);
        retourner.setBounds(10, 10, Abstract.iconRetour.getIconWidth() + 10,
                Abstract.iconRetour.getIconHeight() + 10);
        this.retourner.setFocusable(false);
        this.add(retourner);
	    
	    
	    // ---------------touches-----------------------

	    this.echape = new Echape(view);
	    this.getInputMap().put(KeyStroke.getKeyStroke(view.touche.toucheTakan[2]), "echapeAction");
	    this.getActionMap().put("echapeAction", echape);

	    this.retourArr = new Retour(view, this);
	    this.getInputMap().put(KeyStroke.getKeyStroke(view.touche.toucheTakan[1]), "retourArrAction");
	    this.getActionMap().put("retourArrAction", retourArr);
	    

	}
	
	
	
}
