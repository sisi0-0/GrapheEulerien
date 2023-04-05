package gui.panes;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;

import gui.*;
import gui.panes.ResizeListener;
import model.Database;
import model.Sound;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.HashMap;

public class MenuPane extends JPanel {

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

  public MenuPane(View view, Database data) {

    this.database = data;
    this.setLayout(null);
    this.setBackground(Abstract.appColor);
    this.setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));

    this.panel.setFocusable(true);
    this.panel.requestFocusInWindow();

    this.panel.addKeyListener(new KeyListener() {

      public void keyPressed(KeyEvent e) {
        System.out.println("mpppppod");
        System.out.println(e.getKeyChar());
        if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
          panel.setFocusable(false);
          panel.setRequestFocusEnabled(false);
          view.goToConnection();
        }

      }

      public void keyReleased(KeyEvent e) {
      }

      @Override
      public void keyTyped(KeyEvent e) {
      }
    });

    title = new JLabel("MENU ");
    title.setHorizontalAlignment(JLabel.CENTER);
    title.setFont(Abstract.titleFont1);
    title.setForeground(Abstract.titleColor);

    buttons = new JPanel();
    buttons.setBackground(Abstract.appColor);
    buttons.setLayout(new GridBagLayout());

    play = Abstract.createbutton("JOUER");
    play.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent arg0) {
        Sound.btn();
        view.goToGMode();
      }

    });

    settings = Abstract.createbutton("Parametres");
    settings.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent arg0) {
        Sound.btn();
        view.gotoParametrePane();
      }

    });

    editGraphe = Abstract.createbutton("EDITER GRAPHE");
    editGraphe.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent arg0) {
        Sound.btn();
        view.goToEditGraphe();
      }

    });

    exit = Abstract.createbutton("Quitter");
    exit.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent arg0) {
        Sound.btn();
        view.goToConnection();
      }

    });
    this.sonBtn = new JButton();
    addButtons();
    addElements();
    currentFrameHeight = 800;
    currentFrameWidth = 1000;

    // resize=new ResizeListener(this);
    // this.updateScalesForAllComponent();
    // change the size of currentScreenSize Value to resize all java components

    // addComponentListener(new ComponentAdapter(){
    // public void componentResized(ComponentEvent e){
    // currentFrameWidth=e.getComponent().getWidth();
    // currentFrameHeight=e.getComponent().getHeight();
    // // System.out.println(e.getComponent());
    // resize.setCurrentH(currentFrameHeight);
    // resize.setCurrentW(currentFrameWidth);
    // resize.ResizeAllComponent();
    //
    // // ResizeComponent(sonBtn, true,
    // Abstract.changeSizeFontG(currentFrameWidth));
    // resetAllComponentFont();
    //
    // }
    // });

  }

  private void addElements() {
    this.panel.setBounds(0, 0, Abstract.WIDTH, Abstract.HEIGHT);
    this.panel.setLayout(null);
    this.panel.setBackground(Abstract.appColor);
    this.sonBtn.setBackground(Abstract.appColor);
    this.sonBtn.setIcon(Abstract.iconSoundOff);

    this.sonBtn.setBounds(Abstract.WIDTH - 60, 10, Abstract.iconSoundOn.getIconWidth() + 10,
        Abstract.iconSoundOn.getIconHeight() + 10);
    this.sonBtn.setFocusable(false);
    sonBtn.addMouseListener(new MouseAdapter() {
      public void mouseClicked(MouseEvent evt) {
        View.soundBool = !View.soundBool;
        if (!View.soundBool) {
          sonBtn.setIcon(Abstract.iconSoundOff);
        } else {
          sonBtn.setIcon(Abstract.iconSoundOn);

        }
        resize.ResizeComponent(sonBtn, true);
      }
    });
    this.sonBtn.setBorderPainted(false);
    this.panel.add(sonBtn);

    title.setBounds(Abstract.WIDTH / 2 - 200, sonBtn.getY() + 60, 400, 100);
    this.panel.add(title);

    this.ligne.setBounds(200, this.title.getY() + this.title.getHeight(), Abstract.WIDTH, 50);
    this.panel.add(ligne);

    this.buttons.setBounds((Abstract.WIDTH / 2) - 200, ligne.getY() + ligne.getHeight() + 40, 400, 400);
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

  /*
   * public void ResizeAllComponent(){
   * ResizeComponent(title, true,
   * Abstract.changeSizeTitleFont(currentFrameWidth));
   * ResizeComponent(buttons, true, Abstract.changeSizeFontG(currentFrameWidth));
   * ResizeComponent(sonBtn, true, Abstract.changeSizeFontG(currentFrameWidth));
   * ResizeComponent(ligne, true, Abstract.changeSizeFontG(currentFrameWidth));
   * 
   * 
   * ResizeComponent(play, false, Abstract.changeSizeFontG(currentFrameWidth));
   * ResizeComponent(exit, false, Abstract.changeSizeFontG(currentFrameWidth));
   * ResizeComponent(settings, false,
   * Abstract.changeSizeFontG(currentFrameWidth));
   * ResizeComponent(editGraphe, false,
   * Abstract.changeSizeFontG(currentFrameWidth));
   * repaint();
   * 
   * }
   * 
   * 
   * 
   * public void ResizeComponent(Component tmp,boolean absoluteLayout,Font
   * newFont){
   * tmp.setFont(newFont);
   * ArrayList<Double>l=scales.get(tmp);
   * int width=sizeWidth(l.get(0));
   * int height=sizeHeight(l.get(1));
   * if(absoluteLayout){
   * int x=sizeWidth(l.get(2));
   * int y=sizeHeight(l.get(3));
   * tmp.setBounds(x,y,width,height);
   * 
   * }else{
   * tmp.setPreferredSize(new Dimension(width,height));
   * }
   * 
   * 
   * 
   * 
   * repaint();
   * }
   * 
   * private void updateScalesForAllComponent(){
   * updatescales(title, true);
   * updatescales(sonBtn, true);
   * updatescales(ligne, true);
   * updatescales(buttons, true);
   * 
   * updatescales(play, false);
   * updatescales(settings, false);
   * updatescales(exit, false);
   * updatescales(editGraphe, false);
   * }
   * 
   * private void updatescales(Component tmp,boolean absoluteLayout){
   * ArrayList<Double>l=new ArrayList<>();
   * System.out.println(tmp);
   * 
   * if(absoluteLayout){
   * l.add(scaleX((int)tmp.getBounds().getWidth()));
   * l.add(scaleY((int)tmp.getBounds().getHeight()));
   * l.add(scaleX((int)tmp.getBounds().getX()));
   * l.add(scaleY((int)tmp.getBounds().getY()));
   * }else{
   * l.add(scaleX((int)tmp.getPreferredSize().getWidth()));
   * l.add(scaleY((int)tmp.getPreferredSize().getHeight()));
   * 
   * }
   * scales.put(tmp, l);
   * 
   * }
   * public double scaleX(int x){
   * System.out.println(x);
   * double scal=((double)x) / ((double)currentFrameWidth);
   * System.out.println("scaleX:"+scal);
   * return scal;
   * 
   * }
   * public double scaleY(int y){
   * System.out.println(y);
   * double scal=((double)y) / ((double)currentFrameHeight);
   * System.out.println("scaleY:"+scal);
   * return scal;
   * }
   * 
   * public int sizeWidth(double scaleX){
   * System.out.println("currenW:"+currentFrameWidth+" scaleX"+scaleX);
   * int tmp=(int)Math.round(currentFrameWidth*scaleX);
   * return tmp;
   * 
   * }
   * public int sizeHeight(double scaleY){
   * int tmp=(int)Math.round(currentFrameHeight*scaleY);
   * return tmp;
   * 
   * }
   * 
   * 
   * public void afficheScales() {
   * 
   * for(Component tmp: scales.keySet()) {
   * System.out.print(tmp);
   * for(Double arrytmp : scales.get(tmp)) {
   * System.out.print(" "+arrytmp);
   * }
   * System.out.println();
   * }
   * 
   * }
   * 
   * 
   */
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

}
