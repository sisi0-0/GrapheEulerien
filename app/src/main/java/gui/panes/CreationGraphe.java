package gui.panes;

import java.awt.BasicStroke;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.AffineTransform;

import java.util.LinkedList;
import javax.swing.*;

import gui.Abstract;
import gui.SommetG;
import gui.View;

import java.awt.event.*;

import model.Database;
//import EditGraphe.SommetG;

public class CreationGraphe extends JPanel {
    private int nbSommets;
    private int[][] matrix;
    public static int idG;
    private int idS;
    private JButton retour, sauvegarder, recommencer, addArreteB;
    private JPanel bottomBar, grapheTmp;
    private LinkedList<SommetG> sommets;
    // int compteurClics = 0;
    private JCheckBox addSommet;
    private int currentFrameWidth, currentFrameHeight;
    private ResizeListener resize;

    // private JCheckBox addArrete;
    LinkedList<LinkedList<Integer>> matrice;

    class node {
        int val;
        LinkedList<node> freres;
    }

    public CreationGraphe(View view, int nbSommets, Database data) {

        this.setBackground(Abstract.appColor);
        this.setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));

        sommets = new LinkedList<>();
        matrice = new LinkedList<>();

        matrix = new int[nbSommets][nbSommets];
        this.nbSommets = nbSommets;
        // if (nbSommets < 5)
        // niveau = "Facile";
        // else if (nbSommets < 10 && nbSommets >= 5)
        // niveau = "Moyenne";
        // else
        // niveau = "Difficile";

        // ------------add Sommet check box----------------------
        addSommet = new JCheckBox("Sommet");
        addSommet.setFont(Abstract.textFont1);
        addSommet.setBackground(Abstract.appColor);
        addSommet.setForeground(Abstract.textColor);
        addSommet.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (addSommet.isSelected()) {
                    System.out.println("check sommet selected");
                    // if (sommets.size() < nbSommets)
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
            System.out.println("abandon");
            new AjouterArrete(sommets.size());
        });
        this.grapheTmp = new JPanel() {

            @Override
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Graphics2D gr = (Graphics2D) g;
                Graphics2D g2d = (Graphics2D) g;
                for (int i = 0; i < matrice.size(); i++) {
                    for (int j : matrice.get(i)) {
                        // if (matrix[i][j] == 1) {
                        g2d.setColor(Color.BLUE);
                        g2d.setStroke(new BasicStroke(4));
                        g2d.drawLine(sommets.get(i).getX() + 12, sommets.get(i).getY() + 12,
                                sommets.get(j).getX() + 8,
                                sommets.get(j).getY() + 12);
                        if (rechMatrice(j, i) == -1) {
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
                        // }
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
            Database.appendLineInFile("graph.txt", sauvMatrix());
            Database.appendLineInFile("Positions.txt", sauvPosition());
            // data.addGraph(this.nbSommets, sauvMatrix(), sauvPosition(), niveau);
            idG++;
            System.out.println(data.getGraphByGraphID(0));
            System.out.println("Sauv");
        });

        recommencer = Abstract.createbuttonJeu2("src/main/resources/recommencer.png");
        recommencer.addActionListener(e -> {
            grapheTmp.removeAll();
            sommets.clear();
            grapheTmp.repaint();
            idS = 0;
            this.matrix = new int[this.nbSommets][this.nbSommets];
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
                // System.out.println(e.getComponent());
                resize.setCurrentH(currentFrameHeight);
                resize.setCurrentW(currentFrameWidth);
                resize.ResizeAllComponent();
                // resetAllComponentFont();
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
            // builder.append(matrix[i][nbSommets - 1] + ";");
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
            repaint();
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
                System.out.println(
                        "sommet s " + comboSource.getSelectedIndex() + " or " + comboOriente.getSelectedItem());
                if (addArreteMatrice(comboSource.getSelectedIndex(), comboDes.getSelectedIndex(),
                        (Boolean) comboOriente.getSelectedItem())) {
                    grapheTmp.repaint();
                    CreationGraphe.this.repaint();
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
