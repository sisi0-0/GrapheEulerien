package gui.panes;

import javax.swing.*;

import gui.*;
import gui.panes.Actions.Echape;
import gui.panes.Actions.Retour;
import model.Database;
import model.Sound;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.HashMap;

public class TouchePane extends JPanel {

    private JLabel title, enterLabel, retourLabel, echapLabel, annulerLabel, indiceLabel, preclLabel, sauvLabel;
    private JButton changer, retourner;
    JLabel ligne = Abstract.getDecoDragon();
    Database database;
    private JButton sonBtn;

    HashMap<Component, ArrayList<Double>> scales = new HashMap<Component, ArrayList<Double>>();

    private int currentFrameWidth, currentFrameHeight;
    private ResizeListener resize;
    private View view;

    Action echape, retourArr;

    public TouchePane(View view) {

        this.view = view;

        title = Abstract.titreJlabel("Les touches", Abstract.textSize);

        // ---------------touches-----------------------

        this.echape = new Echape(view);
        this.getInputMap().put(KeyStroke.getKeyStroke("Q"), "echapeAction");
        this.getActionMap().put("echapeAction", echape);

        this.retourArr = new Retour(view, this);
        this.getInputMap().put(KeyStroke.getKeyStroke("R"), "retourArrAction");
        this.getActionMap().put("retourArrAction", retourArr);

        enterLabel = Abstract.gameJlabel("Touche pour Entrer : " + Touches.entrer, 10);
        retourLabel = Abstract.gameJlabel("Touche pour retour : " + Touches.retour, 10);
        echapLabel = Abstract.gameJlabel("Touche pour echap : " + Touches.echape, 10);
        annulerLabel = Abstract.gameJlabel("Touche pour annuler : " + Touches.annuler, 10);
        indiceLabel = Abstract.gameJlabel("Touche pour indice : " + Touches.indice, 10);
        preclLabel = Abstract.gameJlabel("Touche pour precedant : " + Touches.prec, 10);
        sauvLabel = Abstract.gameJlabel("Touche pour sauv : " + Touches.sauv, 10);

        changer = Abstract.createbutton("JOUER", Abstract.bntWidth, Abstract.btnheight);

        this.retourner = new JButton("");
        retourner.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Retour.retourArriere(view, TouchePane.this);
            }
        });

        setStyle();
        addElements();
        currentFrameHeight = 800;
        currentFrameWidth = 1000;

        resize = new ResizeListener(this);
        // this.updateScalesForAllComponent();
        // change the size of currentScreenSize Value to resize all java components

        // addComponentListener(new ComponentAdapter() {
        // public void componentResized(ComponentEvent e) {
        // currentFrameWidth = e.getComponent().getWidth();
        // currentFrameHeight = e.getComponent().getHeight();
        // // System.out.println(e.getComponent());
        // resize.setCurrentH(currentFrameHeight);
        // resize.setCurrentW(currentFrameWidth);
        // resize.ResizeAllComponent();
        //
        // resetAllComponentFont();
        //
        // }
        // });

    }

    private void setStyle() {
        this.setLayout(null);
        this.setBackground(Abstract.appColor);
        this.setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));

        retourner.setIcon(Abstract.iconRetour);
        retourner.setBackground(Abstract.appColor);
        retourner.setBorderPainted(false);

        // title.setHorizontalAlignment(JLabel.CENTER);
        // title.setFont(Abstract.titleFont1);
        // title.setForeground(Abstract.titleColor);

    }

    private void addElements() {

        retourner.setBounds(10, 10, Abstract.iconRetour.getIconWidth() + 10, Abstract.iconRetour.getIconHeight() + 10);
        this.retourner.setFocusable(false);

        title.setBounds((Abstract.WIDTH - title.getPreferredSize().width) / 2, retourner.getY() + 60, 800, 100);
        this.add(title);

        this.ligne.setBounds(200, this.title.getY() + this.title.getHeight() + 25, Abstract.WIDTH, 100);
        this.add(ligne);

        this.enterLabel.setBounds(50, ligne.getX() + ligne.getHeight() + 100, enterLabel.getPreferredSize().width + 20,
                enterLabel.getPreferredSize().height);
        this.add(enterLabel);

        this.retourLabel.setBounds(50, enterLabel.getX() + 30,
                retourLabel.getPreferredSize().width + 20,
                retourLabel.getPreferredSize().height);
        this.add(retourLabel);

        this.echapLabel.setBounds(50, retourLabel.getX() + 30,
                echapLabel.getPreferredSize().width + 20,
                echapLabel.getPreferredSize().height);
        this.add(echapLabel);

        this.indiceLabel.setBounds(50, echapLabel.getX() + 30,
                indiceLabel.getPreferredSize().width + 20,
                indiceLabel.getPreferredSize().height);
        this.add(indiceLabel);

        this.annulerLabel.setBounds(50, indiceLabel.getX() + 30,
                annulerLabel.getPreferredSize().width + 20,
                annulerLabel.getPreferredSize().height);
        this.add(annulerLabel);

        this.preclLabel.setBounds(50, annulerLabel.getX() + 30,
                preclLabel.getPreferredSize().width + 20,
                preclLabel.getPreferredSize().height);
        this.add(preclLabel);

        this.sauvLabel.setBounds(50, preclLabel.getX() + 30,
                sauvLabel.getPreferredSize().width + 20,
                sauvLabel.getPreferredSize().height);
        this.add(sauvLabel);

    }

    public void resetAllComponentFont() {
        title.setFont(Abstract.changeSizeTitleFont(currentFrameWidth));
        sonBtn.setFont(Abstract.changeSizeFontG(currentFrameWidth));
        ligne.setFont(Abstract.changeSizeFontFantasy(currentFrameWidth));
        changer.setFont(Abstract.changeSizeFontG(currentFrameWidth));
        repaint();
    }

    private void setMessageErreur(String msg) {
        JOptionPane.showMessageDialog(view, msg, "ERREUR", JOptionPane.ERROR_MESSAGE);
    }

}
