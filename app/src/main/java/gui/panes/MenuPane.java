package gui.panes;

import javax.swing.*;
import javax.swing.border.Border;

import gui.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MenuPane extends JPanel{

  private JLabel title;
  private JButton play, settings;
  private Font titleFont, buttonFont;

  public MenuPane(View view) {
    var layout = new GridLayout(3,0);
    layout.setHgap(1000);
    layout.setVgap(150);
    setLayout(layout);
    setBounds(0, 0, 1000, 600);

    titleFont = new Font("Courier", Font.BOLD, 50);
    buttonFont = new Font("Courier", Font.PLAIN, 20);

    title = new JLabel("Menu");
    title.setHorizontalAlignment(JLabel.CENTER);
    title.setFont(titleFont);
    add(title);

    JPanel buttons = new JPanel();
    buttons.add(new JLabel());

    play = new JButton("Jouer");
    play.setFont(buttonFont);
    play.setHorizontalAlignment(JButton.CENTER);
    play.setPreferredSize(new Dimension(100, 50));

    play.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent arg0) {
        view.goToLevelSelection();
      }

    });

    buttons.add(play);

    settings = new JButton("Parametres");
    settings.setFont(buttonFont);
    settings.setHorizontalAlignment(JButton.CENTER);
    settings.setPreferredSize(new Dimension(175, 50));

    settings.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent arg0) {
        view.goToSettings();
      }

    });

    buttons.add(settings);

    add(buttons);
  }
}
