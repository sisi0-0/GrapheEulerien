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
  private Font titleFont, buttonFont;
  Database database;

  public MenuPane(View view, Database data) {

    this.database = data;
    // var layout = new GridLayout(3, 0);
    // layout.setHgap(1000);
    // layout.setVgap(150);
    // setLayout(layout);
    this.setLayout(new GridBagLayout());
    this.setBackground(new Color(68, 60, 104));
    // c.fill = GridBagConstraints.VERTICAL;

    titleFont = new Font("Montserrat", Font.BOLD, 70); // Montserrat //Playfair Display //Proxima Nova //Roboto //
    buttonFont = new Font("Montserrat", Font.BOLD, 27);

    title = new JLabel("Menu");
    title.setHorizontalAlignment(JLabel.CENTER);
    title.setFont(titleFont);
    title.setForeground(Color.white);

    buttons = new JPanel();
    buttons.setBackground(new Color(68, 60, 104));
    buttons.setLayout(new GridBagLayout());

    play = new JButton("Jouer");
    play.setFont(buttonFont);
    play.setBackground(new Color(238, 238, 238));
    play.setHorizontalAlignment(JButton.CENTER);
    play.setPreferredSize(new Dimension(300, 60));
    play.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent arg0) {
        view.goToGame();
      }

    });

    settings = new JButton("Parametres");
    settings.setBackground(new Color(238, 238, 238));
    settings.setFont(buttonFont);
    settings.setHorizontalAlignment(JButton.CENTER);
    settings.setPreferredSize(new Dimension(300, 60));
    settings.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent arg0) {
        view.gotoParametrePane();
      }

    });

    editGraphe = new JButton("Editer un graphe");
    editGraphe.setBackground(new Color(238, 238, 238));
    editGraphe.setFont(buttonFont);
    editGraphe.setHorizontalAlignment(JButton.CENTER);
    editGraphe.setPreferredSize(new Dimension(300, 60));
    editGraphe.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent arg0) {
        view.goToEditGraphe();
      }

    });

    exit = new JButton("Quitter");
    exit.setBackground(new Color(238, 238, 238));
    exit.setFont(buttonFont);
    exit.setHorizontalAlignment(JButton.CENTER);
    exit.setPreferredSize(new Dimension(300, 60));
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
    c.insets = new Insets(10, 100, 100, 100);
    c.gridx = 0;
    c.gridy = 0;
    this.add(title, c);
    c.gridy++;
    this.add(buttons, c);

  }

  private void addButtons() {
    GridBagConstraints c = new GridBagConstraints();
    c.insets = new Insets(0, 100, 20, 100);
    // buttons.add(new JLabel());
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
