package gui;

import java.awt.BasicStroke;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.AffineTransform;

import java.util.LinkedList;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import model.Database;
//import EditGraphe.SommetG;

public class EditGraphe extends JPanel {
  private int nbSommets;
  private int[][] matrix;
  private static int id = 0;
  private JButton retour, sauvegarder, recommencer, addArreteB;
  private JPanel bottomBar, grapheTmp;
  private LinkedList<SommetG> sommets;
  // int compteurClics = 0;
  private static SommetG premierSommet, secondSommet;
  private String niveau;
  private JCheckBox addSommet;

  // private JCheckBox addArrete;
  LinkedList<node> matrice;

  class node {
    int val;
    LinkedList<node> freres;
  }

  public EditGraphe(View view, int nbSommets, Database data) {

    this.setBackground(Abstract.appColor);
    this.setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));

    sommets = new LinkedList<>();
    matrice = new LinkedList<>();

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
          if (sommets.size() < nbSommets) {
            SommetG sommet = new SommetG(id, (Abstract.WIDTH - 25) / 2, (Abstract.HEIGHT - 25) / 2, true);
            // on ajoute tjs au mileu
            sommets.add(sommet);
            grapheTmp.add(sommet);
            repaint();
          }

        } else {
          System.out.println("check sommet Deselected");
        }
      }
    });
    this.addArreteB = Abstract.createbuttonJeu2("src/main/resources/fleche.png");
    this.addArreteB.addActionListener(e -> {
      System.out.println("abandon");
      new AjouterArrete(sommets.size());
      // drawArrete(premierSommet, secondSommet);
    });

    // addArrete = new JCheckBox("Arrete");
    // addArrete.setFont(Abstract.textFont1);
    // addArrete.setBackground(Abstract.appColor);
    // addArrete.setForeground(Abstract.textColor);
    // addArrete.addActionListener(new ActionListener() {
    // public void actionPerformed(ActionEvent e) {
    // addSommet.setSelected(false);
    // new AjouterArrete(sommets.size());
    // drawArrete(premierSommet, secondSommet);
    // System.out.println("check arrete selected");
    // System.out.println("check arrete Deselected");
    // }
    // });

    this.grapheTmp = new JPanel() {

      @Override
      public void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Graphics2D gr = (Graphics2D) g;
        Graphics2D g2d = (Graphics2D) g;
        for (int i = 0; i < sommets.size(); i++) {
          for (int j = i + 1; j < sommets.size(); j++) {
            if (matrix[i][j] == 1) {
              g2d.setColor(Color.BLUE);
              g2d.setStroke(new BasicStroke(4));
              g2d.drawLine(sommets.get(i).getX() + 12, sommets.get(i).getY() + 12, sommets.get(j).getX() + 8,
                  sommets.get(j).getY() + 12);
              if (matrix[j][i] == 0) {
                g2d.setColor(Color.GREEN);
                double theta = Math.atan2(sommets.get(i).getY() - sommets.get(j).getY(),
                    sommets.get(i).getX() - sommets.get(j).getX());

                int x = (sommets.get(i).getX() + sommets.get(j).getX()) / 2;
                int y = (sommets.get(i).getY() + sommets.get(j).getY()) / 2;

                AffineTransform transform = AffineTransform.getTranslateInstance(x, y);

                transform.rotate(theta);
                Shape arrowhead = transform
                    .createTransformedShape(new Polygon(new int[] { 0, -25, -25 }, new int[] { 0, 10, -10 }, 3));
                g2d.fill(arrowhead);
              }
            }
          }
        }
      }
    };
    this.grapheTmp.setLayout(null);
    // ----------------------Container pane------------------

    // ------------------------bottomPart -------------------------
    bottomBar = new JPanel();

    retour = Abstract.createbuttonJeu2("src/main/resources/exit.png");
    retour.addActionListener(e -> {
      System.out.println("abandon");
      view.goToMenu();
    });

    sauvegarder = Abstract.createbuttonJeu2("src/main/resources/sauvegarder.png");
    sauvegarder.addActionListener(e -> {
      String m = sauvMatrix();
      System.out.println(m);
      m = sauvPosition();
      System.out.println(m);
      data.addGraph(this.nbSommets, sauvMatrix(), sauvPosition(), niveau);
      System.out.println(data.getGraphByGraphID(0));
      System.out.println("Sauv");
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

    // ------------ un panel ------------

    grapheTmp.setBounds(0, 0, Abstract.WIDTH, Abstract.HEIGHT - 120);
    grapheTmp.setBackground(Color.white);

    addElements();
  }

  private boolean addArreteMatrice(int s, int d, boolean oriente) {
    if (matrix[s][d] == 0) {
      matrix[s][d] = 1;
      if (!oriente) {
        matrix[d][s] = 1;
      }
      // this.grapheTmp.pa;
      System.out.println(sauvMatrix());
      return true;
    }
    return false;
  }

  private void deselectionnerSommet() {
    premierSommet = null;
    secondSommet = null;
  }

  public String sauvPosition() {
    String position = "";
    for (SommetG sommet : sommets) {
      position += "(" + sommet.getId() + ";" + sommet.getX() + ";" + sommet.getY() + ")";
    }
    return position;
  }

  public String sauvMatrix() {
    StringBuilder builder = new StringBuilder();
    for (int i = 0; i < nbSommets; i++) {
      for (int j = 0; j < nbSommets - 1; j++) {
        builder.append(matrix[i][j] + ",");
      }
      builder.append(matrix[i][nbSommets - 1] + ";");
    }
    return (builder.toString());
  }

  public boolean drawArrete(SommetG sommet1, SommetG sommet2) {
    Graphics2D g2d = (Graphics2D) grapheTmp.getGraphics();
    if (sommet1 != null && sommet2 != null) {
      if (matrix[sommet2.getId()][sommet1.getId()] == 0 ||
          matrix[sommet1.getId()][sommet2.getId()] != 1) {
        g2d.setColor(Color.BLUE);
        g2d.setStroke(new BasicStroke(4));
        g2d.drawLine(sommet1.getX() + 12, sommet1.getY() + 12, sommet2.getX() + 8,
            sommet2.getY() + 12);
      }

      g2d.setColor(Color.GREEN);
      double theta = Math.atan2(sommet1.getY() - sommet2.getY(), sommet1.getX() -
          sommet2.getX());

      int x = (sommet1.getX() + sommet2.getX()) / 2;
      int y = (sommet1.getY() + sommet2.getY()) / 2;

      AffineTransform transform = AffineTransform.getTranslateInstance(x, y);

      transform.rotate(theta);
      Shape arrowhead = transform
          .createTransformedShape(new Polygon(new int[] { 0, -25, -25 }, new int[] { 0,
              10, -10 }, 3));
      g2d.fill(arrowhead);

      matrix[sommet1.getId()][sommet2.getId()] = 1;
      // for (SommetG sommet : sommets) {
      // sommet.paintComponents(g2d);
      // }
      repaint();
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
    // c.fill = GridBagConstraints.HORIZONTAL;
    c.insets = new Insets(-30, 30, 10, 30);
    c.gridx = 0;
    c.gridy = 0;
    this.bottomBar.add(retour, c);
    c.gridx++;
    this.bottomBar.add(sauvegarder, c);
    c.gridx++;
    this.bottomBar.add(recommencer, c);
    c.gridx++;
    this.bottomBar.add(addArreteB, c);
    c.gridx++;
    this.bottomBar.add(addSommet, c);
  }

  private void addElements() {
    this.setLayout(null);
    addElementsbottom();
    this.add(grapheTmp);
    this.add(bottomBar);
  }

  private class AjouterArrete extends JFrame {
    JPanel panel;
    JLabel msg, source, des, oriente;
    JButton enter;
    JComboBox<Integer> comboDes, comboSource;
    JComboBox<Boolean> comboOriente;

    public AjouterArrete(int nb) {
      this.panel = new JPanel();

      msg = new JLabel("veuillez chosir pour sauvegarder");

      source = new JLabel("Source");
      comboSource = new JComboBox<>();

      des = new JLabel("Destination");
      comboDes = new JComboBox<>();

      Boolean[] choixb = { true, false };
      oriente = new JLabel("Oriente");
      comboOriente = new JComboBox<>(choixb);

      enter = Abstract.createbuttonJeu("Enter", "");
      enter.addActionListener(e -> {
        premierSommet = sommets.get(comboSource.getSelectedIndex());
        secondSommet = sommets.get(comboDes.getSelectedIndex());
        System.out.println("sommet s " + comboSource.getSelectedIndex() + " or " + comboOriente.getSelectedItem());
        if (addArreteMatrice(comboSource.getSelectedIndex(), comboDes.getSelectedIndex(),
            (Boolean) comboOriente.getSelectedItem())) {
          grapheTmp.repaint();
          EditGraphe.this.repaint();
          // drawArrete(secondSommet, premierSommet);
          dispose();
        } else
          JOptionPane.showMessageDialog(this, "L'Ajout de l'arrete n'est pas possible", "ERREUR",
              JOptionPane.ERROR_MESSAGE);
      });

      fillComboBox(nb);
      setStyle();
      addComonents();

      this.setTitle("Arrete");
      this.setMinimumSize(new Dimension(400, 300));
      setDefaultCloseOperation(DISPOSE_ON_CLOSE);
      this.setVisible(true);
      this.pack();
      Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
      this.setLocation(dim.width / 2 - this.getPreferredSize().width / 2,
          dim.height / 2 - this.getPreferredSize().height / 2 - 50);
    }

    private void addComonents() {
      this.panel.setLayout(new GridBagLayout());
      this.panel.setBackground(Abstract.appColor);
      GridBagConstraints c = new GridBagConstraints();
      c.fill = GridBagConstraints.HORIZONTAL;
      c.insets = new Insets(10, 0, 10, 0);
      c.gridx = 0;
      c.gridwidth = 2;
      c.gridy = 0;
      this.panel.add(msg, c);

      c.gridwidth = 1;
      c.gridy++;
      this.panel.add(source, c);
      c.gridx++;
      this.panel.add(comboSource, c);

      c.gridy++;
      this.panel.add(comboDes, c);
      c.gridx--;
      this.panel.add(des, c);

      c.gridy++;
      this.panel.add(oriente, c);
      c.gridx++;
      this.panel.add(comboOriente, c);

      c.gridx--;
      c.gridy++;
      c.gridwidth = 2;
      this.panel.add(enter, c);

      this.setContentPane(this.panel);

    }

    private void setStyle() {
      this.msg.setFont(Abstract.loadFontP());
      this.msg.setForeground(Abstract.textColor);

      this.source.setFont(Abstract.loadFontP());
      this.source.setForeground(Abstract.textColor);

      this.des.setFont(Abstract.loadFontP());
      this.des.setForeground(Abstract.textColor);

      this.oriente.setFont(Abstract.loadFontP());
      this.oriente.setForeground(Abstract.textColor);

    }

    private void fillComboBox(int n) {
      for (int i = 0; i < n; i++) {
        comboSource.addItem(i);
        comboDes.addItem(i);
      }
    }
  }

}
