package gui;

import java.awt.BasicStroke;

import java.awt.Color;

import java.awt.Container;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Polygon;
import java.awt.Shape;
import java.awt.Toolkit;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.geom.AffineTransform;
import java.awt.geom.Line2D;
import java.io.IOException;
import java.util.LinkedList;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.event.MouseInputListener;

import gui.SommetG;
import model.Database;
import model.Court;
//import EditGraphe.SommetG;

public class EditGraphe extends JFrame {
    private int nbSommets;
    private int[][] matrix;
    private static int id = 0;
    private JPanel panel;
    private JPanel bottomBar;
    private JPanel grapheTmp;
    private GridBagConstraints c;
    private LinkedList<SommetG> sommets;
    int compteurClics = 0;
    private SommetG premierSommet;
    private SommetG secondSommet;
    private SommetG sommetSelectionne;
    private String niveau;
    private JCheckBox addSommet = new JCheckBox("Add un sommet ");

    private JCheckBox addArrete = new JCheckBox("Add une arrete");

    public EditGraphe(View view, int width, int height, int nbSommets) throws IOException {
        this.nbSommets = nbSommets;
        if (nbSommets < 5)
            niveau = "Facile";
        else if (nbSommets < 10 && nbSommets >= 5)
            niveau = "Moyenne";
        else
            niveau = "Difficile";
        sommets = new LinkedList<>();
        matrix = new int[nbSommets][nbSommets];
        this.nbSommets = nbSommets;
        // this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // this.setTitle("GAME");
        this.setMinimumSize(new Dimension(width, height));

        this.grapheTmp = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D gr = (Graphics2D) g;

                super.paintComponent(g);

                for (SommetG sommet : sommets) {
                    sommet.dessiner(g);

                }

                // il ne dessine pas les
                // arretess§!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
                for (SommetG sommet1 : sommets) {
                    for (SommetG sommet2 : sommets) {
                        if (sommet1.getId() != sommet2.getId() && matrix[sommet1.getId()][sommet2.getId()] == 1) {
                            addArrete(sommet1, sommet2);
                            System.out.println(
                                    "le premierSommet est " + sommet1.getId() + "le deuxieme est " + sommet2.getId());
                        }
                    }
                }
            }
        };

        this.grapheTmp.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                if (addArrete.isSelected()) {
                    addSommet.setSelected(false);
                    for (SommetG sommet : sommets) {
                        int x = e.getX();
                        int y = e.getY();
                        System.out.println(sommet.getId());
                        System.out.println("je suis à la ligne 117");
                        if (sommet.contient(x, y)) {
                            if (premierSommet == null)
                                premierSommet = sommet;
                            if (sommet != premierSommet)
                                secondSommet = sommet;
                            if (premierSommet != null && secondSommet != null) {
                                addArrete(premierSommet, secondSommet);
                            }
                            System.out.println("Clic détecté sur le sommet " + sommet.getId());
                            System.out.println("le sommet " + premierSommet.getId());
                            secondSommet = premierSommet;
                            premierSommet = null;
                            break;
                        }
                    }
                }
                System.out.println("mouse pressd");
                int x = e.getX();
                int y = e.getY();
            }
        });

        // ----------------------Container pane------------------
        this.panel = new JPanel();
        this.panel.setBackground(Color.WHITE);
        this.panel.setLayout(new GridBagLayout());
        c = new GridBagConstraints();

        this.setContentPane(panel);

        // ------------------------bottomPart -------------------------
        c.insets = new Insets(0, 40, 0, 40);
        bottomBar = new JPanel();
        bottomBar.setPreferredSize(new Dimension(width, 80));
        bottomBar.setBackground(new Color(88, 40, 127));
        this.bottomBar.setLayout(new GridBagLayout());

        JButton retour = new JButton("Retour");
        retour.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        retour.addActionListener(e -> {
            System.out.println("retour");
            System.out.println("abandon");
            EditGraphe.this.dispose();
            // view.setVisible(true);
        });
        c.gridx = 0;
        c.gridy = 0;
        this.bottomBar.add(retour, c);

        JButton sauvegarder = new JButton("Sauv");
        sauvegarder.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        sauvegarder.addActionListener(e -> {
            Database databaseEditGraphe = new Database();
            databaseEditGraphe.addGraph(this.nbSommets, sauvMatrix(), sauvPosition(), niveau);
            // avant d'enregistrer , il faut vérifier que c'est eulérien!!!!
            sauvMatrix();
            sauvPosition();
            System.out.println("Sauv");
            JOptionPane.showMessageDialog(null, "Vous avez sauvegrader le graph dans la base de données.");
            // dispose();
        });
        c.gridx++;
        this.bottomBar.add(sauvegarder, c);

        JButton recommencer = new JButton("Recommencer");
        recommencer.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        recommencer.addActionListener(e -> {
            for (SommetG s : sommets) {
                grapheTmp.remove(s);
            }
            sommets.clear();
            grapheTmp.repaint();
            id = 0;
            this.matrix = new int[this.nbSommets][this.nbSommets];
            System.out.println("recommencer");
        });

        c.gridx++;
        this.bottomBar.add(recommencer, c);

        addArrete.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        c.gridx++;
        this.bottomBar.add(addArrete);
        c.gridx = 0;
        c.gridy = 0;

        addSommet.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        // AJOUTER UN SOMMET
        addSommet.addActionListener(e -> ajouterSommet());
        // addArrete.addActionListener(e -> addArrete(premierSommet,secondSommet));
        grapheTmp.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                selectionnerSommet(e.getX(), e.getY());
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                deselectionnerSommet();
            }
        });

        grapheTmp.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                deplacerSommet(e.getX(), e.getY());
                repaint();
                for (int i = 0; i < sommets.size(); i++) {
                    for (int j = i + 1; j < sommets.size(); j++) {
                        if (matrix[i][j] == 1) {
                            addArrete(sommets.get(i), sommets.get(j));
                            // repaint();
                            System.out.println(
                                    "le premierSommet est " + sommets.get(i) + "le deuxieme est " + sommets.get(j));
                        }

                    }
                }
            }
        });

        nbSommets -= nbSommets;
        c.gridx++;
        this.bottomBar.add(addSommet);

        c.insets = new Insets(0, 0, 0, 0);
        c.gridy++;
        // ------------ un panel tomporaire ------------

        grapheTmp.setPreferredSize(new Dimension(width, height - 20 - (bottomBar.getPreferredSize().height * 2)));
        grapheTmp.setBackground(Color.WHITE);
        this.getContentPane().add(grapheTmp, c);
        c.gridy++;
        this.getContentPane().add(bottomBar, c);

        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize(); // pour mettre au centre de l'ecrant
        this.setLocation(dim.width / 2 - this.getSize().width / 2,
                dim.height / 2 - this.getSize().height / 2 - 50);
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
        sommetSelectionne = null;
    }

    private void deplacerSommet(int x, int y) {
        if (sommetSelectionne != null) {
            sommetSelectionne.deplacer(x, y);

            panel.repaint();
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
        String matrice = "";
        String matrixs = "";
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                if (j != matrix.length - 1)
                    matrixs += String.valueOf(matrix[i][j]) + ",";
                else
                    matrixs += String.valueOf(matrix[i][j]) + ";";
            }
            matrice += matrixs;
        }
        return matrixs;
    }

    private void ajouterSommet() {
        if (addSommet.isSelected())
            addArrete.setSelected(false);
        SommetG sommet = new SommetG(id, 144, 144, true);
        id++;
        sommets.add(sommet);
        panel.repaint();
    }

    // private SommetG getSommetClique(MouseEvent e) {
    // for (SommetG sommet : sommets) {
    // System.out.println("le sommet n'est pas null"+sommet.contains(e.getPoint()));
    // if (sommet.contains(e.getPoint())) {
    // System.out.println("le sommet n'est pas null");
    // return sommet;
    // }
    // }
    // System.out.println("le sommet eeeest pas null");
    // return null;
    // }

    private void addArrete(SommetG sommet1, SommetG sommet2) {
        Graphics2D g2d = (Graphics2D) grapheTmp.getGraphics();
        if (matrix[sommet2.getId()][sommet1.getId()] == 0 || matrix[sommet1.getId()][sommet2.getId()] != 1) {
            g2d.setColor(Color.BLUE);
            g2d.setStroke(new BasicStroke(4));
            g2d.drawLine(sommet1.getX() + 12, sommet1.getY() + 12, sommet2.getX() + 8, sommet2.getY() + 12);
        }

        g2d.setColor(Color.GREEN);
        double theta = Math.atan2(sommet1.getY() - sommet2.getY(), sommet1.getX() - sommet2.getX());

        // int xx = 0,yy = 0;
        // if(sommet1.getY()>sommet2.getY()) {
        // xx = sommet1.getX()+22;
        // yy = sommet1.getY()+10;
        // }

        AffineTransform transform = AffineTransform.getTranslateInstance(sommet1.getX() + 22, sommet1.getY() + 10);
        transform.rotate(theta);
        Shape arrowhead = transform
                .createTransformedShape(new Polygon(new int[] { 0, -25, -25 }, new int[] { 0, 10, -10 }, 3));
        g2d.fill(arrowhead);

        matrix[sommet1.getId()][sommet2.getId()] = 1;
        for (SommetG sommet : sommets) {
            sommet.dessiner(g2d);
        }
    }

    // public static void main(String[] args) {
    // try {
    //
    // // EditGraphe j = new EditGraphe(1000, 800,5);
    // EditGraphe j = new EditGraphe(1000, 800, 5);
    // j.pack();
    // j.setVisible(true);
    //
    // EventQueue.invokeLater(() -> {
    // j.setVisible(true);
    // });
    // } catch (Exception e) {
    // e.printStackTrace();
    // JOptionPane.showMessageDialog(null, "This Window is not available right
    // now.");
    // }
    // }

}
