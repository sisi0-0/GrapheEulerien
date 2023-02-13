package gui;

import java.awt.Dimension;
import javax.swing.*;

import gui.panes.LevelSelectionPane;
import gui.panes.MenuPane;
import gui.panes.SandBoxPane;
import gui.panes.SettingsPane;
import model.Level;

import java.awt.event.*;
import java.util.ArrayList;

public class View extends JFrame {
  private final int WIDTH = 1000;
  private final int HEIGHT = 600;

  private JPanel currentPane;
  private JMenuBar menuBar;
  private JMenu menu;
  private JMenuItem menuItem;

  private ArrayList<Level> levels;

  public View(GuiHandler guiHandler, ArrayList<Level> levels) {
    setLayout(null);
    setTitle("2022-AL1-GB");
    setPreferredSize(new Dimension(WIDTH, HEIGHT));
    setResizable(false);
    setDefaultCloseOperation(EXIT_ON_CLOSE);

    this.levels = levels;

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

    currentPane = new MenuPane(this);
    add(currentPane);
    pack();
  }

  private void goToSandBox() {
    remove(currentPane);
    currentPane = new SandBoxPane(this);
    add(currentPane);
    revalidate();
    repaint();
  }

  public void goToMenu() {
    remove(currentPane);
    currentPane = new MenuPane(this);
    add(currentPane);
    revalidate();
    repaint();
  }

  public void goToSettings() {
    remove(currentPane);
    currentPane = new SettingsPane(this);
    add(currentPane);
    revalidate();
    repaint();
  }

  public void goToLevelSelection() {
    remove(currentPane);
    currentPane = new LevelSelectionPane(levels, this);
    add(currentPane);
    revalidate();
    repaint();
  }
  
}
