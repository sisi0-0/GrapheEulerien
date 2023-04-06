package gui.panes;

//pas de mouse clicker interface
import gui.*;
import model.*;

import javax.swing.*;
import javax.swing.border.*;

import java.awt.*;
import java.awt.event.*;

public class Connexion extends JPanel {

    JLabel userLabel = new JLabel("Pseudo :");
    JLabel passwordLabel = new JLabel("Mot de passe :");
    JTextField userTextField = new JTextField();
    JPasswordField passwordField = new JPasswordField();
    JButton loginButton = Abstract.createbutton("Entrer");
    JButton resetButton = Abstract.createbutton("RESET");
    JButton inscriButton = Abstract.createbutton("Nouveau?");
    JCheckBox showPassword = new JCheckBox("afficher");

    private JLabel ligne = Abstract.getDecoDragon();
    private Database database;
    private View view;

    JPanel panel = new JPanel();
    int TextHeight = 60;
    int TextWight = 300;

    int currentFrameWidth, currentFrameHeight;
    private ResizeListener resize;

    Action entrer;

    public Connexion(View view, Database data) {

        this.view = view;
        this.database = data;
        this.currentFrameHeight = Abstract.HEIGHT;
        this.currentFrameWidth = Abstract.WIDTH;

        this.entrer = new Enter();
        this.panel.getInputMap().put(KeyStroke.getKeyStroke("ENTER"), "enterAction");
        this.panel.getActionMap().put("enterAction", entrer);

        // this.panel.setFocusable(true);
        // this.panel.requestFocusInWindow();
        // this.panel.addKeyListener(new KeyListener() {
        //
        // public void keyPressed(KeyEvent e) {
        // System.out.println("lolod");
        // if (e.getKeyCode() == KeyEvent.VK_ENTER) {
        // System.out.println(e.getKeyText(KeyEvent.VK_ENTER));
        // login();
        // }
        //
        // }
        //
        // public void keyReleased(KeyEvent e) {
        // }
        //
        // @Override
        // public void keyTyped(KeyEvent e) {
        // }
        // });

        passwordField.setEchoChar('*');
        // // passwordField.addKeyListener(new KeyAdapter() {
        // // @Override
        // // public void keyPressed(KeyEvent e) {
        // // if (e.getKeyCode() == KeyEvent.VK_ENTER)
        // // login();
        // // }
        // // });
        //
        showPassword.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (showPassword.isSelected()) {
                    passwordField.setEchoChar((char) 0);
                } else {
                    passwordField.setEchoChar('*');
                }
            }
        });

        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                login();
            }
        });

        inscriButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Sound.btn();
                view.goToInscription();
            }
        });
        // int v = (int) Math.round(currentFrameHeight * 0.075);
        this.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 100));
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

        // resize = new ResizeListener(this);

        // resize automatic java component after frame is resized

        // addComponentListener(new ComponentAdapter() {
        // public void componentResized(ComponentEvent e) {
        // currentFrameWidth = e.getComponent().getWidth();
        // currentFrameHeight = e.getComponent().getHeight();
        // // System.out.println(e.getComponent());
        // resize.setCurrentH(currentFrameHeight);
        // resize.setCurrentW(currentFrameWidth);
        // resize.ResizeAllComponent();
        // resetAllComponentFont();
        //
        // }
        // });

    }

    public void addComponentsToContainer() {
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.VERTICAL;
        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 2;
        panel.add(ligne, c);
        c.insets = new Insets(10, 10, 15, 10);
        c.gridwidth = 1;
        c.gridy++;
        panel.add(userLabel, c);

        c.gridx = 1;
        panel.add(userTextField, c);

        c.gridx = 0;
        c.gridy++;
        panel.add(passwordLabel, c);
        c.gridx = 1;
        panel.add(passwordField, c);

        c.gridx = 1;
        c.gridy++;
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
            Component tmp = panel.getComponent(i);
            tmp.setFont(Abstract.textFontG);
            tmp.setForeground(Abstract.textColor);
            tmp.setBackground(Abstract.appColor);
            tmp.setPreferredSize(new Dimension(350, 60));
        }

        repaint();

    }

    private void setMessageErreur(String msg) {
        JOptionPane.showMessageDialog(view, msg, "ERREUR", JOptionPane.ERROR_MESSAGE);
    }

    private void login() {
        String password = "";
        for (char i : passwordField.getPassword()) {
            password += i;
        }
        System.out.println(password);
        try {
            loginPartiel(userTextField.getText(), password);
        } catch (FontFormatException e1) {
            // e1.printStackTrace();
            System.out.println("userFild ou mot de passe vide ");
        }
    }

    private void loginPartiel(String userID, String password) throws FontFormatException {
        String msg = database.Login(userID, password);
        if (msg.length() == 0) {
            Sound.btn();
            this.panel.setFocusable(false);
            view.goToMenu();
        } else {
            Sound.warning();
            reset();
            setMessageErreur(msg);
        }
    }

    private void reset() {
        userTextField.setText("");
        passwordField.setText("");
    }
    // public void ResizeComponent(){
    // int sizeWidth=(int)Math.round(currentFrameWidth*0.35);
    // int sizeHeight=(int)Math.round(currentFrameWidth*0.055);
    // for (int i = 1; i < panel.getComponentCount(); i++) {
    // Component tmp = panel.getComponent(i);
    // tmp.setFont(Abstract.changeSizeFontG(currentFrameWidth));
    // tmp.setPreferredSize(new Dimension(sizeWidth, sizeHeight));
    // }
    // this.setPreferredSize(new Dimension(currentFrameWidth,currentFrameHeight));
    // if(panel.getBorder()!=null) {
    // panel.setBorder(new TitledBorder(
    // new EtchedBorder(EtchedBorder.RAISED, Color.black, Color.white), "Connexion",
    // TitledBorder.LEADING, TitledBorder.TOP,
    // Abstract.changeSizeTitleFont(currentFrameWidth), Abstract.titleColor));
    // }
    //
    // repaint();
    // }

    public void resetAllComponentFont() {
        panel.setBorder(new TitledBorder(
                new EtchedBorder(EtchedBorder.RAISED, Color.black, Color.white), "Connexion",
                TitledBorder.LEADING, TitledBorder.TOP, Abstract.changeSizeTitleFont(currentFrameWidth),
                Abstract.titleColor));
        for (int i = 0; i < panel.getComponentCount(); i++) {
            Component tmp = panel.getComponent(i);
            tmp.setFont(Abstract.changeSizeFontG(currentFrameWidth));
        }
        ligne.setFont(Abstract.changeSizeFontFantasy(currentFrameWidth));

    }

    private class Enter extends AbstractAction {

        @Override
        public void actionPerformed(ActionEvent e) {
            System.out.println("yolo");
            login();
        }

    }

}
