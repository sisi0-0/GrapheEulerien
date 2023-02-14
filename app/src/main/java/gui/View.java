package gui;

import java.awt.Dimension;
import javax.swing.*;
import gui.panes.*;
import model.Database;

import java.awt.event.*;
import java.awt.Toolkit;


public class View extends JFrame {
  private final int WIDTH = 1000;
  private final int HEIGHT = 800;

  private JPanel currentPane;
  private JMenuBar menuBar;
  private JMenu menu;
  private JMenuItem menuItem;

  public View(GuiHandler guiHandler) {
    setTitle("2022-AL1-GB");
    setPreferredSize(new Dimension(WIDTH, HEIGHT));
    setResizable(false);
    setDefaultCloseOperation(EXIT_ON_CLOSE);                                                                                                                                                                    

    menuBar = new JMenuBar();
    menu = new JMenu("Utilitaire");
    menu.setMnemonic(KeyEvent.VK_M);
    menuBar.add(menu);

    menuItem = new JMenuItem("Sandbox");
    menuItem.setMnemonic(KeyEvent.VK_S);
    menuItem.addActionListener(
        (ActionEvent e) -> {
          goToSandBox();
        });
    menu.add(menuItem);

    menuItem = new JMenuItem("Retour au menu");
    menuItem.setMnemonic(KeyEvent.VK_R);
    menuItem.addActionListener(
        (ActionEvent e) -> {
          goToMenu();
        });
    menu.add(menuItem);

    menu.addSeparator();

    menuItem = new JMenuItem("Quitter");
    menuItem.setMnemonic(KeyEvent.VK_Q);
    menuItem.addActionListener(
        (ActionEvent e) -> {
          guiHandler.close();
        });
    menu.add(menuItem);

    setJMenuBar(menuBar);

    currentPane = new Connexion(this);
    add(currentPane);
    pack();

    Dimension dim = Toolkit.getDefaultToolkit().getScreenSize(); // pour mettre au centre de l'ecrant
    this.setLocation(dim.width / 2 - this.getSize().width / 2,
            dim.height / 2 - this.getSize().height / 2 - 50);

  }

  private void goToSandBox() {
    remove(currentPane);
    currentPane = new SandBoxPane(this);
    add(currentPane);
    revalidate();
  }

  public void goToMenu(Database data) {
    remove(currentPane);
    currentPane = new MenuPane(this,data);
    add(currentPane);
    revalidate();
  }
  public void goToMenu() {
    remove(currentPane);
    currentPane = new MenuPane(this);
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

  public void goToGame(){
    try {
      remove(currentPane);
      currentPane = new Jeu(WIDTH,HEIGHT,1).getPanel();
      add(currentPane);
      revalidate();
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "This Window is not available right now.");
    }
  }

  
}
