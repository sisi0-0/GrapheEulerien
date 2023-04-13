package gui.panes;

import javax.swing.*;

import gui.*;
import gui.panes.Touches.Echape;
import gui.panes.Touches.Retour;
import model.Sound;
import java.awt.*;
import java.awt.event.*;

public class ModeOriente extends JPanel {

    private JLabel title;
    private JButton oriente, nOriente, retourner;
    private JPanel boutons;
    private JLabel ligne = Abstract.getDecoDragon();

    // attribut for the resizing java components
    private ResizeListener resize;
    private int currentFrameWidth, currentFrameHeight;

    Action touche;

    public ModeOriente(View view) {

        this.setLayout(null);
        this.setBackground(Abstract.appColor);
        this.setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));

        // ---------------touches-----------------------
        Action echape, retourArr;

        echape = new Echape(view);
        this.getInputMap().put(KeyStroke.getKeyStroke("Q"), "echapeAction");
        this.getActionMap().put("echapeAction", echape);

        retourArr = new Retour(view, this);
        this.getInputMap().put(KeyStroke.getKeyStroke("R"), "retourArrAction");
        this.getActionMap().put("retourArrAction", retourArr);

        this.touche = new Touche(view);
        this.getInputMap().put(KeyStroke.getKeyStroke("UP"), "toucheAction");
        this.getActionMap().put("toucheAction", touche);

        title = new JLabel("Mode de graphe");
        title.setHorizontalAlignment(JLabel.CENTER);
        title.setFont(Abstract.titleFont1);
        title.setForeground(Abstract.titleColor);

        this.retourner = new JButton("");
        retourner.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Retour.retourArriere(view, ModeOriente.this);
            }
        });

        boutons = new JPanel();
        nOriente = Abstract.createbutton("Non oriente");
        nOriente.setHorizontalAlignment(JLabel.CENTER);
        nOriente.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
                Sound.btn();
                view.goToCreationGraphe(false);
            }

        });

        oriente = Abstract.createbutton("Oriente");
        oriente.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
                Sound.btn();
                view.goToCreationGraphe(true);
            }

        });

        setStyle();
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
                resetAllComponentFont();
            }
        });

    }

    private void setStyle() {
        retourner.setIcon(Abstract.iconRetour);
        retourner.setBackground(Abstract.appColor);
        retourner.setBorderPainted(false);
        retourner.setBounds(10, 10, Abstract.iconRetour.getIconWidth() + 10, Abstract.iconRetour.getIconHeight() + 10);
        this.retourner.setFocusable(false);

        title.setBounds(Abstract.WIDTH / 2 - 400, retourner.getY() + 60, 800, 100);
        this.ligne.setBounds(200, this.title.getY() + this.title.getHeight(), Abstract.WIDTH, 50);
        this.add(ligne);

        boutons.setBackground(Abstract.appColor);
        boutons.setBounds((Abstract.WIDTH / 2) - 300, ligne.getY() + ligne.getHeight() + 100, 600, 300);

    }

    private void addButtons() {
        boutons.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(0, 5, 20, 0);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridx = 0;
        c.gridy = 0;
        boutons.add(nOriente, c);
        c.gridy++;
        boutons.add(oriente, c);
    }

    private void addElements() {
        addButtons();
        this.add(retourner);
        this.add(title);
        this.add(boutons);
    }

    private void resetAllComponentFont() {

        for (int i = 0; i < this.getComponentCount(); i++) {
            this.getComponent(i).setFont(Abstract.changeSizeFontG(currentFrameWidth));
            // panel.getComponent(i).setPreferredSize(new Dimension(300,60));
        }
        ligne.setFont(Abstract.changeSizeFontFantasy(currentFrameWidth));
        title.setFont(Abstract.changeSizeTitleFont(currentFrameWidth));
    }

    private class Touche extends AbstractAction {
        View v;

        public Touche(View v) {
            this.v = v;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            System.out.println("uuuuppp");
        }

    }

}
