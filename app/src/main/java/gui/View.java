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
    setPreferredSize(new Dimension(Abstract.WIDTH + 100, Abstract.HEIGHT));
    // setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));
    setResizable(true);
    setDefaultCloseOperation(EXIT_ON_CLOSE);

    addComponentListener(new ComponentAdapter() {
      public void componentResized(ComponentEvent e) {
        if (e.getComponent().getHeight() < Abstract.HEIGHT || e.getComponent().getWidth() < Abstract.WIDTH + 100) {
          e.getComponent().setSize(Abstract.WIDTH + 100, Abstract.HEIGHT);
        }
      }
    });

    database = new Database();

    currentPane = new Connexion(this, database);
    setLayout(new BorderLayout());

    // currentPane = new MenuPane(this, database);
    currentPane.setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));

    add(currentPane, BorderLayout.CENTER);
    pack();

    this.addKeyListener(this);
    this.setFocusable(true);
    requestFocusInWindow();

    // database = new Database();
    // currentPane = new Connexion(this, database);
    // // currentPane = new MenuPane(this, database); // si on veut directement
    // passer
    // // a menu sans la base
    // currentPane.setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));
    // add(currentPane);

  }

  // -------------Fenetre de connexion--------------------

  public void goToConnection() {

    remove(currentPane);
    currentPane = new Connexion(this, database);
    add(currentPane);
    revalidate();
    this.requestFocusInWindow();
  }

  // -------------Fenetre pour inscription du joueur--------------------

  public void goToInscription() {
    this.setFocusable(true);
    remove(currentPane);
    currentPane = new InscriptionPane(this, database);
    add(currentPane);
    revalidate();
    this.requestFocusInWindow();
  }

  // -------------Fenetre pour Le Menu--------------------z
  public void goToMenu() {
    remove(currentPane);
    currentPane = new MenuPane(this, database);
    add(currentPane);
    revalidate();
  }

  // -------------Fenetre Parametre --------------------
  public void gotoParametrePane() {
    this.setFocusable(true);
    remove(currentPane);
    currentPane = new ParametrePane(this, database);
    add(currentPane);
  }

  // -------------Fenetre pour Voir les infrormations du joueur---

  public void gotoInfoPane() {
    this.setFocusable(true);
    remove(currentPane);
    currentPane = new InfoPane(this, database);
    add(currentPane);
  }

  // -------------Fenetre pour choisir le Mode de Jeu ----

  public void goToModeJeu() {
    remove(currentPane);
    currentPane = new ModeJeu(this);
    add(currentPane);
    revalidate();
  }

  // -------------Fenetre pour choisir le Niveau de difficulté----

  public void goToNiveau(int modeDeJeu) {
    remove(currentPane);
    currentPane = new Niveau(this, modeDeJeu);
    add(currentPane);
    revalidate();
  }

  // -------------Fenetre pour le choix du graphes -------------------

  public void goToNiveauGraphe(int modeDeJeu, char niveau) {
    remove(currentPane);
    currentPane = new NiveauGraphe(this, modeDeJeu, niveau);
    add(currentPane);
    revalidate();
  }

  // -------------Fenetre pour Le Jeu classique --------------------

  public void goToGame(int mode, char niveau, int nGraphe) {

    // tomporairement pour les graphe vu qu'on a pas 5 et j'ai mis nbgraphe 5
    remove(currentPane);
    currentPane = new JeuPane(this, 4, false, database, mode, niveau, nGraphe);
    add(currentPane);
    revalidate();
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

  // -------------Fenetre pour les Graphes --------------------
  public void goToModeEdit() {
    remove(currentPane);
    currentPane = new ModeEdit(this);
    add(currentPane);
    revalidate();
  }

  // -------------Fenetre Pour la creation d'un graphe -------------------

  public void goToCreationGraphe(boolean oriente) {
    remove(currentPane);
    currentPane = new CreationGraphe(this, oriente);
    add(currentPane);
    revalidate();
  }

  public void goToModeOriente() {
    remove(currentPane);
    currentPane = new ModeOriente(this);
    add(currentPane);
    revalidate();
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
    if (e.getID() == 400) {
      System.out.println("esccaape");
      goToConnection();
    } else if (e.getKeyCode() == KeyEvent.VK_Q) {
      if (currentPane.getClass() == CreationGraphe.class)
        goToModeOriente();
      else {
        if (currentPane.getClass() == CreationGraphe.class) {

        }
      }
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
