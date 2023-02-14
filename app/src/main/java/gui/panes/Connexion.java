package gui.panes;

//pas de mouse clicker interface
import gui.*;
import model.*;
import javax.swing.*;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class Connexion extends JPanel  {

    final int HEIGHT=800;
    final int WEIGHT=1000;
    JLabel userLabel = new JLabel("USERNAME");
    JLabel passwordLabel = new JLabel("PASSWORD");
    JTextField userTextField = new JTextField();
    JPasswordField passwordField = new JPasswordField();
    JButton loginButton = new JButton("LOGIN");
    JButton resetButton = new JButton("RESET");
    JButton inscriButton=new JButton("Sign Up");
    JCheckBox showPassword = new JCheckBox("Show Password");

    JLabel messagLabel=new JLabel();
    JButton confirmeButton=new JButton("CONFIRMER");
    
    Database database;
    View view;
    JFrame erreurJFrame=new JFrame();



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
        confirmeButton.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
               erreurJFrame.dispose();
            }
        });
        inscriButton.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                view.goToInscription();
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
    
        inscriButton.setBounds(100,350,100,30);


        messagLabel.setBounds(0,0,200,100);
        confirmeButton.setBounds(0,100,100,30);
    

    }

    public void addComponentsToContainer(){
        add(userLabel);
        add(passwordLabel);
        add(userTextField);
        add(passwordField);
        add(showPassword);
        add(loginButton);
        add(resetButton);
        add(inscriButton);
       
    }
   

    public void addComponentToErreurJframe(){
        erreurJFrame.getContentPane().setLayout(null);
        erreurJFrame.getContentPane().add(messagLabel);
        erreurJFrame.getContentPane().add(confirmeButton);
        
    }

    public void setMessageErreur(String msg){
        messagLabel.setText(msg);
        messagLabel.setFont(new Font("Serif",Font.BOLD,20));
    }

    public void login (String userID,String password){
        String msg=database.Login(userID, password);
        if(msg.length()==0){
            view.goToMenu(database);
        }else{    
            reset();
            addComponentToErreurJframe();
            setMessageErreur(msg);
            erreurJFrame.setAlwaysOnTop(true);
            erreurJFrame.setVisible(true);
            erreurJFrame.setSize(500, 500);
            
            
        }
    }
    public void reset(){
        userTextField.setText("");
        passwordField.setText("");
    }
    

}

