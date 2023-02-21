package gui.panes;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.border.Border;

import org.checkerframework.checker.units.qual.s;

import gui.*;

public class SettingsPane extends JPanel{

  private JLabel title;
  private JButton menu, son, inter, info;
  private Font titleFont, buttonFont;

  public SettingsPane(View view) {
    //Border blackline = BorderFactory.createLineBorder(Color.black);
    setLayout(null);
    setBounds(0, 0, 1000, 600);

    titleFont = new Font("Courier", Font.BOLD, 50);
    buttonFont = new Font("Courier", Font.PLAIN, 20);

    title = new JLabel("Parametres");
    title.setHorizontalAlignment(JLabel.CENTER);
    title.setFont(titleFont);
    title.setBounds(220,0,575,100);
    add(title);

    JPanel buttons = new JPanel();
    buttons.add(new JLabel());
    buttons.setLayout(null);
    buttons.setBounds(0,0,1000,600);

    menu = new JButton("Menu");
    menu.setFont(buttonFont);
    //menu.setHorizontalAlignment(JButton.CENTER);
    menu.setPreferredSize(new Dimension(100, 50));
    menu.setBounds(0,490,100,50);

    menu.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent arg0) {
        view.goToMenu();
      }
    });

    JPanel levelsPanel = new JPanel();

    var layout = new GridLayout(3,1);
    layout.setHgap(50);
    layout.setVgap(10);

    son = new JButton("son : ON");
    son.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent arg0) {
        if (son.getText() == "son : ON") {
          son.setText("son : OFF");
          revalidate();
          repaint();
          // TODO Couper le son
        }
        else {
          son.setText("son : ON");
          revalidate();
          repaint();
          // TODO Rallumer le son
        }
      }
    });

    inter = new JButton("interface");
    inter.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent arg0) {
        // TODO
      }
    });

    info = new JButton("informations du joueur");
    info.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent arg0) {
        // TODO Connexion base de données : Récupération + affichage données du joueur
      }
    });

    levelsPanel.add(son);
    levelsPanel.add(inter);
    levelsPanel.add(info);

    levelsPanel.setLayout(layout);
    //levelsPanel.setBorder(blackline);
    levelsPanel.setPreferredSize(new Dimension(500, 500));
    levelsPanel.setBounds(375,200,250,100);

    buttons.add(menu);
    add(levelsPanel);
    add(buttons);
  }
}
