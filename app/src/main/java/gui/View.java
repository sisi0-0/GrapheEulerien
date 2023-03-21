package gui;

import java.awt.*;
import javax.swing.*;

import gui.panes.*;
import model.Database;
import java.awt.event.*;

public class View extends JFrame {

  private JPanel currentPane;
  private Database database;
  public static boolean soundBool;

  public View(GuiHandler guiHandler) {
    setTitle("2022-AL1-GB");
    //setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));
    setMinimumSize(new Dimension(1000, 800));
    setResizable(true);
    setDefaultCloseOperation(EXIT_ON_CLOSE);

    database = new Database();
<<<<<<< HEAD
    currentPane = new Connexion(this, database);
    setLayout(new BorderLayout());

    // currentPane = new MenuPane(this, database);
   currentPane.setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));
   

   add(currentPane,BorderLayout.CENTER);
   pack();

=======
    // currentPane = new Connexion(this, database);
    currentPane = new MenuPane(this, database);
    currentPane.setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));
    add(currentPane);
>>>>>>> d8489f902e1bf4a4a1e939397cf180c3d5daa6ab

  }

  public void goToEditGraphe() {
    try {
      dispose();
      EditGraphe edit = new EditGraphe(this, Abstract.WIDTH, Abstract.HEIGHT, 1);
      edit.pack();
      EventQueue.invokeLater(() -> {
        edit.setVisible(true);
      });
    } catch (Exception e) {
      e.printStackTrace();
      JOptionPane.showMessageDialog(null, "This Window is not available right now.");
    }
  }

  public void goToMenu() {
    remove(currentPane);
    currentPane = new MenuPane(this, database);
    add(currentPane);
    revalidate();
  }

  public void goToConnection() {
    remove(currentPane);
    currentPane = new Connexion(this, database);
    add(currentPane);
    revalidate();
  }

  public void goToInscription() {
    remove(currentPane);
    currentPane = new InscriptionPane(this, database);
    add(currentPane);
    revalidate();
  }

  public void gotoParametrePane() {
    remove(currentPane);
    currentPane = new ParametrePane(this, database);
    add(currentPane);
    revalidate();
  }

  public void gotoInfoPane() {
    remove(currentPane);
    currentPane = new InfoPane(this, database);
    add(currentPane);
    revalidate();

  }

  public void goToGame() {
    remove(currentPane);
    currentPane = new JeuPane(this, 1, 5, false, database);
    add(currentPane);
    revalidate();
  }
  

}
