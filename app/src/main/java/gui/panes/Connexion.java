package gui.panes;

//pas de mouse clicker interface
import gui.*;
import model.*;
import javax.swing.*;
import javax.swing.border.*;

import java.awt.*;
import java.awt.event.*;

public class Connexion extends JPanel {

    JLabel userLabel = new JLabel("USERNAME");
    JLabel passwordLabel = new JLabel("PASSWORD");
    JTextField userTextField = new JTextField();
    JPasswordField passwordField = new JPasswordField();
    JButton loginButton = new JButton("LOGIN");
    JButton resetButton = new JButton("RESET");
    JButton inscriButton = new JButton("Sign Up");
    JCheckBox showPassword = new JCheckBox("Show Password");

    JLabel messagLabel = new JLabel();

    Database database;
    View view;

    JPanel panel = new JPanel();
    // Font titleFont = new Font("Courier", Font.BOLD, 70);
    Font buttonFont = new Font("Courier", Font.BOLD, 27);
    int TextHeight = 60;
    int TextWight = 300;
    Color backcolor = new Color(68, 60, 104);

    public Connexion(View view, Database data) {

        this.view = view;
        this.database = data;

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
            }
        });

        inscriButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                view.goToInscription();
            }
        });
        this.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 100));
        this.add(panel);
        this.setBackground(backcolor);
        panel.setLayout(new GridBagLayout());
        panel.setBackground(backcolor);
        panel.setBorder(new TitledBorder(
                new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(160, 160, 160)), "Connexion",
                TitledBorder.LEADING, TitledBorder.TOP, Abstract.titleFont1, new Color(255, 255, 255)));

        addComponentsToContainer();
        this.setStyle();

    }

    public void addComponentsToContainer() {
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10, 10, 0, 10);
        c.gridx = 0;
        c.gridy = 0;
        panel.add(userLabel, c);
        c.gridy++;
        panel.add(passwordLabel, c);
        c.gridx++;
        panel.add(passwordField, c);
        c.gridy--;
        panel.add(userTextField, c);
        c.gridx = 1;
        c.gridy = 2;
        panel.add(showPassword, c);
        c.gridx = 0;
        c.gridy++;

        panel.add(loginButton, c);
        c.gridx++;

        panel.add(resetButton, c);
        c.gridx = 0;
        c.gridy++;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridwidth = 2;
        panel.add(inscriButton, c);
        c.gridy++;
        panel.add(messagLabel, c);

    }

    /**
     * 
     */
    public void setStyle() {

        for (int i = 0; i < panel.getComponentCount(); i++) {
            panel.getComponent(i).setFont(buttonFont);
            panel.getComponent(i).setForeground(Color.white);
            panel.getComponent(i).setBackground(backcolor);
            panel.getComponent(i).setPreferredSize(new Dimension(300, 60));
        }
        messagLabel.setForeground(Color.red);

    }

    public void setMessageErreur(String msg) {
        messagLabel.setText(msg);
        messagLabel.setFont(new Font("Serif", Font.BOLD, 20));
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

}
