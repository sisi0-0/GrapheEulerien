package gui.panes;

//pas de mouse clicker interface
import gui.*;
import model.*;
import javax.swing.*;
import javax.swing.border.*;

import java.awt.*;
import java.awt.event.*;

public class Connexion extends JPanel {

    private JLabel userLabel = new JLabel("UserID :");
    private JLabel passwordLabel = new JLabel("Password:");
    private JTextField userTextField = new JTextField();
    private JPasswordField passwordField = new JPasswordField();
    private JButton loginButton = Abstract.createbutton("Enter");
    private JButton resetButton = Abstract.createbutton("RESET");
    private JButton inscriButton = Abstract.createbutton("Nouveau?");
    private JCheckBox showPassword = new JCheckBox("afficher");

    private JLabel ligne = Abstract.getDecoDragon();
    private Database database;
    private View view;

    private JPanel panel = new JPanel();
  
    private int currentFrameWidth,currentFrameHeight;
    private ResizeListener resize;

    public Connexion(View view, Database data) {

        this.view = view;
        this.database = data;
        this.currentFrameHeight=Abstract.HEIGHT;
        this.currentFrameWidth=Abstract.WIDTH;

        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.out.println(userTextField.getText());
                String password = "";
                for (char i : passwordField.getPassword()) {
                    password += i;
                }
                System.out.println(password);
                try {
                    login(userTextField.getText(), password);
                } catch (FontFormatException e1) {
                    e1.printStackTrace();
                }
                Sound.btn();
            }
        });

        inscriButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Sound.btn();
                view.goToInscription();
            }
        });
        this.setLayout(null);
        this.setPreferredSize(new Dimension(Abstract.WIDTH, Abstract.HEIGHT));
        panel.setBounds(100, 60, 800, 700);
        this.add(panel);

        this.setBackground(Abstract.appColor);
        panel.setLayout(new GridBagLayout());
        panel.setBackground(Abstract.appColor);
        panel.setBorder(new TitledBorder(
                new EtchedBorder(EtchedBorder.RAISED, Color.black, Color.white), "Connexion",
                TitledBorder.LEADING, TitledBorder.TOP, Abstract.titleFont1, Abstract.titleColor));

        addComponentsToContainer();
        this.setStyle();
        
        resize=new ResizeListener(this);


        // resize automatic java component after frame is resized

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

    public void addComponentsToContainer() {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 2;
        panel.add(ligne, c);
        c.insets = new Insets(10, 10, 15, 10);
        c.gridwidth = 1;
        c.gridy++;
        c.fill=GridBagConstraints.BOTH;
        panel.add(userLabel, c);

        c.gridx = 1;
        c.fill=GridBagConstraints.BOTH;
        panel.add(userTextField, c);

        c.gridx = 0;
        c.gridy++;
        panel.add(passwordLabel, c);
        c.fill=GridBagConstraints.BOTH;
        c.gridx = 1;
        panel.add(passwordField, c);

        c.gridx = 1;
        c.gridy++;
        c.fill=GridBagConstraints.BOTH;
        panel.add(showPassword, c);

        c.gridx = 0;
        c.gridy++;
        panel.add(inscriButton, c);

        c.gridx++;
        panel.add(resetButton, c);

        c.gridx = 0;
        c.gridy++;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridwidth = 2;
        panel.add(loginButton, c);

    }

    public void setStyle() {
        for (int i = 1; i < panel.getComponentCount() - 3; i++) {
            Component tmp=panel.getComponent(i);
            tmp.setFont(Abstract.textFontG);
            tmp.setForeground(Abstract.textColor);
            tmp.setBackground(Abstract.appColor);
            tmp.setPreferredSize(new Dimension(350, 60));
        
            
        }
        repaint();

    }

    public void setMessageErreur(String msg) {
        JOptionPane.showMessageDialog(view, msg, "ERREUR", JOptionPane.ERROR_MESSAGE);
    }

    public void login(String userID, String password) throws FontFormatException {
        String msg = database.Login(userID, password);
        if (msg.length() == 0) {
            view.goToMenu();
        } else {
            reset();
            setMessageErreur(msg);
        }
    }

    public void reset() {
        userTextField.setText("");
        passwordField.setText("");
    }
    
  /*  public void  ResizeComponent(){
        int sizeWidth=(int)Math.round(currentFrameWidth*0.35);
        int sizeHeight=(int)Math.round(currentFrameHeight*0.055);
        for (int i = 1; i < panel.getComponentCount(); i++) {
            Component tmp=panel.getComponent(i);
            tmp.setFont(Abstract.changeSizeFontG(currentFrameWidth));
            tmp.setPreferredSize(new Dimension(sizeWidth,sizeHeight));
        }
        this.setPreferredSize(new Dimension(currentFrameWidth,currentFrameHeight));
        if(panel.getBorder()!=null) {
        	panel.setBorder(new TitledBorder(
                    new EtchedBorder(EtchedBorder.RAISED, Color.black, Color.white), "Connexion",
                    TitledBorder.LEADING, TitledBorder.TOP, Abstract.changeSizeTitleFont(currentFrameWidth), Abstract.titleColor));
        }
        
        repaint();
    }*/
    public void resetAllComponentFont(){
    	panel.setBorder(new TitledBorder(
                new EtchedBorder(EtchedBorder.RAISED, Color.black, Color.white), "Connexion",
                TitledBorder.LEADING, TitledBorder.TOP, Abstract.changeSizeTitleFont(currentFrameWidth), Abstract.titleColor));
    	for (int i = 0; i < panel.getComponentCount(); i++) {
            Component tmp=panel.getComponent(i);
            tmp.setFont(Abstract.changeSizeFontG(currentFrameWidth));
        }
    	ligne.setFont(Abstract.changeSizeFontFantasy(currentFrameWidth));
    	
    }

}
