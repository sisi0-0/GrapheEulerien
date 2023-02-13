package gui.panes;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.Border;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import gui.*;
import gui.View;
import model.Level;

public class LevelSelectionPane extends JPanel{

  private ArrayList<Level> levels = new ArrayList<>();

  private JLabel title;
  private JButton menu;
  private Font titleFont, buttonFont, levelFont;

  public LevelSelectionPane(ArrayList<Level> levels, View view) {
    this.levels = levels;
    Border blackline = BorderFactory.createLineBorder(Color.black);
    setLayout(null);
    setBounds(0, 0, 1000, 600);

    titleFont = new Font("Courier", Font.BOLD, 50);
    buttonFont = new Font("Courier", Font.PLAIN, 20);
    levelFont = new Font("Courier", Font.PLAIN, 20);

    title = new JLabel("Selection de niveau");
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
    menu.setBounds(0,530,100,50);

    menu.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent arg0) {
        view.goToMenu();
      }
    });

    JPanel levelsPanel = new JPanel();

    var layout = new GridLayout(5,5);
    layout.setHgap(50);
    layout.setVgap(10);

    levelsPanel.setLayout(layout);
    levelsPanel.setBorder(blackline);
    for (Object level : levels) {
      JButton button = new JButton("Level " + ((Level) level).getId());
      button.setPreferredSize(new Dimension(50, 50));
      button.setFont(levelFont);
      levelsPanel.add(button);
    }
    levelsPanel.setPreferredSize(new Dimension(500, 500));
    levelsPanel.setBounds(100,125,800,325);

    buttons.add(menu);
    add(levelsPanel);
    add(buttons);
  }
}
