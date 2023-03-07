package gui.panes;

import javax.swing.*;

import gui.*;
import model.Database;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MenuPane extends JPanel {

  private JLabel title;
  private JButton play, settings, exit, editGraphe;
  private JPanel buttons;
  JLabel ligne = Abstract.getDecoDragon();
  Database database;

  public MenuPane(View view, Database data) {

    this.database = data;
    this.setLayout(new GridBagLayout());
    this.setBackground(Abstract.appColor);
    this.setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));

    title = new JLabel("MENU ");
    title.setHorizontalAlignment(JLabel.CENTER);
    title.setFont(Abstract.titleFont1);
    title.setForeground(Abstract.titleColor);

    buttons = new JPanel();
    buttons.setBackground(Abstract.appColor);
    buttons.setLayout(new GridBagLayout());

    play = Abstract.createbutton("JOUER");
    play.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent arg0) {
        view.goToGame();
      }

    });

    settings = Abstract.createbutton("Parametres");
    settings.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent arg0) {
        view.gotoParametrePane();
      }

    });

    editGraphe = Abstract.createbutton("EDITER GRAPHE");
    editGraphe.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent arg0) {
        view.goToEditGraphe();
      }

    });

    exit = Abstract.createbutton("Quitter");
    exit.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent arg0) {
        view.dispose();
      }

    });
    addButtons();
    addElements();

  }

  private void addElements() {
    GridBagConstraints c = new GridBagConstraints();
    c.gridx = 0;
    c.gridy = 0;
    this.add(title, c);
    c.gridy++;
    c.gridwidth = 2;
    this.add(ligne, c);
    c.insets = new Insets(100, 100, 10, 100);
    c.gridy++;
    c.gridwidth = 1;
    this.add(buttons, c);
  }

  private void addButtons() {
    GridBagConstraints c = new GridBagConstraints();
    c.insets = new Insets(0, 100, 20, 100);
    c.gridx = 0;
    c.gridy = 0;
    buttons.add(play, c);
    c.gridy++;
    buttons.add(settings, c);
    c.gridy++;
    buttons.add(editGraphe, c);
    c.gridy++;
    buttons.add(exit, c);

  }
}
