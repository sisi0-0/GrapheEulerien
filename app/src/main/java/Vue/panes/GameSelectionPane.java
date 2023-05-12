package Vue.panes;

import javax.swing.*;

import Controller.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GameSelectionPane extends JPanel {

  private JLabel title;
  private JButton hamilton, labyrinthe, exit;
  private Font titleFont, buttonFont;

  public GameSelectionPane(ViewController view) {
    // var layout = new GridLayout(3, 0);
    // layout.setHgap(1000);
    // layout.setVgap(150);
    // setLayout(layout);
    this.setLayout(new GridBagLayout());
    GridBagConstraints c = new GridBagConstraints();
    this.setBackground(new Color(68, 60, 104));
    // c.fill = GridBagConstraints.VERTICAL;
    c.insets = new Insets(10, 100, 100, 100);

    titleFont = new Font("Courier", Font.BOLD, 70);
    buttonFont = new Font("Courier", Font.BOLD, 27);

    title = new JLabel("Game Selection");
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

   

    hamilton = new JButton("Jeu Hamiltonien");
    hamilton.setBackground(new Color(238, 238, 238));
    hamilton.setFont(buttonFont);
    hamilton.setHorizontalAlignment(JButton.CENTER);
    hamilton.setPreferredSize(new Dimension(300, 60));
    hamilton.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent arg0) {
        view.goToHamilton();
      }

    });
    c.gridy++;
    buttons.add(hamilton, c);

    labyrinthe = new JButton("Jeu Hamiltonien en Labyrinthe");
    labyrinthe.setBackground(new Color(238, 238, 238));
    labyrinthe.setFont(buttonFont);
    labyrinthe.setHorizontalAlignment(JButton.CENTER);
    labyrinthe.setPreferredSize(new Dimension(300, 60));
    labyrinthe.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent arg0) {
        view.goToLabyrinthe();
      }

    });
    c.gridy++;
    buttons.add(labyrinthe, c);

    exit = new JButton("Menu");
    exit.setBackground(new Color(238, 238, 238));
    exit.setFont(buttonFont);
    exit.setHorizontalAlignment(JButton.CENTER);
    exit.setPreferredSize(new Dimension(300, 60));
    exit.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent arg0) {
        view.goToMenu();
      }

    });
    c.gridy++;
    buttons.add(exit, c);

    // add(buttons);
  }
}
