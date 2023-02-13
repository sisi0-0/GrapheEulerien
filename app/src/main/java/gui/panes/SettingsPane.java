package gui.panes;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import gui.*;

public class SettingsPane extends JPanel{

  private JLabel title;
  private JButton menu;
  private Font titleFont, buttonFont;

  public SettingsPane(View view) {
    var layout = new GridLayout(3,0);
    layout.setHgap(1000);
    layout.setVgap(150);
    setLayout(layout);
    setBounds(0,0,1000,600);

    titleFont = new Font("Courier", Font.BOLD, 50);
    buttonFont = new Font("Courier", Font.PLAIN, 20);

    title = new JLabel("Parametres");
    title.setHorizontalAlignment(JLabel.CENTER);
    title.setFont(titleFont);
    add(title);

    JPanel buttons = new JPanel();
    buttons.add(new JLabel());

    menu = new JButton("Menu");
    menu.setFont(buttonFont);
    menu.setHorizontalAlignment(JButton.CENTER);
    menu.setPreferredSize(new Dimension(100, 50));

    menu.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent arg0) {
      view.goToMenu();
      }  
    });

    buttons.add(menu);
    add(buttons);
  }
}
