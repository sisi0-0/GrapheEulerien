package gui.panes;

import javax.swing.*;

import gui.*;
import model.Database;
import model.Sound;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.HashMap;

public class MenuPane extends JPanel {

  private JLabel title;
  private JButton play, settings, exit, editGraphe;
  private JPanel buttons;
  JLabel ligne = Abstract.getDecoDragon();
  Database database;
  private JButton sonBtn;
  JPanel panel = new JPanel();

  HashMap<Component, ArrayList<Double>> scales = new HashMap<Component, ArrayList<Double>>();

  private int currentFrameWidth, currentFrameHeight;
  private ResizeListener resize;
  private View view;

  Action echape;

  public MenuPane(View view, Database data) {

	this.view=view;
    this.database = data;
    this.setLayout(null);
    this.setBackground(Abstract.appColor);
    this.setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));

    // this.echape = new Echape(view);
    // this.panel.getInputMap().put(KeyStroke.getKeyStroke("UP"),
    // "echapeAction");
    // this.panel.getActionMap().put("echapeAction", echape);

    // this.panel.requestFocusInWindow();
    
    title = new JLabel("MENU ");
    title.setHorizontalAlignment(JLabel.CENTER);
    title.setFont(Abstract.titleFont1);
    title.setForeground(Abstract.titleColor);

    buttons = new JPanel();
    buttons.setBackground(Abstract.appColor);
    buttons.setLayout(new GridBagLayout());

    play = Abstract.createbutton("JOUER");
    play.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent arg0) {
        Sound.btn();
        view.goToGMode();
      }

    });

    settings = Abstract.createbutton("Parametres");
    settings.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent arg0) {
        Sound.btn();
        view.gotoParametrePane();
      }

    });

    editGraphe = Abstract.createbutton("EDITER GRAPHE");
    editGraphe.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent arg0) {
    	  if(database.getUserInfo().get("id").equals("1")) {
    		  Sound.btn();
    	      view.goToEditGraphe();
    		  
    	  }else {
    		  Sound.warning();
    		  setMessageErreur("Access denied. Admin only");
    		  
    	  }
        
      }

    });

    exit = Abstract.createbutton("Quitter");
    exit.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent arg0) {
        Sound.btn();
        view.goToConnection();
      }

    });
    this.sonBtn = new JButton();
    addButtons();
    addElements();
    currentFrameHeight = 800;
    currentFrameWidth = 1000;

    resize = new ResizeListener(this);
    // this.updateScalesForAllComponent();
    // change the size of currentScreenSize Value to resize all java components

    addComponentListener(new ComponentAdapter() {
      public void componentResized(ComponentEvent e) {
        currentFrameWidth = e.getComponent().getWidth();
        currentFrameHeight = e.getComponent().getHeight();
        // System.out.println(e.getComponent());
        resize.setCurrentH(currentFrameHeight);
        resize.setCurrentW(currentFrameWidth);
        resize.ResizeAllComponent();

        resetAllComponentFont();
        
      }
    });
    
   
  }

  private void addElements() {
    this.panel.setBounds(0, 0, Abstract.WIDTH, Abstract.HEIGHT);
    this.panel.setLayout(null);
    this.panel.setBackground(Abstract.appColor);
    this.sonBtn.setBackground(Abstract.appColor);
    this.sonBtn.setIcon(Abstract.iconSoundOff);

    this.sonBtn.setBounds(Abstract.WIDTH - 60, 10, Abstract.iconSoundOn.getIconWidth() + 10,
        Abstract.iconSoundOn.getIconHeight() + 10);
    this.sonBtn.setFocusable(false);
    sonBtn.addMouseListener(new MouseAdapter() {
      public void mouseClicked(MouseEvent evt) {
        View.soundBool = !View.soundBool;
        if (!View.soundBool) {
          sonBtn.setIcon(Abstract.iconSoundOff);
          Sound.stopMusic();
          
        } else {
          sonBtn.setIcon(Abstract.iconSoundOn);
          Sound.playMusic();

        }
        resize.ResizeComponent(sonBtn, true);
      }
    });
    this.sonBtn.setBorderPainted(false);
    this.panel.add(sonBtn);

    title.setBounds(Abstract.WIDTH / 2 - 200, sonBtn.getY() + 60, 400, 100);
    this.panel.add(title);

    this.ligne.setBounds(200, this.title.getY() + this.title.getHeight()+50, Abstract.WIDTH, 50);
    this.panel.add(ligne);

    this.buttons.setBounds((Abstract.WIDTH / 2) - 250, ligne.getY() + ligne.getHeight() + 40, 500, 500);
    this.panel.add(buttons);

    this.add(panel);
   
    
  }

  private void addButtons() {
    GridBagConstraints c = new GridBagConstraints();
    c.insets = new Insets(0, 100, 20, 100);
    c.fill = GridBagConstraints.HORIZONTAL;
    c.gridx = 0;
    c.gridy = 0;
    buttons.add(play, c);
    c.gridy++;
    buttons.add(settings, c);
    c.gridy++;
    buttons.add(editGraphe, c);
    c.gridy++;
    buttons.add(exit, c);
  }

 
  public void resetAllComponentFont() {
    title.setFont(Abstract.changeSizeTitleFont(currentFrameWidth));
    buttons.setFont(Abstract.changeSizeFontG(currentFrameWidth));
    sonBtn.setFont(Abstract.changeSizeFontG(currentFrameWidth));
    ligne.setFont(Abstract.changeSizeFontFantasy(currentFrameWidth));
    play.setFont(Abstract.changeSizeFontG(currentFrameWidth));
    exit.setFont(Abstract.changeSizeFontG(currentFrameWidth));
    settings.setFont(Abstract.changeSizeFontG(currentFrameWidth));
    editGraphe.setFont(Abstract.changeSizeFontG(currentFrameWidth));
    repaint();
  }
  private void setMessageErreur(String msg) {
      JOptionPane.showMessageDialog(view, msg, "ERREUR", JOptionPane.ERROR_MESSAGE);
  }

}
