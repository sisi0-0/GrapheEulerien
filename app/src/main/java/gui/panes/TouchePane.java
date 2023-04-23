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

    private JLabel title, enterLabel, retourLabel, echapLabel, annulerLabel, indiceLabel, preclLabel, sauvLabel,
            nvUserLabel;
    private JButton retourner;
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

        title = Abstract.titreJlabel("Les touches", Abstract.titleSize);
        // title = new JLabel("Les touches ");
        // title.setHorizontalAlignment(JLabel.CENTER);
        // title.setFont(Abstract.titleFont1);
        // title.setForeground(Abstract.titleColor);

        // ---------------touches-----------------------

        this.echape = new Echape(view);
        this.getInputMap().put(KeyStroke.getKeyStroke(view.touche.toucheTakan[2]), "echapeAction");
        this.getActionMap().put("echapeAction", echape);

        this.retourArr = new Retour(view, this);
        this.getInputMap().put(KeyStroke.getKeyStroke(view.touche.toucheTakan[1]), "retourArrAction");
        this.getActionMap().put("retourArrAction", retourArr);

        enterLabel = Abstract.gameJlabel("Touche pour Entrer : " + view.touche.toucheTakan[0], 30);
        retourLabel = Abstract.gameJlabel("Touche pour retour : " + view.touche.toucheTakan[1], 30);
        echapLabel = Abstract.gameJlabel("Touche pour echap : " + view.touche.toucheTakan[2], 30);
        indiceLabel = Abstract.gameJlabel("Touche pour indice : " + view.touche.toucheTakan[3], 30);
        annulerLabel = Abstract.gameJlabel("Touche pour annuler : " + view.touche.toucheTakan[4], 30);
        preclLabel = Abstract.gameJlabel("Touche pour precedant : " + view.touche.toucheTakan[5], 30);
        sauvLabel = Abstract.gameJlabel("Touche pour sauv : " + view.touche.toucheTakan[6], 30);
        nvUserLabel = Abstract.gameJlabel("Touche pour User : " + view.touche.toucheTakan[7], 30);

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

        // resize = new ResizeListener(this);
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

    }

    private void addElements() {

        retourner.setBounds(10, 10, Abstract.iconRetour.getIconWidth() + 10, Abstract.iconRetour.getIconHeight() + 10);
        this.retourner.setFocusable(false);
        this.add(retourner);

        title.setBounds((Abstract.WIDTH - title.getPreferredSize().width) / 2,
                retourner.getY() + 40,
                title.getPreferredSize().width + 20, title.getPreferredSize().height + 20);
        this.add(title);
        this.ligne.setBounds((Abstract.WIDTH - ligne.getPreferredSize().width - 10) / 2,
                this.title.getY() + this.title.getPreferredSize().height, Abstract.WIDTH, 100);
        this.add(ligne);

        this.enterLabel.setBounds(150, ligne.getY() + ligne.getHeight() + 20,
                enterLabel.getPreferredSize().width + 20,
                enterLabel.getPreferredSize().height);
        this.add(enterLabel);

        this.retourLabel.setBounds(150, enterLabel.getY() + enterLabel.getPreferredSize().height + 20,
                retourLabel.getPreferredSize().width + 20,
                retourLabel.getPreferredSize().height);
        this.add(retourLabel);

        this.echapLabel.setBounds(150, retourLabel.getY() + retourLabel.getPreferredSize().height + 20,
                echapLabel.getPreferredSize().width + 20,
                echapLabel.getPreferredSize().height);
        this.add(echapLabel);

        this.indiceLabel.setBounds(150, echapLabel.getY() + enterLabel.getPreferredSize().height + 20,
                indiceLabel.getPreferredSize().width + 20,
                indiceLabel.getPreferredSize().height);
        this.add(indiceLabel);

        this.annulerLabel.setBounds(150, indiceLabel.getY() + enterLabel.getPreferredSize().height + 20,
                annulerLabel.getPreferredSize().width + 20,
                annulerLabel.getPreferredSize().height);
        this.add(annulerLabel);

        this.preclLabel.setBounds(150, annulerLabel.getY() + enterLabel.getPreferredSize().height + 20,
                preclLabel.getPreferredSize().width + 20,
                preclLabel.getPreferredSize().height);
        this.add(preclLabel);

        this.sauvLabel.setBounds(150, preclLabel.getY() + enterLabel.getPreferredSize().height + 20,
                sauvLabel.getPreferredSize().width + 20,
                sauvLabel.getPreferredSize().height);
        this.add(sauvLabel);

        this.nvUserLabel.setBounds(150, sauvLabel.getY() + enterLabel.getPreferredSize().height + 20,
                nvUserLabel.getPreferredSize().width + 20,
                nvUserLabel.getPreferredSize().height);
        this.add(nvUserLabel);

        for (int i = 0; i < 8; i++) {
            JLabel label = (JLabel) this.getComponent(i + 3);
            JButton b = Abstract.createbutton("Changer", 200, label.getPreferredSize().height, Abstract.textSize);
            int j = i;
            b.setBounds(label.getX() + label.getPreferredSize().width + 50, label.getY(), b.getPreferredSize().width,
                    b.getPreferredSize().height);
            b.addActionListener(e -> {
                System.out.println("bnt " + label.getText());
                view.touche.changerTouche(j);
                label.repaint();
                TouchePane.this.repaint();
            });
            this.add(b);

        }

    }

    public void resetAllComponentFont() {
        title.setFont(Abstract.changeSizeTitleFont(currentFrameWidth));
        sonBtn.setFont(Abstract.changeSizeFontG(currentFrameWidth));
        ligne.setFont(Abstract.changeSizeFontFantasy(currentFrameWidth));
        repaint();
    }

    private void setMessageErreur(String msg) {
        JOptionPane.showMessageDialog(view, msg, "ERREUR", JOptionPane.ERROR_MESSAGE);
    }

}
