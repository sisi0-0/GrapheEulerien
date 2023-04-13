package gui.panes;

import gui.*;
import model.*;

import javax.swing.Action;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import java.io.*;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.*;
import java.awt.event.ActionEvent;
import javax.swing.*;
import javax.swing.JTextField;
import javax.swing.filechooser.FileSystemView;

import java.nio.file.Files;
import java.nio.file.Path;

public class InscriptionPane extends JPanel {

    static final String IconPath = "src\\main\\resources\\";
    File imageFile = null;

    private JPasswordField password = new JPasswordField();
    private JPasswordField confirm_password = new JPasswordField();

    private JTextField pseudo = new JTextField();
    private int newUserId;
    private JButton retourner = new JButton("retourner");
    private JLabel IconLabel = new JLabel(" Icon :");
    private JLabel IDLabel = new JLabel(" ID :");
    private JLabel userid = new JLabel();
    private JButton icon = new JButton("Photo");
    private JLabel PseudoLabel = new JLabel(" Pseudo : ");
    private JLabel passwordlabel = new JLabel("mot de passe : ");
    private JLabel confirm_pass = new JLabel("confirmer : ");
    private JButton reset = Abstract.createbutton("RESET");
    private JButton submit = Abstract.createbutton("enter");
    private int TextHeight = 60;
    private int TextWight = 250;
    private int vgap = 100;
    private int hgap = 120;

    private View view;
    private Database database;

    Action entrer, echape, retourArr;

    // attribut for the resizing java components
    private ResizeListener resize;
    private int currentFrameWidth, currentFrameHeight;

    public InscriptionPane(View view, Database data) {
        this.setLayout(null);
        // this.setLayout(new GridBagLayout());

        // ---------------touches-----------------------

        echape = new Echape(view);
        this.getInputMap().put(KeyStroke.getKeyStroke("Q"), "echapeAction");
        this.getActionMap().put("echapeAction", echape);

        retourArr = new Retour(view, this);
        this.getInputMap().put(KeyStroke.getKeyStroke("R"), "retourArrAction");
        this.getActionMap().put("retourArrAction", retourArr);

        this.entrer = new Entrer();
        this.getInputMap().put(KeyStroke.getKeyStroke("ENTER"), "enterAction");
        this.getActionMap().put("enterAction", entrer);

        this.database = data;
        this.view = view;

        newUserId = database.getnombreUser() + 1;
        System.out.println("Nombre user " + newUserId);
        // this.addKeyListener(new KeyAdapter() {
        // @Override
        // public void keyPressed(KeyEvent e) {
        // System.out.println("inscriii ");
        // }
        // });

        reset.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Sound.btn();
                reset();
            }
        });

        submit.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                submitFonc();
            }
        });
        icon.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openJFileChoose();
                icon.setIcon(new ImageIcon(imageFile.getAbsolutePath()));

            }
        });
        retourner.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Sound.btn();
                System.out.println(InscriptionPane.this.isRequestFocusEnabled());
                view.goToConnection();
            }
        });
        userid.setText("" + newUserId);
        addComponentsToContainer();
        setSizeAndLocation();
        this.setBackground(Abstract.appColor);
        this.setStyle();

        // To resize all component after JFrame resized
        this.currentFrameHeight = Abstract.HEIGHT;
        this.currentFrameWidth = Abstract.WIDTH;
        resize = new ResizeListener(this);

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

    private void submitFonc() {
        String nameimg = (imageFile == null) ? "." : imageFile.getName();
        if (!nameimg.equals(".")) {
            copieFile(imageFile);
            imageFile = new File(IconPath + "userIcon" + newUserId + "." + getFileExtension(imageFile));
            nameimg = imageFile.getName();
        }
        String msg = database.signUp(pseudo.getText(), getPassword(password), getPassword(confirm_password),
                nameimg);

        if (msg.length() == 0) {
            view.goToConnection();
        } else {
            Sound.warning();
            JOptionPane.showMessageDialog(this, msg, "ERREUR",
                    JOptionPane.ERROR_MESSAGE);
            reset();
        }
        // return false;
    }

    private void setSizeAndLocation() {
        retourner.setIcon(Abstract.iconRetour);
        retourner.setBackground(Abstract.appColor);
        retourner.setBorderPainted(false);
        retourner.setBounds(10, 10, Abstract.iconRetour.getIconWidth() + 10, Abstract.iconRetour.getIconHeight() + 10);
        this.retourner.setFocusable(false);

        icon.setBounds(370 + hgap, 11 + vgap, 200, 200);
        // IconLabel.setLocation(120, 71 + vgap);
        IconLabel.setBounds(120, 71 + vgap, TextWight, TextHeight);

        vgap += 50;
        // IDLabel.setLocation(120, 147 + vgap);
        IDLabel.setBounds(120, 147 + vgap, TextWight, TextHeight);

        PseudoLabel.setBounds(120, 234 + vgap, TextWight, TextHeight);

        passwordlabel.setBounds(120, 310 + vgap, TextWight, TextHeight);

        password.setBounds(370 + hgap, 325 + vgap, TextWight, TextHeight);
        password.setCaretColor(Color.YELLOW);

        confirm_pass.setBounds(120, 396 + vgap, TextWight, TextHeight);

        confirm_password.setBounds(370 + hgap, 396 + vgap, TextWight, TextHeight);
        confirm_password.setCaretColor(Color.YELLOW);

        reset.setBounds(120, 501 + vgap, TextWight, TextHeight);

        submit.setBounds(370 + hgap, 501 + vgap, TextWight, TextHeight);

        userid.setBounds(370 + hgap, 147 + vgap, TextWight, TextHeight);

        pseudo.setBounds(370 + hgap, 224 + vgap, TextWight, TextHeight);
        pseudo.setColumns(10);
        pseudo.setCaretColor(Color.YELLOW);

    }

    private void addComponentsToContainer() {
        add(retourner);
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
        System.out.println("source:" + source);
        System.out.println(dest);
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

        for (int i = 1; i < this.getComponentCount() - 2; i++) {
            this.getComponent(i).setFont(Abstract.textFontG);
            this.getComponent(i).setForeground(Abstract.textColor);
            this.getComponent(i).setBackground(Abstract.appColor);
            // panel.getComponent(i).setPreferredSize(new Dimension(300,60));
        }

    }

    private void resetAllComponentFont() {

        for (int i = 0; i < this.getComponentCount(); i++) {
            this.getComponent(i).setFont(Abstract.changeSizeFontG(currentFrameWidth));
            // panel.getComponent(i).setPreferredSize(new Dimension(300,60));
        }
    }

    private class Entrer extends AbstractAction {
        @Override
        public void actionPerformed(ActionEvent e) {
            submitFonc();
        }

    }

}
