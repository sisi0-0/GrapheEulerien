package gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

import javax.swing.*;

import gui.hamiltongame.JeuHamiltonien;
import gui.panes.*;
import model.Database;
import model.Sound;

public class View extends JFrame {

  private JPanel currentPane;
  private Database database;
  public static boolean soundBool;

  public View(GuiHandler guiHandler) {
    setTitle("2022-AL1-GB");
    setPreferredSize(new Dimension(Abstract.WIDTH + 100, Abstract.HEIGHT));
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
    currentPane = new MenuPane(this, database);
    // currentPane = new Connexion(this, database);
    // currentPane = new MenuPane(this, database); // si on veut directement passer
    // a menu sans la base
    currentPane.setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));
    add(currentPane);
    // setLayout(new BorderLayout());

    // currentPane = new MenuPane(this, database);
    // currentPane.setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));
    //
    //
    // add(currentPane,BorderLayout.CENTER);
    // pack();

  }

  public void goToEditGraphe() {
    remove(currentPane);
    currentPane = new EditGraphe(this, 4, database);
    add(currentPane);
    revalidate();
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
    remove(currentPane);
    currentPane = new JeuPane(this, 1, 4, false, database, 1);
    add(currentPane);
    revalidate();
  }

  public void gotoTrouveChemin() {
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

}
