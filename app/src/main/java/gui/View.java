package gui;

import java.awt.Dimension;
import java.awt.KeyEventDispatcher;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.*;
import gui.panes.*;
import model.Database;
import model.Sound;

public class View extends JFrame implements KeyListener {

  private JPanel currentPane;
  private Database database;
  public static boolean soundBool;
  Action echape;

  public View(GuiHandler guiHandler) {
    setTitle("2022-AL1-GB");
    setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));
    setResizable(true);
    setDefaultCloseOperation(EXIT_ON_CLOSE);

    this.addKeyListener(this);
    this.setFocusable(true);
    requestFocusInWindow();

    // this.echape = new Echape(this);
    // getInputMap().put(KeyStroke.getKeyStroke("ENTER"), "enterAction");
    // getActionMap().put("enterAction", echape);
    // setFocusTraversalKeysEnabled(false);
    // addComponentListener(new ComponentAdapter() {
    // public void componentResized(ComponentEvent e) {
    // if (e.getComponent().getHeight() < Abstract.HEIGHT ||
    // e.getComponent().getWidth() < Abstract.WIDTH + 100) {
    // e.getComponent().setSize(Abstract.WIDTH + 100, Abstract.HEIGHT);
    // }
    //
    // }
    // });

    database = new Database();
    currentPane = new Connexion(this, database);
    // currentPane = new MenuPane(this, database); // si on veut directement passer
    // a menu sans la base
    currentPane.setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));
    add(currentPane);
    // currentPane.setFocusable(true);
    // currentPane.requestFocusInWindow();

    // setLayout(new BorderLayout());

    // currentPane = new MenuPane(this, database);
    // currentPane.setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));
    //
    //
    // add(currentPane,BorderLayout.CENTER);
    // pack();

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
    // this.setFocusable(true);
    // currentPane.getComponent(0).setFocusable(false);
    // currentPane.setFocusable(false);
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

  public void goToHamilton() {
    Sound.warning();
    JOptionPane.showMessageDialog(this, "Ce mode n'est pas encore disponible.", "ERREUR",
        JOptionPane.ERROR_MESSAGE);
  }

  public void goToGMode() {
    remove(currentPane);
    currentPane = new ModeJeu(this, database);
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
