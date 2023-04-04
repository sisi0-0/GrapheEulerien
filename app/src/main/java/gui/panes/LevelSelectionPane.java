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
  private JButton menu,facile,moyen,difficile, retour;
  private Font titleFont, buttonFont, levelFont;

  public LevelSelectionPane(ArrayList<Level> levels, View view) {
    this.levels = levels;
    Border blackline = BorderFactory.createLineBorder(Color.black);
    setLayout(null);
    setBounds(0, 0, 1000, 600);

    titleFont = new Font("Courier", Font.BOLD, 50);
    buttonFont = new Font("Courier", Font.PLAIN, 20);
    levelFont = new Font("Courier", Font.PLAIN, 20);
    
    facile = new JButton("Facile");
    facile.setFont(buttonFont);

    moyen = new JButton("Moyen");
    moyen.setFont(buttonFont);

    difficile = new JButton("Difficile");
    difficile.setFont(buttonFont);

    retour = new JButton("Retour");
    retour.setFont(buttonFont);
    retour.setPreferredSize(new Dimension(100,100));
    retour.setBounds(425, 500, 150,50);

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

    var layout = new GridLayout(5, 5);
    layout.setHgap(50);
    layout.setVgap(10);

    JPanel buttonsPanel = new JPanel();
    buttonsPanel.add(facile);
    buttonsPanel.add(moyen);
    buttonsPanel.add(difficile);
    buttonsPanel.setBounds(300,90,200,200);

    JPanel easyLevelsPanel = new JPanel();

    easyLevelsPanel.setLayout(layout);
    easyLevelsPanel.setBorder(blackline);
    easyLevelsPanel.setBounds(0, 0, 800, 325);

    for (Level level : levels) {
      if (level.getDifficulty() == 1) {
        JButton button = new JButton("Level " + level.getId());
        button.setPreferredSize(new Dimension(50, 50));
        button.setFont(levelFont);
        easyLevelsPanel.add(button);
      }
    }

    JPanel mediumLevelsPanel = new JPanel();

    mediumLevelsPanel.setLayout(layout);
    mediumLevelsPanel.setBorder(blackline);
    mediumLevelsPanel.setBounds(0, 0, 800, 325);

    for (Level level : levels) {
      if (level.getDifficulty() == 2) {
        JButton button = new JButton("Level " + level.getId());
        button.setPreferredSize(new Dimension(50, 50));
        button.setFont(levelFont);
        mediumLevelsPanel.add(button);
      }
    }

    JPanel hardLevelsPanel = new JPanel();

    hardLevelsPanel.setLayout(layout);
    hardLevelsPanel.setBorder(blackline);
    hardLevelsPanel.setBounds(0, 0, 800, 325);

    for (Level level : levels) {
      if (level.getDifficulty() == 3) {
        JButton button = new JButton("Level " + level.getId());
        button.setPreferredSize(new Dimension(50, 50));
        button.setFont(levelFont);
        hardLevelsPanel.add(button);
      }
    }

    JPanel levelsPanel = new JPanel();

    levelsPanel.setLayout(null);
    levelsPanel.setBorder(blackline);
    levelsPanel.setBounds(100,125,800,325);
    levelsPanel.add(buttonsPanel);

    facile.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        buttons.add(retour);
        levelsPanel.removeAll();
        repaint();
        levelsPanel.add(easyLevelsPanel);
        revalidate();
        repaint();
      }
    });

    moyen.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        buttons.add(retour);
        levelsPanel.removeAll();
        repaint();
        levelsPanel.add(mediumLevelsPanel);
        revalidate();
        repaint();
      }
    });

    difficile.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        buttons.add(retour);
        levelsPanel.removeAll();
        repaint();
        levelsPanel.add(hardLevelsPanel);
        revalidate();
        repaint();
      }
    });

    retour.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        levelsPanel.removeAll();
        repaint();
        levelsPanel.add(buttonsPanel);
        buttons.remove(retour);
        revalidate();
        repaint();
      }
    });

    buttons.add(menu);
    add(levelsPanel);
    add(buttons);
  }
}
