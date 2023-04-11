package gui;

import java.awt.Dimension;
import java.awt.KeyEventDispatcher;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.EventQueue;


import javax.swing.*;

import gui.hamiltongame.JeuHamiltonien;
import gui.panes.*;
import model.Database;
import model.Sound;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.BorderLayout;




public class View extends JFrame implements KeyListener {

  private JPanel currentPane;
  private Database database;
  public static boolean soundBool;
  Action echape;

  public View(GuiHandler guiHandler) {
    setTitle("2022-AL1-GB");
    setResizable(true);
    setDefaultCloseOperation(EXIT_ON_CLOSE);

    

    setPreferredSize(new Dimension(Abstract.WIDTH+100, Abstract.HEIGHT));
    setResizable(true);
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    
    addComponentListener(new ComponentAdapter(){
        public void componentResized(ComponentEvent e){
         if(e.getComponent().getHeight()<Abstract.HEIGHT || e.getComponent().getWidth()<Abstract.WIDTH+100) {
        	 e.getComponent().setSize(Abstract.WIDTH+100, Abstract.HEIGHT);
         }
          

        }
      });
    
      database = new Database();

      currentPane = new Connexion(this, database);
      setLayout(new BorderLayout());
  
      // currentPane = new MenuPane(this, database);
     currentPane.setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));
     
  
     add(currentPane,BorderLayout.CENTER);
     pack();
  

   this.addKeyListener(this);
    this.setFocusable(true);
    requestFocusInWindow();



  }

  public void goToEditGraphe() {
    currentPane.getComponent(0).setFocusable(false);
    currentPane.setFocusable(false);
    remove(currentPane);
    currentPane = new EditGraphe(this, 4, database);
    add(currentPane);
    revalidate();
    this.setFocusable(true);
  }

  public void goToMenu() {

    remove(currentPane);
    currentPane = new MenuPane(this, database);
    add(currentPane);
    revalidate();
    // currentPane.getComponent(0).setFocusable(false);
    // currentPane.setFocusable(false);
    this.requestFocusInWindow();
  }

  public void goToConnection() {

    remove(currentPane);
    currentPane = new Connexion(this, database);
    add(currentPane);
    revalidate();
    this.requestFocusInWindow();
  }

  public void goToInscription() {
    this.setFocusable(true);
    remove(currentPane);
    currentPane = new InscriptionPane(this, database);
    add(currentPane);
    revalidate();
    this.requestFocusInWindow();
  }

  public void gotoParametrePane() {
    this.setFocusable(true);
    remove(currentPane);
    currentPane = new ParametrePane(this, database);
    add(currentPane);
    revalidate();
    this.requestFocusInWindow();
  }

  public void gotoInfoPane() {
    this.setFocusable(true);
    remove(currentPane);
    currentPane = new InfoPane(this, database);
    add(currentPane);
    revalidate();
    this.requestFocusInWindow();
  }

  public void goToGame() {
    this.setFocusable(true);
    remove(currentPane);
    currentPane = new JeuPane(this, 1, 4, false, database, 1);
    add(currentPane);
    revalidate();
    this.requestFocusInWindow();
  }

  public void gotoTrouveChemin() {
    this.setFocusable(true);
    remove(currentPane);
    currentPane = new JeuPane(this, 1, 5, false, database, 2);
    add(currentPane);
    revalidate();
  }

  public void goToGMode() {
    remove(currentPane);
    currentPane = new ModeJeu(this, database);
    add(currentPane);
    revalidate();
  }

  public void goToHamilton() {
    try {
      dispose();
      JeuHamiltonien jeu = new JeuHamiltonien(this, WIDTH, HEIGHT);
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

  public void goToSelection() {
    remove(currentPane);
    currentPane = new GameSelectionPane(this);
    add(currentPane);
    revalidate();
  }

  @Override
  public void keyTyped(KeyEvent e) {
    System.out
        .println(
            e.getKeyCode() + "\n" + e.toString() + "\n" + e.getID() + "\n" + (e.getKeyCode() == KeyEvent.VK_0));
    System.out.println("pppppp");
    if (e.getID() == 400) {
      System.out.println("esccaape");
      goToConnection();
    }

  }

  @Override
  public void keyPressed(KeyEvent e) {
  }

  @Override
  public void keyReleased(KeyEvent e) {
  }

  // @Override
  // public boolean dispatchKeyEvent(KeyEvent e) {
  // if (currentPane.getClass() == Connexion.class) {
  // System.out.println("llll");
  // } else if (currentPane.getClass() == MenuPane.class)
  // System.out.println("menuuuuu");
  // return true;
  // }

}
