package gui.panes;

import javax.swing.*;

import gui.*;
import gui.panes.Touches.Echape;
import gui.panes.Touches.Retour;
import model.Database;
import model.Sound;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.HashMap;

public class TouchePane extends JPanel {

    private JLabel title;
    private JButton play, settings, exit, editGraphe;
    private JPanel buttons;
    JLabel ligne = Abstract.getDecoDragon();
    Database database;
    private JButton sonBtn;
    JPanel panel = new JPanel();

    HashMap<Component, ArrayList<Double>> scales = new HashMap<Component, ArrayList<Double>>();

    private int currentFrameWidth, currentFrameHeight;
    private ResizeListener resize;
    private View view;

    Action echape, retourArr;

    public TouchePane(View view, Database data) {

        this.view = view;
        this.database = data;

        title = Abstract.titreJlabel("MENU", Abstract.textSize);

        // ---------------touches-----------------------

        this.echape = new Echape(view);
        this.getInputMap().put(KeyStroke.getKeyStroke("Q"), "echapeAction");
        this.getActionMap().put("echapeAction", echape);

        this.retourArr = new Retour(view, this);
        this.getInputMap().put(KeyStroke.getKeyStroke("R"), "retourArrAction");
        this.getActionMap().put("retourArrAction", retourArr);

        buttons = new JPanel();

        play = Abstract.createbutton("JOUER", Abstract.bntWidth, Abstract.btnheight);
        play.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {

            }

        });

        settings = Abstract.createbutton("Parametres", Abstract.bntWidth, Abstract.btnheight);
        settings.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
            }

        });

        editGraphe = Abstract.createbutton("GRAPHE", Abstract.bntWidth, Abstract.btnheight);
        editGraphe.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {

                if (database.getUserInfo().get("id").equals("1")) {
                    Sound.btn();

                } else {
                    Sound.warning();
                    setMessageErreur("Access denied. Admin only");

                }

            }

        });

        exit = Abstract.createbutton("Quitter", Abstract.bntWidth, Abstract.btnheight);
        exit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
                Retour.retourArriere(view, TouchePane.this);
            }

        });
        this.sonBtn = new JButton();

        setStyle();
        addButtons();
        addElements();
        currentFrameHeight = 800;
        currentFrameWidth = 1000;

        resize = new ResizeListener(this);
        // this.updateScalesForAllComponent();
        // change the size of currentScreenSize Value to resize all java components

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
        this.setLayout(null);
        this.setBackground(Abstract.appColor);
        this.setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));

        this.panel.setLayout(null);
        this.panel.setBackground(Abstract.appColor);
        setIconSound();
        this.sonBtn.setBackground(Abstract.appColor);
        this.sonBtn.setBorderPainted(false);
        sonBtn.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) {
                Sound.soundOff = !Sound.soundOff;
                if (Sound.soundOff) {
                    Sound.stopMusic();
                } else {
                    Sound.playMusic();

                }
                setIconSound();
                resize.ResizeComponent(sonBtn, true);
            }
        });

        // title.setHorizontalAlignment(JLabel.CENTER);
        // title.setFont(Abstract.titleFont1);
        // title.setForeground(Abstract.titleColor);

        buttons.setBackground(Abstract.appColor);
        buttons.setLayout(new GridBagLayout());
    }

    private void setIconSound() {
        if (Sound.soundOff) {
            sonBtn.setIcon(Abstract.iconSoundOff);
            // Sound.stopMusic();
        } else {
            sonBtn.setIcon(Abstract.iconSoundOn);
            // Sound.playMusic();
        }
    }

    private void addElements() {
        this.panel.setBounds(0, 0, Abstract.WIDTH, Abstract.HEIGHT);

        this.sonBtn.setBounds(Abstract.WIDTH - 60, 10, Abstract.iconSoundOn.getIconWidth() + 10,
                Abstract.iconSoundOn.getIconHeight() + 10);
        this.sonBtn.setFocusable(false);

        this.panel.add(sonBtn);

        title.setBounds(Abstract.WIDTH / 2 - 200, sonBtn.getY() + 60, 400, 100);
        this.panel.add(title);

        this.ligne.setBounds(200, this.title.getY() + this.title.getHeight() + 25, Abstract.WIDTH, 100);
        this.panel.add(ligne);

        this.buttons.setBounds((Abstract.WIDTH / 2) - 250, ligne.getY() + ligne.getHeight() - 100, 500, 700);
        this.panel.add(buttons);

        this.add(panel);
    }

    private void addButtons() {
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(0, 100, 20, 100);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridx = 0;
        c.gridy = 0;
        buttons.add(play, c);
        c.gridy++;
        buttons.add(settings, c);
        c.gridy++;
        buttons.add(editGraphe, c);
        c.gridy++;
        buttons.add(exit, c);
    }

    public void resetAllComponentFont() {
        title.setFont(Abstract.changeSizeTitleFont(currentFrameWidth));
        buttons.setFont(Abstract.changeSizeFontG(currentFrameWidth));
        sonBtn.setFont(Abstract.changeSizeFontG(currentFrameWidth));
        ligne.setFont(Abstract.changeSizeFontFantasy(currentFrameWidth));
        play.setFont(Abstract.changeSizeFontG(currentFrameWidth));
        exit.setFont(Abstract.changeSizeFontG(currentFrameWidth));
        settings.setFont(Abstract.changeSizeFontG(currentFrameWidth));
        editGraphe.setFont(Abstract.changeSizeFontG(currentFrameWidth));
        repaint();
    }

    private void setMessageErreur(String msg) {
        JOptionPane.showMessageDialog(view, msg, "ERREUR", JOptionPane.ERROR_MESSAGE);
    }

}
