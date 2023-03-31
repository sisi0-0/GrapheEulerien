package gui.panes;

import javax.swing.*;
import gui.Abstract;
import gui.GrapheG;
import gui.View;
import model.Court;
import model.Database;

import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class JeuPane extends JPanel {
    GrapheG grapheTmp;
    private JPanel navBar;
    private JPanel bottomBar;
    private Court court;
    private JLabel nomP, pointP;
    private JButton abandon, annuler, indice, recommencer;
    
 // attribut for the resizing java components 
    private ResizeListener resize;
    private int currentFrameWidth,currentFrameHeight;
    
    

    public JeuPane(View view, int nbplayer, int nbSommets, boolean oriente, Database data) {

        this.court = new Court(nbplayer, nbSommets, oriente, data); // init court

        // ----------------------Container pane------------------
        this.setLayout(null);
        this.setBackground(Color.RED);

        // -----------------navbar ---------------------

        nomP = new JLabel(court.getPlayerI(0).getNom());// data.getUserInfo().get("pseudo")
        nomP.setFont(Abstract.textFontpix);
        nomP.setForeground(Abstract.textColor);

        pointP = new JLabel(data.getUserInfo().get("nbr_indice"));// Integer.toString(court.getPlayerI(0).getScore())
        pointP.setFont(Abstract.textFont2);
        pointP.setForeground(Abstract.textColor);// new Color(245, 237, 206)

        // ------------------------bottomPart -------------------------

        annuler = Abstract.createbuttonJeu2("src/main/resources/annuler.png");
        annuler.addActionListener(e -> {
            System.out.println("annuler");
            court.annuler();
            repaint();
        });

        recommencer = Abstract.createbuttonJeu2("src/main/resources/recommencer.png");
        recommencer.addActionListener(e -> {
            System.out.println("recommencer");
            court.recommencer();
            repaint();
        });
        indice = Abstract.createbuttonJeu2("src/main/resources/indice.png");

        // ------------ panel GRAPHE------------

        indice.addActionListener(e -> {
            System.out.println("indice");
            if (court.indice()) {
                // this.pointP.setText(Integer.toString(court.getPlayerI(0).getScore()));
                grapheTmp.afficheindice();
                repaint();
            } else {
                JOptionPane.showMessageDialog(null, "Vos points sont insuffisants");
            }
        });
        abandon = Abstract.createbuttonJeu2("src/main/resources/exit.png");
        abandon.addActionListener(e -> {
            System.out.println("abandon");
            view.goToMenu();
            grapheTmp.stopTimer();
        });

        addElementsNav();

        bottomBar = new JPanel();
        addElementsbottom();

        grapheTmp = new GrapheG(Abstract.WIDTH, Abstract.HEIGHT - navBar.getHeight() - bottomBar.getHeight(), court);

        addElements();
        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize(); // pour mettre au centre de l'ecrant
        this.setLocation(dim.width / 2 - this.getSize().width / 2,
                dim.height / 2 - this.getSize().height / 2 - 50);
        
        
        
        
     // To resize all component after JFrame resized
        this.currentFrameHeight=Abstract.HEIGHT;
        this.currentFrameWidth=Abstract.WIDTH;
        resize=new ResizeListener(this);

        addComponentListener(new ComponentAdapter(){
            public void componentResized(ComponentEvent e){
              currentFrameWidth=e.getComponent().getWidth();
              currentFrameHeight=e.getComponent().getHeight();
             // System.out.println(e.getComponent());
              resize.setCurrentH(currentFrameHeight);
              resize.setCurrentW(currentFrameWidth);
              resize.ResizeAllComponent();
              resetAllComponentFont();
              

            }
          });

    }

    @Override
    public void paint(Graphics arg0) {
        // this.nomP.setText(court.getPlayerI(0).getNom());
        this.pointP.setText(Integer.toString(court.getPlayerI(0).getScore()));
        super.paint(arg0);
    }

    private void addElements() {
        this.setLayout(null);
        this.add(navBar);
        this.add(grapheTmp);
        this.addMouseListener(grapheTmp);
        this.addMouseMotionListener(grapheTmp);
        this.add(bottomBar);
    }

    private void addElementsNav() {
        navBar = new JPanel();
        navBar.setBackground(Abstract.appColor);
        this.navBar.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(0, 100, 0, 100);
        c.gridx = 0;
        c.gridy = 0;
        this.navBar.add(nomP, c);
        c.gridx++;
        this.navBar.add(pointP, c);
        JLabel deco = new JLabel("999");
        deco.setForeground(Abstract.textColor);
        deco.setFont(Abstract.textFontFantasy);
        // c.gridx++;
        c.insets = new Insets(0, 160, 0, 0);
        this.navBar.add(deco, c);
        this.navBar.setBounds(0, 0, Abstract.WIDTH, 80);
    }

    private void addElementsbottom() {
        bottomBar.setBackground(Abstract.appColor);
        this.bottomBar.setBounds(0, Abstract.HEIGHT - 120, Abstract.WIDTH, 120);
        this.bottomBar.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(-40, 40, 0, 40);
        c.gridx = 0;
        c.gridy = 0;
        this.bottomBar.add(abandon, c);
        c.gridx++;
        this.bottomBar.add(annuler, c);
        c.gridx++;
        this.bottomBar.add(recommencer, c);
        c.gridx++;
        this.bottomBar.add(indice, c);

    }

    private void resetAllComponentFont() {
    	nomP.setFont(Abstract.changeSizeFontPix(currentFrameWidth));
    	pointP.setFont(Abstract.changeSizeTextFont2(currentFrameWidth));
    }

}
