package gui;

import java.awt.Dimension;
import javax.swing.*;
import gui.panes.*;
import model.Database;

import java.awt.Toolkit;
import java.awt.EventQueue;


public class View extends JFrame {
  private final int WIDTH = 1000;
  private final int HEIGHT = 800;

  private JPanel currentPane;
 

  public View(GuiHandler guiHandler) {
    setTitle("2022-AL1-GB");
    setPreferredSize(new Dimension(WIDTH, HEIGHT));
    setResizable(false);
    setDefaultCloseOperation(EXIT_ON_CLOSE);

    currentPane = new Connexion(this);
    add(currentPane);
    pack();

    Dimension dim = Toolkit.getDefaultToolkit().getScreenSize(); // pour mettre au centre de l'ecrant
    this.setLocation(dim.width / 2 - this.getSize().width / 2,
        dim.height / 2 - this.getSize().height / 2 - 50);

  }

  public void goToEditGraphe() {
	  try {

	      dispose();
	      EditGraphe edit = new EditGraphe(this, WIDTH, HEIGHT, 1);
	      edit.pack();
	      EventQueue.invokeLater(() -> {
	    	  edit.setVisible(true);
	      });
	    } catch (Exception e) {
	      e.printStackTrace();
	      JOptionPane.showMessageDialog(null, "This Window is not available right now.");
	    }
  }

  public void goToMenu(Database data) {
    remove(currentPane);
    currentPane = new MenuPane(this,data);
    add(currentPane);
    revalidate();
  }
  

  public void goToSettings() {
    remove(currentPane);
    currentPane = new SettingsPane(this);
    add(currentPane);
    revalidate();
  }
  public void goToConnection(){
    remove(currentPane);
    currentPane=new Connexion(this);
    add(currentPane);
    revalidate();
  }
  public void goToInscription(){
    remove(currentPane);
    currentPane=new InscriptionPane(this);
    add(currentPane);
    revalidate();
  }
  public void gotoParametrePane(Database data){
    remove(currentPane);
    currentPane=new ParametrePane(this, data);
    add(currentPane);
    revalidate();
  }
  public void gotoInfoPane(Database data){
    remove(currentPane);
    currentPane=new InfoPane(this, data);
    add(currentPane);
    revalidate();

  }

  public void goToGame() {
    try {

      dispose();
      Jeu jeu = new Jeu(this, WIDTH, HEIGHT, 1, 4, false);
      jeu.pack();
      jeu.setVisible(true);
      EventQueue.invokeLater(() -> {
        jeu.setVisible(true);
      });
      // currentPane = new Jeu(this,WIDTH, HEIGHT, 1, 4, false).getPanel();
      // add(currentPane);
      // revalidate();
    } catch (Exception e) {
      e.printStackTrace();
      JOptionPane.showMessageDialog(null, "This Window is not available right now.");
    }
  }

}
