package gui;

import java.awt.BasicStroke;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.AffineTransform;

import java.util.LinkedList;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import model.Database;
//import EditGraphe.SommetG;

public class EditGraphe extends JPanel {
  private int nbSommets;
  private int[][] matrix;
  private static int id = 0;
  private JButton retour, sauvegarder, recommencer;
  private JPanel bottomBar, grapheTmp;
  private GridBagConstraints c;
  private LinkedList<SommetG> sommets;
  // int compteurClics = 0;
  private static SommetG premierSommet, secondSommet;
  private SommetG sommetSelectionne;
  private String niveau;
  private JCheckBox addSommet;

  private JCheckBox addArrete;

  public EditGraphe(View view, int nbSommets, Database data) {

    this.setBackground(Abstract.appColor);
    this.setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));

    sommets = new LinkedList<>();
    matrix = new int[nbSommets][nbSommets];
    this.nbSommets = nbSommets;
    if (nbSommets < 5)
      niveau = "Facile";
    else if (nbSommets < 10 && nbSommets >= 5)
      niveau = "Moyenne";
    else
      niveau = "Difficile";

    // ------------add Sommet check box----------------------
    addSommet = new JCheckBox("Sommet");
    addSommet.setFont(Abstract.textFont1);
    addSommet.setBackground(Abstract.appColor);
    addSommet.setForeground(Abstract.textColor);
    addSommet.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        if (addSommet.isSelected()) {
          System.out.println("check sommet selected");
          addArrete.setSelected(false);
          SommetG sommet = new SommetG(id, (Abstract.WIDTH - 25) / 2, (Abstract.HEIGHT - 25) / 2, true);
          // on ajoute tjs au mileu
          id++;
          sommets.add(sommet);
          grapheTmp.add(sommet);
          repaint();
        } else {
          System.out.println("check sommet Deselected");
        }
      }
    });

    addArrete = new JCheckBox("Arrete");
    addArrete.setFont(Abstract.textFont1);
    addArrete.setBackground(Abstract.appColor);
    addArrete.setForeground(Abstract.textColor);
    addArrete.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        if (addArrete.isSelected()) {
          addSommet.setSelected(false);
          drawArrete(premierSommet, secondSommet);
          System.out.println("check arrete selected");
        } else {
          System.out.println("check arrete Deselected");
        }
      }
    });

    this.grapheTmp = new JPanel() {

      // @Override
      // protected void paintComponent(Graphics g) {
      // Graphics2D gr = (Graphics2D) g;
      //
      // super.paintComponent(g);
      //
      // for (SommetG sommet : sommets) {
      // sommet.dessiner(g);
      //
      // }
      //
      // // il ne dessine pas les arretess§
      // for (SommetG sommet1 : sommets) {
      // for (SommetG sommet2 : sommets) {
      // if (sommet1.getId() != sommet2.getId() &&
      // matrix[sommet1.getId()][sommet2.getId()] == 1) {
      // addArrete(sommet1, sommet2);
      // System.out.println("le premierSommet est " + sommet1.getId() + "le deuxieme
      // est " + sommet2.getId());
      // }
      // }
      // }
      // }
    };
    this.grapheTmp.setVisible(true);
    // this.grapheTmp.addMouseListener(new MouseAdapter() {
    //
    // @Override
    // public void mouseClicked(MouseEvent e) {
    //
    // if (addArrete.isSelected()) {
    // addSommet.setSelected(false);
    // for (SommetG sommet : sommets) {
    // int x = e.getX();
    // int y = e.getY();
    // System.out.println(sommet.getId());
    // System.out.println("je suis à la ligne 117");
    // if (sommet.contient(x, y)) {
    // if (premierSommet == null)
    // premierSommet = sommet;
    // if (sommet != premierSommet)
    // secondSommet = sommet;
    // if (premierSommet != null && secondSommet != null) {
    // addArrete(premierSommet, secondSommet);
    // }
    // System.out.println("Clic détecté sur le sommet " + sommet.getId());
    // System.out.println("le sommet " + premierSommet.getId());
    // secondSommet = premierSommet;
    // premierSommet = null;
    // break;
    // }
    // }
    // }
    // System.out.println("mouse pressd");
    // int x = e.getX();
    // int y = e.getY();
    // }
    // });
    this.grapheTmp.setLayout(null);
    // ----------------------Container pane------------------

    // ------------------------bottomPart -------------------------
    bottomBar = new JPanel();

    retour = Abstract.createbuttonJeu2("src/main/resources/exit.png");
    retour.addActionListener(e -> {
      System.out.println("abandon");
      view.goToMenu();
      // grapheTmp.stopTimer();
    });

    sauvegarder = Abstract.createbuttonJeu2("src/main/resources/sauvegarder.png");
    sauvegarder.addActionListener(e -> {
      data.addGraph(this.nbSommets, sauvMatrix(), sauvPosition(), niveau);
      // avant d'enregistrer , il faut vérifier que c'est eulérien!!!!
      // sauvMatrix();
      // sauvPosition();
      System.out.println("Sauv");
      JOptionPane.showMessageDialog(view, "Vous avez sauvegrader le graphe dans la base de données.");
    });

    recommencer = Abstract.createbuttonJeu2("src/main/resources/recommencer.png");
    recommencer.addActionListener(e -> {
      grapheTmp.removeAll();
      sommets.clear();
      grapheTmp.repaint();
      id = 0;
      this.matrix = new int[this.nbSommets][this.nbSommets];
      deselectionnerSommet();
      System.out.println("recommencer");
    });

    // AJOUTER UN SOMMET
    // addSommet.addActionListener(e -> ajouterSommet());
    // addArrete.addActionListener(e -> addArrete(premierSommet,secondSommet));
    // grapheTmp.addMouseListener(new MouseAdapter() {
    // @Override
    // public void mousePressed(MouseEvent e) {
    // System.out.println("mouse pressend graphe tmp");
    // selectionnerSommet(e.getX(), e.getY());
    // }
    //
    // @Override
    // public void mouseReleased(MouseEvent e) {
    // deselectionnerSommet();
    // }
    // });
    //
    // grapheTmp.addMouseMotionListener(new MouseAdapter() {
    // @Override
    // public void mouseDragged(MouseEvent e) {
    // deplacerSommet(e.getX(), e.getY());
    // repaint();
    // for (int i = 0; i < sommets.size(); i++) {
    // for (int j = i + 1; j < sommets.size(); j++) {
    // if (matrix[i][j] == 1) {
    // addArrete(sommets.get(i), sommets.get(j));
    // // repaint();
    // System.out.println(
    // "le premierSommet est " + sommets.get(i) + "le deuxieme est " +
    // sommets.get(j));
    // }
    //
    // }
    // }
    // }
    // });

    nbSommets -= nbSommets;

    // ------------ un panel ------------

    grapheTmp.setBounds(0, 0, Abstract.WIDTH, Abstract.HEIGHT - 120);
    grapheTmp.setBackground(Color.white);

    addElements();
  }

  public static void setSommet1(SommetG s) {
    premierSommet = s;
  }

  public static void setSommet2(SommetG s) {
    secondSommet = s;
  }

  public static SommetG getSommet1() {
    return premierSommet;
  }

  public static SommetG getSommet2() {
    return secondSommet;
  }

  private void selectionnerSommet(int x, int y) {
    sommetSelectionne = null;
    for (SommetG sommet : sommets) {
      if (sommet.contient(x, y)) {
        sommetSelectionne = sommet;
        break;
      }
    }
  }

  private void deselectionnerSommet() {
    premierSommet = null;
    secondSommet = null;
  }

  private void deplacerSommet(int x, int y) {
    if (sommetSelectionne != null) {
      // sommetSelectionne.deplacer(x, y);

      this.repaint();
    }
  }

  public String sauvPosition() {
    String position = "";
    String positionS = "";
    for (SommetG sommet : sommets) {
      positionS = "(" + sommet.getId() + ";" + sommet.getX() + ";" + sommet.getY() + ")";
      position += positionS;
    }
    return position;
  }

  public String sauvMatrix() {
    StringBuilder builder = new StringBuilder();
    for (int i = 0; i < nbSommets; i++) {
      for (int j = 0; j < nbSommets; j++) {
        builder.append(matrix[i][j] + ",");
      }
      builder.append(";");
    }
    return (builder.toString());
  }

  // private void ajouterSommet() {
  // if (addSommet.isSelected())
  // addArrete.setSelected(false);
  // SommetG sommet = new SommetG(id, 144, 144, true);
  // id++;
  // sommets.add(sommet);
  // this.repaint();
  // }

  public boolean drawArrete(SommetG sommet1, SommetG sommet2) {
    Graphics2D g2d = (Graphics2D) grapheTmp.getGraphics();
    if (sommet1 != null && sommet2 != null) {
      if (matrix[sommet2.getId()][sommet1.getId()] == 0 || matrix[sommet1.getId()][sommet2.getId()] != 1) {
        g2d.setColor(Color.BLUE);
        g2d.setStroke(new BasicStroke(4));
        g2d.drawLine(sommet1.getX() + 12, sommet1.getY() + 12, sommet2.getX() + 8, sommet2.getY() + 12);
      }

      g2d.setColor(Color.GREEN);
      double theta = Math.atan2(sommet1.getY() - sommet2.getY(), sommet1.getX() - sommet2.getX());
      int middleX = (sommet1.getX() + sommet2.getX()) / 2;
      int middleY = (sommet1.getY() + sommet2.getY()) / 2;

      int x = (sommet1.getX() + sommet2.getX()) / 2;
      int y = (sommet1.getY() + sommet2.getY()) / 2;

      AffineTransform transform = AffineTransform.getTranslateInstance(x, y);

      transform.rotate(theta);
      Shape arrowhead = transform
          .createTransformedShape(new Polygon(new int[] { 0, -25, -25 }, new int[] { 0, 10, -10 }, 3));
      g2d.fill(arrowhead);

      matrix[sommet1.getId()][sommet2.getId()] = 1;
      for (SommetG sommet : sommets) {
        sommet.paintComponent(g2d);
      }
      deselectionnerSommet();
      return true;
    }
    return false;
  }

  private void addElementsbottom() {
    bottomBar.setBackground(Abstract.appColor);
    this.bottomBar.setBounds(0, Abstract.HEIGHT - 120, Abstract.WIDTH, 120);
    this.bottomBar.setLayout(new GridBagLayout());
    GridBagConstraints c = new GridBagConstraints();
    c.fill = GridBagConstraints.HORIZONTAL;
    c.insets = new Insets(-40, 40, 0, 40);
    c.gridx = 0;
    c.gridy = 0;
    this.bottomBar.add(retour, c);
    c.gridx++;
    this.bottomBar.add(sauvegarder, c);
    c.gridx++;
    this.bottomBar.add(recommencer, c);
    c.gridx++;
    this.bottomBar.add(addArrete);
    c.gridx++;
    this.bottomBar.add(addSommet);
  }

  private void addElements() {
    this.setLayout(null);
    addElementsbottom();
    this.add(grapheTmp);
    // this.addComponentListener(grapheTmp);
    // this.addComponentListener(grapheTmp);
    // this.addMouseListener(grapheTmp);
    this.add(bottomBar);
  }

}
