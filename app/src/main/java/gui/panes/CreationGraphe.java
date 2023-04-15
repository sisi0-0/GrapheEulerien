package gui.panes;

import java.awt.BasicStroke;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.AffineTransform;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

import java.util.LinkedList;
import javax.swing.*;

import gui.Abstract;
import gui.SommetG;
import gui.View;
import gui.panes.Touches.Echape;
import gui.panes.Touches.Retour;
import model.Database;
import model.Graphe;

public class CreationGraphe extends JPanel {
    private int idS;
    private JButton retour, sauvegarder, recommencer, addArreteB, valider;
    private JPanel navBar, bottomBar, grapheTmp;
    private LinkedList<SommetG> sommets;
    private JCheckBox addSommet;
    private int currentFrameWidth, currentFrameHeight;
    private ResizeListener resize;
    LinkedList<LinkedList<Integer>> matrice;
    public static SommetG premier, second;
    private Sauv sauv;

    private Graphe graphe;

    public CreationGraphe(View view, boolean oriente) {

        this.setLayout(null);
        this.setBackground(Color.red);
        this.setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));

        // ---------------touches----------------------

        Action echape, retourArr, toucheSauv;

        echape = new Echape(view);
        this.getInputMap().put(KeyStroke.getKeyStroke("Q"), "echapeAction");
        this.getActionMap().put("echapeAction", echape);

        retourArr = new Retour(view, this);
        this.getInputMap().put(KeyStroke.getKeyStroke("R"), "retourArrAction");
        this.getActionMap().put("retourArrAction", retourArr);

        toucheSauv = new ToucheSauv();
        this.getInputMap().put(KeyStroke.getKeyStroke("S"), "toucheSauvAction");
        this.getActionMap().put("toucheSauvAction", toucheSauv);

        sommets = new LinkedList<>();
        matrice = new LinkedList<>();

        // ------------add Sommet check box----------------------
        addSommet = new JCheckBox("Sommet");
        addSommet.setFocusable(false);
        addSommet.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (addSommet.isSelected()) {
                    System.out.println("check sommet selected");
                    SommetG sommet = new SommetG(idS, (Abstract.WIDTH - 25) / 2, (Abstract.HEIGHT - 25) / 2, true,
                            null);
                    idS++;
                    sommets.add(sommet);
                    grapheTmp.add(sommet);
                    addSommet.setFocusable(false);
                    repaint();
                }
            }
        });

        this.addArreteB = Abstract.createbuttonJeu2("src/main/resources/fleche.png", "");
        this.addArreteB.addActionListener(e -> {
            if (premier != null && second != null) {
                addArreteMatrice(premier.getId(), second.getId(), oriente);
                System.out.println(sauvMatrix());
                premier.setBackground(Abstract.appColor);
                second.setBackground(Abstract.appColor);
                reInitSommet();
                grapheTmp.repaint();
                CreationGraphe.this.repaint();
            }

        });
        this.grapheTmp = new JPanel() {
            @Override
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (premier != null) {
                    premier.setBtnColor(Color.RED);
                }
                if (second != null) {
                    second.setBtnColor(Color.RED);
                }
                Graphics2D g2d = (Graphics2D) g;
                for (int i = 0; i < matrice.size(); i++) {
                    for (int j : matrice.get(i)) {
                        // if (matrix[i][j] == 1) {
                        g2d.setColor(Color.BLUE);
                        g2d.setStroke(new BasicStroke(2));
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
                        // }
                    }
                }
            }
        };
        // ----------------------Container pane------------------

        // ------------------------bottomPart -------------------------
        navBar = new JPanel();
        this.navBar.setBounds(0, 0, Abstract.WIDTH, 80);

        retour = Abstract.createbuttonJeu2("src/main/resources/exit.png", "");
        retour.addActionListener(e -> {
            Retour.retourArriere(view, CreationGraphe.this);
        });

        sauvegarder = Abstract.createbuttonJeu2("src/main/resources/sauvegarder.png", "");
        sauvegarder.addActionListener(e -> {
            if (sauv == null) {
                sauv = new Sauv();
            } else
                sauv.setVisible(true);
        });

        recommencer = Abstract.createbuttonJeu2("src/main/resources/recommencer.png", "");
        recommencer.addActionListener(e -> {
            grapheTmp.removeAll();
            sommets.clear();
            grapheTmp.repaint();
            idS = 0;
            reInitSommet();
            System.out.println("removes " + matrice.removeAll(matrice));
            System.out.println("recommencer");
        });

        valider = Abstract.createbuttonJeu2("", "Valider");
        // valider.setPreferredSize(recommencer.getPreferredSize());
        valider.addActionListener(e -> {
            this.graphe = new Graphe(oriente, sauvMatrix());
            String msg;
            if (graphe.isEulirian() == -1)
                msg = "votre Graphe n'est pas eulerian ";
            else
                msg = "Votre graphe est bien eulerian";
            JOptionPane.showMessageDialog(this, msg, "INFORMATION",
                    JOptionPane.INFORMATION_MESSAGE);
        });

        bottomBar = new JPanel();

        // ------------ un panel ------------
        addElements();
        setstyle();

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

    private String sauvPosition() {
        String position = "";
        for (SommetG sommet : sommets) {
            position += "(" + sommet.getId() + ";" + sommet.getX() + ";" + sommet.getY() + ")";
        }
        return position;
    }

    private String sauvMatrix() {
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

    private void setstyle() {

        navBar.setBackground(Abstract.appColor);

        JLabel titre = Abstract.titreJlabel("Creation", 50);
        // this.navBar.setLayout(new GridBagLayout());
        // GridBagConstraints c = new GridBagConstraints();
        // c.fill = GridBagConstraints.HORIZONTAL;
        // c.gridx = 0;
        // c.gridy = 0;
        // this.navBar.add(titre, c);
        // c.insets = new Insets(0, 100, 0, 0);
        // c.gridx++;
        // this.navBar.add(valider, c);

        this.navBar.setLayout(null);
        titre.setBounds(Abstract.WIDTH / 2 - 150, 10, 300, 50);
        this.navBar.add(titre);
        // Abstract.WIDTH - valider.getPreferredSize().width - 20,
        valider.setBounds(10, (navBar.getHeight() - recommencer.getPreferredSize().height) / 2,
                valider.getPreferredSize().width, recommencer.getPreferredSize().height);
        System.out.println(valider.getPreferredSize().width + " i  " + valider.getPreferredSize().height);
        this.navBar.add(valider);

        bottomBar.setBackground(Abstract.appColor);
        this.bottomBar.setBounds(0, Abstract.HEIGHT - 115, Abstract.WIDTH, 80);
        this.bottomBar.setLayout(new GridBagLayout());
        addElementsbottom();

        grapheTmp.setBounds(0, navBar.getHeight() + navBar.getY(), Abstract.WIDTH,
                bottomBar.getY() - navBar.getHeight());

        System.out.println(Abstract.HEIGHT - navBar.getHeight() - bottomBar.getHeight());
        System.out.println(
                this.getHeight() + " " + this.getPreferredSize().getHeight() + " " + bottomBar.getHeight() + " "
                        + bottomBar.getY());

        grapheTmp.setBackground(Color.WHITE);
        this.grapheTmp.setLayout(null);

        addSommet.setFont(Abstract.textFont);
        addSommet.setBackground(Abstract.appColor);
        addSommet.setForeground(Abstract.textColor);
    }

    private void addElementsbottom() {
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(0, 25, 0, 25);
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
        c.gridx++;
        // this.bottomBar.add(valider, c);
    }

    private void addElements() {
        this.add(navBar);
        this.add(grapheTmp);
        this.add(bottomBar);
    }

    public static void reInitSommet() {
        premier.setBtnColor(Abstract.appColor);
        second.setBtnColor(Abstract.appColor);
        premier = null;
        second = null;
    }

    private class Sauv extends JFrame {
        JLabel msg;
        JButton enter;
        JComboBox<String> choix;

        public Sauv() {

            msg = Abstract.gameJlabel("veuillez chosir pour sauvegarder", 20);

            String[] choixb = { "Facile", "Moyen", "Difficile" };
            choix = new JComboBox<>(choixb);

            enter = Abstract.createbutton("Enter", 50, 30);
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

            // this.msg.setFont(Abstract.textFont);
            // this.msg.setForeground(Abstract.textColor);

            this.choix.setFont(Abstract.textFont);
            this.choix.setForeground(Abstract.textColor);
            this.choix.setBackground(Abstract.appColor);

        }

    }

    private class ToucheSauv extends AbstractAction {

        @Override
        public void actionPerformed(ActionEvent e) {
            if (sauv == null) {
                sauv = new Sauv();
            } else
                sauv.setVisible(true);
        }

    }

}
