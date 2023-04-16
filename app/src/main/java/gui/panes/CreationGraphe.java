package gui.panes;

import java.awt.BasicStroke;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.AffineTransform;

import java.util.LinkedList;
import javax.swing.*;

import gui.Abstract;
import gui.Arrete;
import gui.SommetG;
import gui.View;

import java.awt.event.*;

import model.Database;

public class CreationGraphe extends JPanel {
    private int idS;
    private JButton retour, sauvegarder, recommencer, addArreteB;
    private JPanel bottomBar, grapheTmp;
    private LinkedList<SommetG> sommets;
    private JCheckBox addSommet;
    private int currentFrameWidth, currentFrameHeight;
    private ResizeListener resize;
    LinkedList<LinkedList<Integer>> matrice;
    public static SommetG premier, second;

    public CreationGraphe(View view, boolean oriente) {

        this.setBackground(Abstract.appColor);
        this.setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));

        sommets = new LinkedList<>();
        matrice = new LinkedList<>();

        // ------------add Sommet check box----------------------
        addSommet = new JCheckBox("Sommet");
        addSommet.setFont(Abstract.textFont1);
        addSommet.setBackground(Abstract.appColor);
        addSommet.setForeground(Abstract.textColor);
        addSommet.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (addSommet.isSelected()) {
                    System.out.println("check sommet selected");
                    SommetG sommet = new SommetG(idS, (Abstract.WIDTH - 25) / 2, (Abstract.HEIGHT - 25) / 2, true);
                    idS++;
                    sommets.add(sommet);
                    grapheTmp.add(sommet);
                    repaint();
                }
            }
        });

        this.addArreteB = Abstract.createbuttonJeu2("src/main/resources/fleche.png");
        this.addArreteB.addActionListener(e -> {
            if (premier != null && second != null) {
                addArreteMatrice(premier.getId(), second.getId(), oriente);
                System.out.println(sauvMatrix());
                reInitSommet();
                grapheTmp.repaint();
                CreationGraphe.this.repaint();

            }

        });
        this.grapheTmp = new JPanel() {
            @Override
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                for (int i = 0; i < matrice.size(); i++) {
                    for (int j : matrice.get(i)) {
                        // if (matrix[i][j] == 1) {
                        g2d.setColor(Color.BLUE);
                        g2d.setStroke(new BasicStroke(1));
                        g2d.drawLine(sommets.get(i).getX() + 12, sommets.get(i).getY() + 12,
                                sommets.get(j).getX() + 8,
                                sommets.get(j).getY() + 12);
                        if (oriente) {
                            g2d.setColor(Color.GREEN);
                            double theta = Math.atan2(sommets.get(i).getY() - sommets.get(j).getY(),
                                    sommets.get(i).getX() - sommets.get(j).getX());

                            int x = (sommets.get(i).getX() + sommets.get(j).getX()) / 2;
                            int y = (sommets.get(i).getY() + sommets.get(j).getY()) / 2;

                            AffineTransform transform = AffineTransform.getTranslateInstance(x, y);

                            transform.rotate(theta);
                            Shape arrowhead = transform
                                    .createTransformedShape(
                                            new Polygon(new int[] { 0, -25, -25 }, new int[] { 0, 10, -10 }, 3));
                            g2d.fill(arrowhead);
                        }
                        }
                    /*int [][] matrix = ListeToMatrice(); 
                    for (int i = 0; i < sommets.size(); i++) {
                        for (int j = i + 1; j < sommets.size(); j++) {
                            if (matrix[i][j] == 1 || matrix[j][i] == 1) {
                            // g2d.setColor(Color.BLUE);
                            // g2d.setStroke(new BasicStroke(4));
                            new Arrete(sommets.get(i).getX(), sommets.get(i).getY(), sommets.get(j).getX(), sommets.get(j).getY(),  sommets.get(j).returnSize()).drawArrete(g, 3);
                            if (matrix[j][i] == 1 && matrix[i][j] == 1) {
                              new Arrete(sommets.get(j).getX(), sommets.get(j).getY(), sommets.get(i).getX(), sommets.get(i).getY(),sommets.get(j).returnSize())
                                  .drawFleche(g);
                              new Arrete(sommets.get(i).getX(), sommets.get(i).getY(), sommets.get(j).getX(), sommets.get(j).getY(),  sommets.get(j).returnSize())
                                  .drawFleche(g);
                            } else {
                              if (matrix[i][j] == 1) {
                                new Arrete(sommets.get(i).getX(), sommets.get(i).getY(), sommets.get(j).getX(), sommets.get(j).getY(),  sommets.get(j).returnSize())
                                    .drawFleche(g);
                              } else {
                                new Arrete(sommets.get(j).getX(), sommets.get(j).getY(), sommets.get(i).getX(), sommets.get(i).getY(),  sommets.get(j).returnSize())
                                    .drawFleche(g);
                              }
                            }
                          }
                    }*/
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
            new Sauv();
        });

        recommencer = Abstract.createbuttonJeu2("src/main/resources/recommencer.png");
        recommencer.addActionListener(e -> {
            grapheTmp.removeAll();
            sommets.clear();
            grapheTmp.repaint();
            idS = 0;
            premier = null;
            second = null;
            System.out.println("removes " + matrice.removeAll(matrice));
            System.out.println("recommencer");
        });

        // ------------ un panel ------------

        grapheTmp.setBounds(0, 0, Abstract.WIDTH, Abstract.HEIGHT - 120);
        grapheTmp.setBackground(Color.white);

        addElements();

        // To resize all component after JFrame resized
        this.currentFrameHeight = Abstract.HEIGHT;
        this.currentFrameWidth = Abstract.WIDTH;
        resize = new ResizeListener(this);

        addComponentListener(new ComponentAdapter() {
            public void componentResized(ComponentEvent e) {
                currentFrameWidth = e.getComponent().getWidth();
                currentFrameHeight = e.getComponent().getHeight();
                resize.setCurrentH(currentFrameHeight);
                resize.setCurrentW(currentFrameWidth);
                resize.ResizeAllComponent();
            }
        });

    }

    private boolean addArreteMatrice(int s, int d, boolean oriente) {
        int m = (s > d) ? s : d;
        int i = matrice.size() - 1;
        while (i < m) {
            matrice.add(new LinkedList<Integer>());
            i++;
        }
        if (rechMatrice(s, d) == -1) {
            matrice.get(s).add(d);
            if (!oriente) {
                matrice.get(d).add(s);
            }
            return true;
        }

        // for (int k = 0; k < matrice.size(); k++) {
        // System.out.println("k == " + k + " ");
        // for (int j = 0; j < matrice.get(k).size(); j++) {
        // System.out.print(matrice.get(k).get(j) + " ");
        // }
        // System.out.println("\n");
        // }
        // if (matrix[s][d] == 0) {
        // matrix[s][d] = 1;
        // if (!oriente) {
        // matrix[d][s] = 1;
        // }
        // System.out.println(sauvMatrix());
        // return true;
        // }
        return false;
    }

    private int rechMatrice(int s, int d) {
        for (int i = 0; i < matrice.get(s).size(); i++) {
            if (matrice.get(s).get(i) == d) {
                return i;
            }
        }
        return -1;
    }

    public int [][] ListeToMatrice() {
        int n = matrice.size();
        int[][] matrix = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
            matrix[i][j] = matrice.get(i).get(j).intValue();
            System.out.println(matrix[i][j]);
            }
        }
        System.out.println(matrix.length);
        System.out.println(n);
        return matrix ;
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
        for (int i = 0; i < matrice.size(); i++) {
            for (int j = 0; j < matrice.size() - 1; j++) {
                if (rechMatrice(i, j) != -1)
                    builder.append(1 + ",");
                else
                    builder.append(0 + ",");
            }
            if (rechMatrice(i, matrice.size() - 1) != -1)
                builder.append(1 + ";");
            else
                builder.append(0 + ";");
        }
        builder.append(matrice.size()); // enregister le nombre de sommets a la fin
        return (builder.toString());
    }

    private void sauvegarde(int i) {
        String f, p;
        if (i == 0) {
            f = "grapheF.txt";
            p = "PositionsF.txt";
        } else if (i == 1) {
            f = "grapheM.txt";
            p = "PositionsM.txt";
        } else {
            f = "grapheD.txt";
            p = "PositionsD.txt";
        }
        String m = sauvMatrix();
        System.out.println(m);
        m = sauvPosition();
        System.out.println(m);
        Database.appendLineInFile(f, sauvMatrix());
        Database.appendLineInFile(p, sauvPosition());
    }

    private void addElementsbottom() {
        bottomBar.setBackground(Abstract.appColor);
        this.bottomBar.setBounds(0, Abstract.HEIGHT - 120, Abstract.WIDTH, 120);
        this.bottomBar.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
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

    public static void reInitSommet() {
        premier = null;
        second = null;
    }

    private class Sauv extends JFrame {
        JLabel msg;
        JButton enter;
        JComboBox<String> choix;

        public Sauv() {

            msg = new JLabel("veuillez chosir pour sauvegarder");

            String[] choixb = { "Facile", "Moyen", "Difficile" };
            choix = new JComboBox<>(choixb);

            enter = Abstract.createbuttonJeu("Enter", "");
            enter.addActionListener(e -> {
                sauvegarde(choix.getSelectedIndex());
                dispose();
                JOptionPane.showMessageDialog(Sauv.this, "Sauvegarde terminee ", "INFORMATION",
                        JOptionPane.INFORMATION_MESSAGE);
            });

            setStyle();
            addComonents();

            setDefaultCloseOperation(DISPOSE_ON_CLOSE);
            this.setVisible(true);
            this.pack();
            Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
            this.setLocation(dim.width / 2 - this.getPreferredSize().width / 2,
                    dim.height / 2 - this.getPreferredSize().height / 2 - 50);
        }

        private void addComonents() {
            this.setLayout(new GridBagLayout());
            GridBagConstraints c = new GridBagConstraints();
            c.fill = GridBagConstraints.HORIZONTAL;
            c.insets = new Insets(10, 10, 10, 10);
            c.gridx = 0;
            c.gridwidth = 2;
            c.gridy = 0;
            this.add(msg, c);

            c.gridy++;
            this.add(choix, c);
            c.gridy++;
            this.add(enter, c);

        }

        private void setStyle() {
            this.setTitle("Sauvegarde");
            this.getContentPane().setBackground(Abstract.appColor);
            this.setMinimumSize(new Dimension(300, 200));

            this.msg.setFont(Abstract.textFont1);
            this.msg.setForeground(Abstract.textColor);

            this.choix.setFont(Abstract.textFont1);
            this.choix.setForeground(Abstract.textColor);
            this.choix.setBackground(Abstract.appColor);

        }

    }

}
