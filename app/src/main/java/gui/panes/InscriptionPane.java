package gui.panes;

import gui.*;
import model.*;

import javax.swing.AbstractAction;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import java.io.*;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.awt.event.ActionListener;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.filechooser.FileSystemView;
import java.nio.file.Files;
import java.nio.file.Path;

public class InscriptionPane extends JPanel {

    static final String IconPath = "./app/src/main/Ressources/";
    File imageFile = null;

    private JPasswordField password = new JPasswordField();
    private JPasswordField confirm_password = new JPasswordField();

    private JTextField pseudo = new JTextField();
    int newUserId;
    JButton retourner = new JButton("retourner");
    JLabel IconLabel = new JLabel(" Icon :");
    JLabel IDLabel = new JLabel(" ID :");
    JLabel userid = new JLabel();
    JButton icon = new JButton("Photo");
    JLabel PseudoLabel = new JLabel(" Pseudo : ");
    JLabel passwordlabel = new JLabel(" Password :");
    JLabel confirm_pass = new JLabel("confirm password :");
    JButton reset = Abstract.createbutton("RESET");
    JButton submit = Abstract.createbutton("SUBMIT");

    JLabel msglabel = new JLabel();
    // Font titleFont = new Font("Courier", Font.BOLD, 70);
    // Font buttonFont = new Font("Courier", Font.BOLD, 27);
    // Color backcolor = new Color(68, 60, 104);
    int TextHeight = 60;
    int TextWight = 300;
    int vgap = 100;
    int hgap = 120;

    View view;
    Database database;

    public InscriptionPane(View view, Database data) {
        this.setLayout(null);
        this.database = data;
        this.view = view;
        newUserId = database.getnombreUser() + 1;
        System.out.println("Nombre user " + newUserId);

        reset.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                reset();
            }
        });

        submit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nameimg = (imageFile == null) ? "." : imageFile.getName();
                String msg = database.signUp(pseudo.getText(), getPassword(password), getPassword(confirm_password),
                        nameimg);
                if (msg.length() == 0) {
                    copieFile(imageFile);
                    view.goToConnection();
                } else {
                    msglabel.setText(msg);
                    msglabel.setForeground(Color.red);
                    reset();
                }
            }
        });
        icon.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openJFileChoose();
                icon.setIcon(new ImageIcon(imageFile.getAbsolutePath()));
                imageFile = new File(IconPath + "userIcon" + newUserId + "." + getFileExtension(imageFile));
            }
        });
        retourner.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                view.goToConnection();
            }
        });
        userid.setText("" + newUserId);
        addComponentsToContainer();
        setSizeAndLocation();
        this.setBackground(Abstract.appColor);
        this.setStyle();

    }

    public void reset() {
        pseudo.setText("");
        password.setText("");
        confirm_password.setText("");
        icon.setIcon(null);
    }

    public String getPassword(JPasswordField passwordField) {
        String password = "";
        for (char i : passwordField.getPassword()) {
            password += i;
        }
        return password;

    }

    public void setSizeAndLocation() {

        retourner.setBounds(10, 11, TextWight, TextHeight);

        IconLabel.setBounds(184, 71 + vgap, TextWight, TextHeight);

        icon.setBounds(352 + hgap, 11 + vgap, 200, 200);
        vgap += 50;
        IDLabel.setBounds(184, 147 + vgap, TextWight, TextHeight);

        PseudoLabel.setBounds(184, 234 + vgap, TextWight, TextHeight);

        passwordlabel.setBounds(184, 310 + vgap, TextWight, TextHeight);

        password.setBounds(352 + hgap, 325 + vgap, TextWight, TextHeight);

        confirm_pass.setBounds(184, 396 + vgap, TextWight, TextHeight);

        confirm_password.setBounds(352 + hgap, 396 + vgap, TextWight, TextHeight);

        reset.setBounds(184, 501 + vgap, TextWight, TextHeight);

        submit.setBounds(471, 501 + vgap, TextWight, TextHeight);

        msglabel.setBounds(184, 550 + vgap, 800, 100);

        msglabel.setFont(new Font("Serif", Font.BOLD, 30));

        userid.setBounds(352 + hgap, 147 + vgap, TextWight, TextHeight);

        pseudo.setBounds(352 + hgap, 224 + vgap, TextWight, TextHeight);
        pseudo.setColumns(10);

    }

    public void addComponentsToContainer() {
        add(IconLabel);
        add(icon);
        add(IDLabel);
        add(userid);
        add(PseudoLabel);
        add(pseudo);
        add(passwordlabel);
        add(password);
        add(confirm_pass);
        add(confirm_password);
        add(reset);
        add(submit);
        add(retourner);
        add(msglabel);
    }

    public void openJFileChoose() {
        File file = new File(".");
        JFileChooser choose = new JFileChooser(
                FileSystemView
                        .getFileSystemView()
                        .getHomeDirectory());
        // ouvrir le fichier
        int res = choose.showOpenDialog(null);

        if (res == JFileChooser.APPROVE_OPTION) {
            file = choose.getSelectedFile();
        }
        this.imageFile = file;
    }

    public void copieFile(File f) {
        Path source = Paths.get(f.getAbsolutePath());
        Path dest = Paths.get(IconPath + "userIcon" + newUserId + "." + getFileExtension(f));
        try {
            Files.copy(source, dest, StandardCopyOption.REPLACE_EXISTING);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public String getFileExtension(File file) {
        String filename = file.getAbsolutePath();
        String ex = "";
        for (int i = filename.length() - 1; i >= 0; i--) {
            if (filename.charAt(i) == '.') {
                break;
            }
            ex = filename.charAt(i) + ex;
        }
        return ex;

    }

    public void setStyle() {

        for (int i = 0; i < this.getComponentCount(); i++) {
            this.getComponent(i).setFont(Abstract.textFont1);
            this.getComponent(i).setForeground(Abstract.textColor);
            this.getComponent(i).setBackground(Abstract.appColor);
            // panel.getComponent(i).setPreferredSize(new Dimension(300,60));
        }

    }

}
