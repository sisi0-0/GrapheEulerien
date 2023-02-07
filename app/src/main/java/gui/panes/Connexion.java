package gui.panes;

//pas de mouse clicker interface
import gui.*;
import model.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class Connexion extends JPanel  {

    JLabel userLabel = new JLabel("USERNAME");
    JLabel passwordLabel = new JLabel("PASSWORD");
    JTextField userTextField = new JTextField();
    JPasswordField passwordField = new JPasswordField();
    JButton loginButton = new JButton("LOGIN");
    JButton resetButton = new JButton("RESET");
    JCheckBox showPassword = new JCheckBox("Show Password");
    
    Database database;
    View view;



    public Connexion(View view) {
       
        database=new Database();
        this.view=view;

        loginButton.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                System.out.println(userTextField.getText());
                String password="";
                for(char i:passwordField.getPassword()){
                    password+=i;
                }
                System.out.println(password);
                login(userTextField.getText(),password);
            }
        });
        
       this.setLayout(null);
        setLocationAndSize();
        addComponentsToContainer();

    }


    public void setLocationAndSize() {
        userLabel.setBounds(50, 150, 100, 30);
        passwordLabel.setBounds(50, 220, 100, 30);
        userTextField.setBounds(150, 150, 150, 30);
        passwordField.setBounds(150, 220, 150, 30);
        showPassword.setBounds(150, 250, 150, 30);
        loginButton.setBounds(50, 300, 100, 30);
        resetButton.setBounds(200, 300, 100, 30);

    }

    public void addComponentsToContainer() {
        add(userLabel);
        add(passwordLabel);
        add(userTextField);
        add(passwordField);
        add(showPassword);
        add(loginButton);
        add(resetButton);
    }

    public void login (String userID,String password){
        if(database.Login(userID, password)){
            view.goToMenu();
        }else{
            userTextField.setText("");
            passwordField.setText("");
        }
    }

}

