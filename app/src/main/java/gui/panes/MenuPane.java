package gui.panes;

import javax.swing.*;
<<<<<<< HEAD
=======
import model.*;
import javax.swing.border.Border;

>>>>>>> 1bbb700 (les changements sur d'autres class)
import gui.*;
import model.Database;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MenuPane extends JPanel {

  private JLabel title;
  private JButton play, settings, exit, editGraphe;
  private Font titleFont, buttonFont;
  Database database;

  public MenuPane(View view,Database data) {
<<<<<<< HEAD
    this.database=data;
    // var layout = new GridLayout(3, 0);
    // layout.setHgap(1000);
    // layout.setVgap(150);
    // setLayout(layout);
    this.setLayout(new GridBagLayout());
    GridBagConstraints c = new GridBagConstraints();
    this.setBackground(new Color(68, 60, 104));
    // c.fill = GridBagConstraints.VERTICAL;
    c.insets = new Insets(10, 100, 100, 100);
=======
    database=data;
    var layout = new GridLayout(3, 0);
    layout.setHgap(1000);
    layout.setVgap(150);
    setLayout(layout);
>>>>>>> 1bbb700 (les changements sur d'autres class)

    titleFont = new Font("Courier", Font.BOLD, 70);
    buttonFont = new Font("Courier", Font.BOLD, 27);

    title = new JLabel("Menu");
    title.setHorizontalAlignment(JLabel.CENTER);
    title.setFont(titleFont);
    title.setForeground(Color.white);
    c.gridx = 0;
    c.gridy = 0;
    this.add(title, c);

    JPanel buttons = new JPanel();
    buttons.setBackground(new Color(68, 60, 104));
    buttons.setLayout(new GridBagLayout());
    c.gridy++;
    this.add(buttons, c);

    c = new GridBagConstraints();
    // c.fill = GridBagConstraints.VERTICAL;
    c.insets = new Insets(0, 100, 20, 100);
    // buttons.add(new JLabel());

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
    c.gridy++;
    buttons.add(play, c);

    settings = new JButton("Parametres");
    settings.setBackground(new Color(238, 238, 238));
    settings.setFont(buttonFont);
    settings.setHorizontalAlignment(JButton.CENTER);
    settings.setPreferredSize(new Dimension(300, 60));
    settings.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent arg0) {
        view.gotoParametrePane(data);
      }

    });
    c.gridy++;
    buttons.add(settings, c);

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
    c.gridy++;
    buttons.add(editGraphe, c);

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
    c.gridy++;
    buttons.add(exit, c);

    // add(buttons);
  }
}
