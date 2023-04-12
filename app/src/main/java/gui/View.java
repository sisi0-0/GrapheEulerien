package gui;

import java.awt.Dimension;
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

    database = new Database();
    currentPane = new Connexion(this, database);
    // currentPane = new NiveauGraphe(this, 5);
    // currentPane = new MenuPane(this, database); // si on veut directement passer
    // currentPane = new ModeEdit(this);
    currentPane.setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));
    add(currentPane);

    // setLayout(new BorderLayout());
    // add(currentPane,BorderLayout.CENTER);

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

  public void goToGMode() {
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

  // -------------Fenetre pour le Jeu chemin plus court- -------------------
  // c'est la meme que goToGame mais avec un mode == 2

  // public void gotoTrouveChemin(int niveau, int nGraphe) {
  // remove(currentPane);
  // currentPane = new JeuPane(this, 5, false, database, 2, niveau, nGraphe);
  // add(currentPane);
  // revalidate();
  // }

  // -------------Fenetre pour le Jeu hamiltonien --------------------

  public void goToHamilton() {
    Sound.warning();
    JOptionPane.showMessageDialog(this, "Ce mode n'est pas encore disponible.", "ERREUR",
        JOptionPane.ERROR_MESSAGE);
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
