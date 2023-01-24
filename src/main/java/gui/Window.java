package main.java.gui;

import java.awt.Dimension;
import javax.swing.*;

import main.java.GuiHandler;
import main.java.gui.panes.MenuPane;
import java.awt.event.*;

public class Window extends JFrame {
  private final int WIDTH = 1000;
  private final int HEIGHT = 600;

  private JPanel currentPane;

  private JMenuBar menuBar;
  private JMenu menu;
  private JMenuItem menuItem;

  public Window(GuiHandler guiHandler) {
    setTitle("2022-AL1-GB");
    setPreferredSize(new Dimension(WIDTH, HEIGHT));
    setResizable(false);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(EXIT_ON_CLOSE);

    menuBar = new JMenuBar();
    menu = new JMenu("Menu");
    menu.setMnemonic(KeyEvent.VK_M);
    menuBar.add(menu);

    menuItem = new JMenuItem("Sandbox");
    menuItem.setMnemonic(KeyEvent.VK_S);
    menuItem.addActionListener(
        (ActionEvent e) -> {
          // TODO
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

    currentPane = new MenuPane();
    add(currentPane);
    pack();
  }
}
