package gui.panes;

import javax.swing.*;

import gui.*;
import model.Database;
import model.Sound;

import java.awt.*;
import java.awt.event.*;

public class ModeJeu extends JPanel {

    private JLabel title;
    private JButton normal, trouveChemin, retourner, hamilton;
    private JPanel boutons;
    private JLabel ligne = Abstract.getDecoDragon();
    private Database database;

    // attribut for the resizing java components
    private ResizeListener resize;
    private int currentFrameWidth, currentFrameHeight;

    Action echape;

    public ModeJeu(View view, Database data) {

        this.database = data;
        this.setLayout(null);
        this.setBackground(Abstract.appColor);
        this.setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));

        // this.echape = new Echape(view);
        // this.getInputMap().put(KeyStroke.getKeyStroke("ESCAPE"), "echapeAction");
        // this.getActionMap().put("echapeAction", echape);

        title = new JLabel("Mode");
        title.setHorizontalAlignment(JLabel.CENTER);
        title.setFont(Abstract.titleFont1);
        title.setForeground(Abstract.titleColor);

        this.retourner = new JButton("");
        retourner.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Sound.btn();
                view.goToMenu();
            }
        });

        boutons = new JPanel();
        boutons.setBackground(Abstract.appColor);
        boutons.setLayout(new GridBagLayout());

        normal = Abstract.createbutton("Normal");
        normal.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
                Sound.btn();
                view.goToGame();
            }

        });

        trouveChemin = Abstract.createbutton("trouve chemin");
        trouveChemin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
                // Sound.btn();
                view.gotoTrouveChemin();
            }

        });

        hamilton = Abstract.createbutton("hamiltonien");
        hamilton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
                // Sound.btn();
                view.goToHamilton();
            }

        });

        setStyle();
        addElements();

        // To resize all component after JFrame resized
        this.currentFrameHeight = Abstract.HEIGHT;
        this.currentFrameWidth = Abstract.WIDTH;
        resize=new ResizeListener(this);

        addComponentListener(new ComponentAdapter(){
          public void componentResized(ComponentEvent e){
            currentFrameWidth=e.getComponent().getWidth();
            currentFrameHeight=e.getComponent().getHeight();
            System.out.println(e.getComponent());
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
        this.ligne.setBounds(200, this.title.getY() + this.title.getHeight()+50, Abstract.WIDTH, 50);
        this.add(ligne);

        boutons.setBackground(Abstract.appColor);
        boutons.setBounds((Abstract.WIDTH / 2) - 200, ligne.getY() + ligne.getHeight() + 40, 400, 400);

    }

    private void addButtons() {
        boutons.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(0, 100, 20, 100);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridx = 0;
        c.gridy = 0;
        boutons.add(normal, c);
        c.gridy++;
        boutons.add(trouveChemin, c);
        c.gridy++;
        boutons.add(hamilton, c);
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
            if(this.getComponent(i).getClass() == JPanel.class){
                resetComponentFont((JPanel)this.getComponent(i));
            }
            // panel.getComponent(i).setPreferredSize(new Dimension(300,60));
        }
        
        ligne.setFont(Abstract.changeSizeFontFantasy(currentFrameWidth));
        title.setFont(Abstract.changeSizeTitleFont(currentFrameWidth));
    }
    private void resetComponentFont(JPanel j){
        for (int i = 0; i < j.getComponentCount(); i++) {
            j.getComponent(i).setFont(Abstract.changeSizeFontG(currentFrameWidth));
        }

    }

}
