package gui;

import java.awt.Dimension;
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
    // setPreferredSize(new Dimension(Abstract.WIDTH + 100, Abstract.HEIGHT));
    setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));
    setResizable(true);
    setDefaultCloseOperation(EXIT_ON_CLOSE);

    // addComponentListener(new ComponentAdapter() {
    // public void componentResized(ComponentEvent e) {
    // // if (e.getComponent().getHeight() < Abstract.HEIGHT ||
    // // e.getComponent().getWidth() < Abstract.WIDTH + 100) {
    // // e.getComponent().setSize(Abstract.WIDTH + 100, Abstract.HEIGHT);
    // // }
    // if (e.getComponent().getHeight() < Abstract.HEIGHT ||
    // e.getComponent().getWidth() < Abstract.WIDTH) {
    // e.getComponent().setSize(Abstract.WIDTH, Abstract.HEIGHT);
    // }
    // }
    // });

    database = new Database();

    currentPane = new Connexion(this, database);
    currentPane.requestFocusInWindow();
    // setLayout(new BorderLayout());

    // currentPane = new MenuPane(this, database);
    // currentPane = new CreationGraphe(this, false);
    currentPane.setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));
    //
    // add(currentPane, BorderLayout.CENTER);
    pack();

    // this.addKeyListener(this);
    // this.setFocusable(true);
    // requestFocusInWindow();
    add(currentPane);

  }

  // -------------Fenetre de connexion--------------------

  public void goToConnection() {
    this.setFocusable(false);
    currentPane.setFocusable(false);
    remove(currentPane);
    currentPane = new Connexion(this, database);
    add(currentPane);
    revalidate();
    currentPane.setFocusable(true);
    currentPane.requestFocusInWindow();
  }

  // -------------Fenetre pour inscription du joueur--------------------

  public void goToInscription() {
    this.setFocusable(false);
    currentPane.setFocusable(false);
    remove(currentPane);
    currentPane = new InscriptionPane(this, database);
    add(currentPane);
    revalidate();
    currentPane.setFocusable(true);
    currentPane.requestFocusInWindow();
  }

  // -------------Fenetre pour Le Menu--------------------z
  public void goToMenu() {
    this.setFocusable(false);
    currentPane.setFocusable(false);
    remove(currentPane);
    currentPane = new MenuPane(this, database);
    add(currentPane);
    revalidate();
    currentPane.setFocusable(true);
    currentPane.requestFocusInWindow();
  }

  // -------------Fenetre Parametre --------------------
  public void gotoParametrePane() {
    currentPane.setFocusable(false);
    remove(currentPane);
    currentPane = new ParametrePane(this, database);
    add(currentPane);
    revalidate();
    currentPane.setFocusable(true);
    currentPane.requestFocusInWindow();
  }

  // -------------Fenetre pour Voir les infrormations du joueur---

  public void gotoInfoPane() {
    currentPane.setFocusable(false);
    remove(currentPane);
    currentPane = new InfoPane(this, database);
    add(currentPane);
    revalidate();
    currentPane.setFocusable(true);
    currentPane.requestFocusInWindow();
  }

  // -------------Fenetre pour choisir le Mode de Jeu ----

  public void goToModeJeu() {
    currentPane.setFocusable(false);
    remove(currentPane);
    currentPane = new ModeJeu(this);
    add(currentPane);
    revalidate();
    currentPane.setFocusable(true);
    currentPane.requestFocusInWindow();
  }

  // -------------Fenetre pour choisir le Niveau de difficulté----

  public void goToNiveau(int modeDeJeu) {
    currentPane.setFocusable(false);
    remove(currentPane);
    currentPane = new Niveau(this, modeDeJeu);
    add(currentPane);
    revalidate();
    currentPane.setFocusable(true);
    currentPane.requestFocusInWindow();
  }

  // -------------Fenetre pour le choix du graphes -------------------

  public void goToNiveauGraphe(int modeDeJeu, char niveau) {
    currentPane.setFocusable(false);
    remove(currentPane);
    currentPane = new NiveauGraphe(this, modeDeJeu, niveau);
    add(currentPane);
    revalidate();
    currentPane.setFocusable(true);
    currentPane.requestFocusInWindow();
  }

  // -------------Fenetre pour Le Jeu classique --------------------

  public void goToGame(int mode, char niveau, int nGraphe) {
    currentPane.setFocusable(false);

    // tomporairement pour les graphe vu qu'on a pas 5 et j'ai mis nbgraphe 5
    remove(currentPane);
    currentPane = new JeuPane(this, 4, false, database, mode, niveau, nGraphe);
    add(currentPane);
    revalidate();
    currentPane.setFocusable(true);
    currentPane.requestFocusInWindow();
  }

  // public void goToHamilton() {
  // Sound.warning();
  // JOptionPane.showMessageDialog(this, "Ce mode n'est pas encore disponible.",
  // "ERREUR",
  // JOptionPane.ERROR_MESSAGE);
  // }
  public void goToHamilton() {
    try {
      dispose();
      JeuHamiltonien jeu = new JeuHamiltonien(this, Abstract.WIDTH, Abstract.HEIGHT);
      jeu.pack();
      jeu.setVisible(true);
      EventQueue.invokeLater(() -> {
        jeu.setVisible(true);
      });
    } catch (Exception e) {
      e.printStackTrace();
      JOptionPane.showMessageDialog(null, "This Window is not available right now.");
    }
  }

  // -------------Fenetre pour les Graphes --------------------
  public void goToModeEdit() {
    currentPane.setFocusable(false);
    remove(currentPane);
    currentPane = new ModeEdit(this);
    add(currentPane);
    revalidate();
  }

  // -------------Fenetre Pour la creation d'un graphe -------------------

  public void goToModeOriente() {
    currentPane.setFocusable(false);
    remove(currentPane);
    currentPane = new ModeOriente(this);
    add(currentPane);
    revalidate();
    currentPane.setFocusable(true);
    currentPane.requestFocusInWindow();
  }

  public void goToCreationGraphe(boolean oriente) {
    currentPane.setFocusable(false);
    remove(currentPane);
    currentPane = new CreationGraphe(this, oriente);
    add(currentPane);
    revalidate();
    currentPane.setFocusable(true);
    currentPane.requestFocusInWindow();
  }

  // -------------Fenetre pour Editer les graphes --------------------

  public void goToEditGraphe() {
    Sound.warning();
    JOptionPane.showMessageDialog(this, "Ce mode n'est pas encore disponible.", "ERREUR",
        JOptionPane.ERROR_MESSAGE);
  }

  // -------------------------------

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
    if (e.getKeyCode() == KeyEvent.VK_Q) {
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
