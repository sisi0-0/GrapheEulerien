package gui;


import java.awt.Color;


import java.awt.Container;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.util.LinkedList;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;


public class EditGraphe extends JFrame {
    private final int nbSommets;
    private int[][] matrix;
    private static int id =0;
    private JPanel panel;
    private JPanel bottomBar;
    private JPanel grapheTmp;
    private GridBagConstraints c;
    private LinkedList<SommetG> sommets;
		 int compteurClics = 0 ;
	         SommetG premierSommet = null ;

    public EditGraphe(int width, int height,int nbSommets) throws IOException {
        sommets = new LinkedList<>();
        int matrix[][] = new int [nbSommets][nbSommets];
        this.nbSommets = nbSommets;
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("GAME");
        this.setMinimumSize(new Dimension(width, height));
        this.grapheTmp = new JPanel();

        // ----------------------Container pane------------------
        this.panel = new JPanel();
        this.panel.setBackground(Color.PINK);
        this.panel.setLayout(new GridBagLayout());
        c = new GridBagConstraints();

        this.setContentPane(panel);


        
        // ------------------------bottomPart -------------------------
        c.insets = new Insets(0, 40, 0, 40);
        bottomBar = new JPanel();
        bottomBar.setPreferredSize(new Dimension(width, 80));
        bottomBar.setBackground(new Color(88, 40, 127));
        this.bottomBar.setLayout(new GridBagLayout());

        JButton retour = new JButton("Retour");
        retour.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        retour.addActionListener(e -> {
            System.out.println("retour");
        });
        c.gridx = 0;
        c.gridy = 0;
        this.bottomBar.add(retour, c);

        JButton sauvegarder = new JButton("Sauv");
        sauvegarder.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        sauvegarder.addActionListener(e -> {
        	//avant d'enregistrer , il faut vérifier que c'est eulérien!!!!
        	sauvMatrix();
        	sauvPosition();
            System.out.println("Sauv");
            // dispose();
        });
        c.gridx++;
        this.bottomBar.add(sauvegarder, c);

        JButton recommencer = new JButton("Recommencer");
        recommencer.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        recommencer.addActionListener(e -> {
        	grapheTmp.removeAll();
        	grapheTmp.revalidate();
        	grapheTmp.repaint();
            System.out.println("recommencer");
        });
        c.gridx++;
        this.bottomBar.add(recommencer, c);
        
        JCheckBox addSommet = new JCheckBox("Add un sommet ");
        
        JCheckBox addArrete = new JCheckBox("Add une arrete");
        addArrete.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        addArrete.addActionListener(e -> {
        	if (addArrete.isSelected()) {
      		  if(addSommet.isSelected())addSommet.setSelected(false);
      		  //si il séléctionne deux sommets drawLine()
      		  //je remets les sommet à false 

      		for (SommetG sommet : sommets) {
      	      sommet.addMouseListener(new MouseAdapter() {
      	        @Override
      	        public void mouseClicked(MouseEvent e) {
      	          SommetG secondSommet ;
      	          compteurClics++;
      	          if (compteurClics == 1 ) {
      	            premierSommet = sommet;
      	            premierSommet.setCreationEnCours(true);
      	          } else {
      	        	  if(sommet !=premierSommet) {
            	            secondSommet = sommet;
              	            secondSommet.setCreationEnCours(true);
              	            matrix[premierSommet.getId()][secondSommet.getId()]=1;
              	            matrix[secondSommet.getId()][premierSommet.getId()]=1;
              	            repaint();
              	            premierSommet.setCreationEnCours(false);
              	            secondSommet.setCreationEnCours(false);
              	            compteurClics = 0;
              	            premierSommet = null;
              	            repaint();
      	        	  }
      	          }
      	        }
      	      });
      	    }
      		  
      	    System.out.println("Option 1 selected");
      	  } else {
      	    System.out.println("Option 1 unselected");
      	  }
        });
        c.gridx++;
        this.bottomBar.add(addArrete);
        c.gridx = 0;
        c.gridy = 0;
       
        addSommet.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        addSommet.addActionListener(e -> {
        	  if (addSommet.isSelected()) {
        		  if(addArrete.isSelected())addArrete.setSelected(false);
        		SommetG s = new SommetG(id, (width - 125) / 2, (height - 125) / 2,true);
        		id++;
        	    sommets.add(s);
        	    this.grapheTmp.add(s);
        	    addSommet(s);
                repaint();
        	    System.out.println("Option 2 selected");
        	  } else {
        	    System.out.println("Option 2 unselected");
        	  }
        });
        
		nbSommets -= nbSommets;
        c.gridx++;
        this.bottomBar.add(addSommet);
        
        c.insets = new Insets(0, 0, 0, 0);
        c.gridy++;
        //------------ un panel tomporaire ------------

        grapheTmp.setPreferredSize(new Dimension(width, height - 20 -(bottomBar.getPreferredSize().height * 2)));
        grapheTmp.setBackground(Color.WHITE);
        this.getContentPane().add(grapheTmp, c);
        c.gridy++;
        this.getContentPane().add(bottomBar, c);

        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize(); // pour mettre au centre de l'ecrant
        this.setLocation(dim.width / 2 - this.getSize().width / 2,
                dim.height / 2 - this.getSize().height / 2 - 50);
        


    }
    
    
    protected void paintComponent(Graphics g){
        System.out.println("L'arrete est ajoute") ;
      super.paintComponents(g);
      Graphics2D gr = (Graphics2D) g;
      gr.setColor(Color.RED);
      if (premierSommet != null) {
        for (SommetG sommet : sommets) {
            System.out.println("L'arrete est ajoute") ;
          if (sommet.getCreationEnCours()) {
            gr.drawLine(premierSommet.getX() + premierSommet.getWidth() / 2,
                premierSommet.getY() + premierSommet.getHeight() / 2,
                sommet.getX() + sommet.getWidth() / 2,
                sommet.getY() + sommet.getHeight() / 2);
            System.out.println("L'arrete est ajoute") ;
            }
        }
      }
    }
    
    public void sauvPosition() {
    String position = "";
    String positionS = "";
    	for (SommetG sommet : sommets) {
    		positionS = "("+sommet.getId()+";"+sommet.getX()+";"+sommet.getY()+")" ;
    		position +=positionS;
    	}
    	
    	System.out.println(position);
    }
    
    public void sauvMatrix() {
    String matrice = "";
    String matrixs = "";
    	for (int i = 0 ; i<matrix.length ; i++) {
    		for (int j = 0 ; j<matrix.length ; j++) {
    			if(j!=matrix.length-1) matrixs+= String.valueOf(matrix[i][j]) + "," ;
    			else matrixs+= String.valueOf(matrix[i][j]) ;
    		}
    		matrice += matrixs+";";
    		
    	}
    	
    	System.out.println(matrice);
    }
    
    
    
    
    
    public void addSommet(SommetG sommet) {
        sommets.add(sommet);
        if (sommet.getCreationEnCours()) {
          sommet.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
              sommet.setLocation(e.getXOnScreen() - sommet.getX(),e.getYOnScreen() - sommet.getY());
              repaint();
            }
          });
        }
    }

    public static void main(String[] args) {
        try {

            EditGraphe j = new EditGraphe(1000, 800,5);
            j.pack();
            j.setVisible(true);

            EventQueue.invokeLater(() -> {
                j.setVisible(true);
            });
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "This Window is not available right now.");
        }
    }

    public JPanel getPanel() {
        return this.panel;
    }
}