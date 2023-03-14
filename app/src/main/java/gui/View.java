package gui;

import java.awt.Dimension;
import javax.swing.*;

import gui.panes.*;
import model.Database;
import java.awt.EventQueue;

public class View extends JFrame {

  private JPanel currentPane;
  private Database database;
  public static boolean soundBool;

  public View(GuiHandler guiHandler) {
    setTitle("2022-AL1-GB");
    setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));
    setResizable(false);
    setDefaultCloseOperation(EXIT_ON_CLOSE);

    database = new Database();
    currentPane = new Connexion(this, database);
    // currentPane = new MenuPane(this, database);
    currentPane.setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));
    add(currentPane);

  }

  public void goToEditGraphe() {
    try {
      dispose();
      EditGraphe edit = new EditGraphe(this, Abstract.WIDTH, Abstract.HEIGHT, 1);
      edit.pack();
      EventQueue.invokeLater(() -> {
        edit.setVisible(true);
      });
    } catch (Exception e) {
      e.printStackTrace();
      JOptionPane.showMessageDialog(null, "This Window is not available right now.");
    }
  }

  public void goToMenu() {
    remove(currentPane);
    currentPane = new MenuPane(this, database);
    add(currentPane);
    revalidate();
  }

  public void goToConnection() {
    remove(currentPane);
    currentPane = new Connexion(this, database);
    add(currentPane);
    revalidate();
  }

  public void goToInscription() {
    remove(currentPane);
    currentPane = new InscriptionPane(this, database);
    add(currentPane);
    revalidate();
  }

  public void gotoParametrePane() {
    remove(currentPane);
    currentPane = new ParametrePane(this, database);
    add(currentPane);
    revalidate();
  }

  public void gotoInfoPane() {
    remove(currentPane);
    currentPane = new InfoPane(this, database);
    add(currentPane);
    revalidate();

  }

  public void goToGame() {
    // try {
    // dispose();
    // Jeu jeu = new Jeu(this, 1, 5, false, database);
    // jeu.pack();
    // jeu.setVisible(true);
    // EventQueue.invokeLater(() -> {
    // jeu.setVisible(true);
    // });
    // } catch (Exception e) {
    // e.printStackTrace();
    // JOptionPane.showMessageDialog(this, "This Window is not available right
    // now.", "ERREUR",
    // JOptionPane.ERROR_MESSAGE);
    // }
    remove(currentPane);
    currentPane = new JeuPane(this, 1, 5, false, database);
    add(currentPane);
    revalidate();
  }

  public void gotoTrouveChemin() {
    JOptionPane.showMessageDialog(this, "Ce mode n'est pas encore disponible.", "ERREUR",
        JOptionPane.ERROR_MESSAGE);
  }

  public void goToHamilton() {
    JOptionPane.showMessageDialog(this, "Ce mode n'est pas encore disponible.", "ERREUR",
        JOptionPane.ERROR_MESSAGE);
  }

  public void goToGMode() {
    remove(currentPane);
    currentPane = new ModeJeu(this, database);
    add(currentPane);
    revalidate();
  }

}
