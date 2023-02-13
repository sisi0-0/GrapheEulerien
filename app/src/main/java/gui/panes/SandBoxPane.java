package gui.panes;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.border.Border;
import java.awt.*;
import gui.View;

public class SandBoxPane extends JPanel{

  // JPanel.controller : JPanel de droite pour placer des sommets / créer des liaisons.
  // JPanel.view : JPanel de gauche pour visualiser les changements effectués. 
  private JPanel controller, graphic;

  public SandBoxPane(View view) {
    Border blackline = BorderFactory.createLineBorder(Color.black);
    setLayout(null);
    setBounds(0,0,1000,600);

    controller = new JPanel();
    controller.setBorder(blackline);
    controller.setBounds(0,0,200,600);


    graphic = new JPanel();
    graphic.setBorder(blackline);
    graphic.setBounds(200,0,800,600);

    add(controller);
    add(graphic);

  }
  // Utiliser cette classe pour coder les graphs de base (triangle, carré).
}
