package gui;

import java.awt.Dimension;
import javax.swing.*;

import java.awt.*;

import gui.hamiltongame.JeuHamiltonien;
import gui.panes.GameSelectionPane;
import gui.panes.MenuPane;
import gui.panes.SandBoxPane;
import gui.panes.SettingsPane;

import java.awt.event.*;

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

    currentPane = new MenuPane(this);
    add(currentPane);
    pack();

    Dimension dim = Toolkit.getDefaultToolkit().getScreenSize(); // pour mettre au centre de l'ecrant
    this.setLocation(dim.width / 2 - this.getSize().width / 2,
        dim.height / 2 - this.getSize().height / 2 - 50);

  }

  public void goToEditGraphe() {
    remove(currentPane);
    currentPane = new SandBoxPane(this);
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

  public void goToGame() {
    try {
      dispose();
      Jeu jeu = new Jeu(this, WIDTH, HEIGHT, 1, 5, true);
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
