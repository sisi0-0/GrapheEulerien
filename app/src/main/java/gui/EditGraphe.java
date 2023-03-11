package gui;




import java.awt.BasicStroke;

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
import java.awt.Polygon;
import java.awt.Shape;
import java.awt.Toolkit;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.geom.AffineTransform;
import java.awt.geom.Line2D;
import java.io.IOException;
import java.util.LinkedList;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.event.MouseInputListener;

import gui.SommetG;
import model.Database;
import model.Court;
//import EditGraphe.SommetG;





public class EditGraphe extends JFrame {
    private int nbSommets;
    private int[][] matrix;
    private static int id =0;
    private JPanel panel;
    private JPanel bottomBar;
    private JPanel grapheTmp;
    private GridBagConstraints c;
    private LinkedList<SommetG> sommets;
		 int compteurClics = 0 ;
	private SommetG premierSommet ;
 	private SommetG secondSommet ;
    private SommetG sommetSelectionne;
    private String niveau;
    private JCheckBox addSommet = new JCheckBox("Add un sommet ");
    
    private JCheckBox addArrete = new JCheckBox("Add une arrete");

    public EditGraphe(View v,int width, int height,int nbSommets) throws IOException {
    	this.nbSommets = nbSommets;
    	if(nbSommets<5)niveau = "1";
        sommets = new LinkedList<>();
        matrix = new int [nbSommets][nbSommets];
        this.nbSommets = nbSommets;
//		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        this.setTitle("GAME");
        this.setMinimumSize(new Dimension(width, height));
        
        this.grapheTmp = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
            	Graphics2D gr = (Graphics2D) g;
            	if(addArrete.isSelected()) {
                for (int i = 0; i < sommets.size(); i++) {
                    for (int j = i+1; j < sommets.size(); j++) {
//                    	if(sommetSelectionne != null) {
//                    		System.out.println("il nes t pas null");
//                            gr.setStroke(new BasicStroke(4));
//                            gr.drawLine(sommets.get(i).getX() + 10, sommets.get(i).getY() + 25,
//                                    sommets.get(j).getX() + 10,
//                                    sommets.get(j).getY());
//                            gr.setColor(Color.RED);
//                    	}
                    }
                }
            	}
                super.paintComponent(g);
                
                for (SommetG sommet : sommets) {
                    sommet.dessiner(g);
                }
             
                
                
                
                
                
//                for (int i = 0; i < sommets.size(); i++) {
//                    for (int j = i + 1; j < sommets.size(); j++) {
//                        if (court.getGraphe().checkArrete(i, j)) {
//                            if (court.isRoadToken(i, j)) {
//                                gr.setColor(Color.RED);
//                                gr.setStroke(new BasicStroke(4));
//                            } else {
//                                gr.setColor(Color.LIGHT_GRAY);
//                                gr.setStroke(new BasicStroke(2));
//                            }
//                            gr.drawLine(sommets.get(i).getX() + 10, sommets.get(i).getY() + 25,
//                                    sommets.get(j).getX() + 10,
//                                    sommets.get(j).getY());
//                        }
//                    }
//                }
//                    if(addArrete.isSelected() && premierSommet!=null && secondSommet!=null) {
//                    	System.out.println("ils ne sont pas null je suis a la ligne 96");
//                    	g.drawLine(premierSommet.getX(), premierSommet.getY(),secondSommet.getX(), secondSommet.getY());
//                    }if(addArrete.isSelected()) {
//                    	System.out.println("ils  sont  nullllllllllllllllll je suis a la ligne 99");
//                    }
//                for(int i =0;i<matrix.length;i++) {
//                	for(int j =0;i<matrix.length;j++) {
//                    	if(matrix[i][j]==1)addArrete(sommets.get(0),sommets.get(1));
//                    }
//                }
                
                
                
                
                
            }
        };
        
        this.grapheTmp.addMouseListener(new MouseAdapter() {
        	
        	@Override
            public void mouseClicked(MouseEvent e) {
        		
        		
 	        	 for (SommetG sommet : sommets) {
                     int x = e.getX();
                     int y = e.getY();
                     System.out.println(sommet.getId());
                     System.out.println("je suis à la ligne 117");
                     if (sommet.contient(x, y)) {
                     	if(premierSommet == null) premierSommet = sommet;
                     	if(sommet != premierSommet)secondSommet = sommet;
                     	if(premierSommet!=null && secondSommet != null) {
                     		addArrete(premierSommet,secondSommet);
                     	}
                         System.out.println("Clic détecté sur le sommet " + sommet.getId());
                         System.out.println("le sommet " + premierSommet.getId());
                         secondSommet=premierSommet;
                         premierSommet=null;
                         break;
   	        	  }
   	          }
   	        	 System.out.println("mouse pressd");
   	           int x = e.getX();
   	           int y = e.getY();
//   	          premierSommet =  selectionnerSommet(x,y);
//   	          while(getSommetClique(e)!=null) {
//   	        	  if(premierSommet == null)premierSommet = getSommetClique(e);
//   	        	  if(secondSommet == null)secondSommet = getSommetClique(e); 	
//   	          }
        		
        		
        		
        		
//        		System.out.println("I am here,ligne 143");
//                if (addArrete.isSelected()) {
//                    if (premierSommet == null) {
//                    	System.out.println("passe: premierSommet=null");
//                        premierSommet = getSommetClique(e);
//                        if (premierSommet != null) {
//                            System.out.println("Premier sommet : " + premierSommet.getId());
//                        }
//                    } else {
//                        secondSommet = getSommetClique(e);
//                        if (secondSommet != null) {
//                            System.out.println("Second sommet : " + secondSommet.getId());
//                            addArrete(premierSommet, secondSommet);
//                            premierSommet = null;
//                            secondSommet = null;
//                            addArrete.setSelected(false);
//                            grapheTmp.repaint();
//                        }
//                    }
//                } else if (addSommet.isSelected()) {
//                    System.out.println("addSommet selected");
//                }
            }
        });
        

        // ----------------------Container pane------------------
        this.panel = new JPanel();
        this.panel.setBackground(Color.WHITE);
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
        	Database databaseEditGraphe = new Database();
        	databaseEditGraphe.addGraph(this.nbSommets,sauvMatrix(),sauvPosition(),niveau);
        	//avant d'enregistrer , il faut vérifier que c'est eulérien!!!!
        	sauvMatrix();
        	sauvPosition();
            System.out.println("Sauv");
            JOptionPane.showMessageDialog(null, "Vous avez sauvegrader le graph dans la base de données.");
            // dispose();
        });
        c.gridx++;
        this.bottomBar.add(sauvegarder, c);

        JButton recommencer = new JButton("Recommencer");
        recommencer.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
//        recommencer.addActionListener(e -> {
//        	for (SommetG s : sommets) {
//        		s.setBackground(Color.WHITE);
//        		repaint();
//        		System.out.println(s.getId());
//        	}
//        	grapheTmp.removeAll();
////        	grapheTmp.repaint();
//        	grapheTmp.revalidate();
//        	grapheTmp.repaint();
//
//            System.out.println("recommencer");
//        });
        recommencer.addActionListener(e -> {
            for (SommetG s : sommets) {
                grapheTmp.remove(s);
            }
            sommets.clear();
            grapheTmp.repaint();
            System.out.println("recommencer");
        });

        c.gridx++;
        this.bottomBar.add(recommencer, c);
        

        addArrete.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        addArrete.addActionListener(e -> {
        	if (addArrete.isSelected()) {
      		  if(addSommet.isSelected())addSommet.setSelected(false);
      		  //si il séléctionne deux sommets drawLine()
      		  //je remets les sommet à false 

      		for (SommetG sommet : sommets) {
      	      sommet.addMouseListener(new MouseListener() {
      	        @Override
      	        public void mouseClicked(MouseEvent e) {
    	
      	        	System.out.println("I am here, la ligne 217");
                    if (addArrete.isSelected()) {
                        if (premierSommet == null) {
                        	System.out.println("passe: premierSommet=null");
                            premierSommet = getSommetClique(e);
                            if (premierSommet != null) {
                                System.out.println("Premier sommet : " + premierSommet.getId());
                            }
                        } else {
                            secondSommet = getSommetClique(e);
                            if (secondSommet != null) {
                                System.out.println("Second sommet : " + secondSommet.getId());
                                addArrete(premierSommet, secondSommet);
                                premierSommet = null;
                                secondSommet = null;
                                addArrete.setSelected(false);
                                grapheTmp.repaint();
                            }
                        }
                    } else if (addSommet.isSelected()) {
                        System.out.println("addSommet selected");
                    }
//      	          compteurClics++;
//      	          if (compteurClics == 1 ) {
//      	            premierSommet = sommet;
//      	            premierSommet.setCreationEnCours(true);
//      	          } else {
//      	        	  if(sommet !=premierSommet) {
//            	            secondSommet = sommet;
//              	            secondSommet.setCreationEnCours(true);
//              	            new Arrete(premierSommet.getX(), premierSommet.getY(),
//            			  	   secondSommet.getX(), secondSommet.getY(),premierSommet.getId(),secondSommet.getId());
//              	            matrix[premierSommet.getId()][secondSommet.getId()]=1;
//              	            matrix[secondSommet.getId()][premierSommet.getId()]=1;
//              	            repaint();
//              	            premierSommet.setCreationEnCours(false);
//              	            secondSommet.setCreationEnCours(false);
//              	            compteurClics = 0;
//              	            premierSommet = null;
                    // Vérifier si le clic est dans un des sommets
//                    for (SommetG sommet : sommets) {
//                        int x = e.getX();
//                        int y = e.getY();
//                        System.out.println(sommet.getId());
//                        if (x >= (sommet.getX() + 10) && x <= (sommet.getX() + 10) + 25 && y >= (sommet.getY() + 106)
//                                && y <= (sommet.getY() + 106) + 25) {
//                        	premierSommet = sommet;
//                        	if(sommet != premierSommet)secondSommet = sommet;
//                        	if(premierSommet!=null && secondSommet != null) {
//                        		new Arrete(premierSommet.getX(), premierSommet.getY(),
//                     			  	   secondSommet.getX(), secondSommet.getY(),premierSommet.getId(),secondSommet.getId());
//                        	}
//                            System.out.println("Clic détecté sur le sommet " + sommet.getId());
//                            System.out.println("le sommet " + premierSommet.getId());
//                            break;
//      	        	  }
//      	          }
//      	        	 System.out.println("mouse pressd");
//      	           int x = e.getX();
//      	           int y = e.getY();
////      	          premierSommet =  selectionnerSommet(x,y);
//      	          while(getSommetClique(e)!=null) {
//      	        	  if(premierSommet == null)premierSommet = getSommetClique(e);
//      	        	  if(secondSommet == null)secondSommet = getSommetClique(e); 	
//      	          }
//      	          
//      	          
//      	           for (SommetG s : sommets) {
//      	               if (x >= (s.getX() + 10) && x <= (s.getX() + 10) + 25 && y >= (s.getY() + 106)
//      	                       && y <= (s.getY() + 106) + 25) {
//      	                   System.out.println("sommet " + s.getId());
////      	                   if (court.updateSommet(s.getId())) {
////      	                       repaint();
////      	                       System.out.println("5ra");
////      	                       if (court.fini()) {
////      	                           court.getPlayerI(0).incScore(50);
////      	                           repaint();
////      	                           JOptionPane.showMessageDialog(null, "Bravo vous avez reussi");
////      	                           return;
////      	                       }
////      	                   }
//      	               }
//      	           }
      	        }

				@Override
				public void mousePressed(MouseEvent e) {
					// TODO Auto-generated method stub
					
				}

				@Override
				public void mouseReleased(MouseEvent e) {
					// TODO Auto-generated method stub
					
				}

				@Override
				public void mouseEntered(MouseEvent e) {
					// TODO Auto-generated method stub
					
				}

				@Override
				public void mouseExited(MouseEvent e) {
					// TODO Auto-generated method stub
					
				}
      	      });
      	    }
      		  
      	    System.out.println("Option 1 selected");
      	  } else {
      	    System.out.println("Option 1 unselected");
//      	  for (SommetG sommet : sommets) {
//      	      sommet.removeMouseListener(sommet.getMouseListeners()[0]);
//      	  }
      	  }
        });
        c.gridx++;
        this.bottomBar.add(addArrete);
        c.gridx = 0;
        c.gridy = 0;
       
        addSommet.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        //AJOUTER UN SOMMET
        addSommet.addActionListener(e -> ajouterSommet());
//        addArrete.addActionListener(e -> addArrete(premierSommet,secondSommet));
        grapheTmp.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                selectionnerSommet(e.getX(), e.getY());
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                deselectionnerSommet();
            }
        });

        grapheTmp.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                deplacerSommet(e.getX(), e.getY());
            }
        });
//        addSommet.addActionListener(e -> {
//        	  if (addSommet.isSelected()) {
//        		  if(addArrete.isSelected())addArrete.setSelected(false);
//        		SommetG s = new SommetG(id, (width - 125) / 2, (height - 125) / 2,true);
//        		id++;
//        	    sommets.add(s);
//        	    this.grapheTmp.add(s);
//        	    addSommet(s);
//                repaint();
//        	    System.out.println("Option 2 selected");
//        	  } else {
//        	    System.out.println("Option 2 unselected");
//        	  }
//        });
        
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
    
    private void selectionnerSommet(int x, int y) {
        sommetSelectionne = null;
        for (SommetG sommet : sommets) {
            if (sommet.contient(x, y)) {
                sommetSelectionne = sommet;
                break;
            }
        }
    }

    private void deselectionnerSommet() {
        sommetSelectionne = null;
    }

    private void deplacerSommet(int x, int y) {
        if (sommetSelectionne != null) {
            sommetSelectionne.deplacer(x, y);
            panel.repaint();
        }
    }
    
    public String sauvPosition() {
    String position = "";
    String positionS = "";
    	for (SommetG sommet : sommets) {
    		positionS = "("+sommet.getId()+";"+sommet.getX()+";"+sommet.getY()+")" ;
    		position +=positionS;
    	}
    	
    	return position;
    }
    
    public String sauvMatrix() {
    String matrice = "";
    String matrixs = "";
//    if(matrix!=null) {
    	for (int i = 0 ; i<matrix.length ; i++) {
    		for (int j = 0 ; j<matrix.length ; j++) {
    			if(j!=matrix.length-1) matrixs+= String.valueOf(matrix[i][j]) + "," ;
    			else matrixs+= String.valueOf(matrix[i][j]) ;
    		}
    		matrice += matrixs+";";
//    	}
//    	
    }
    	return matrice;
    }
    
    
    
    private void ajouterSommet() {
    		  if(addSommet.isSelected())addSommet.setSelected(false);
        SommetG sommet = new SommetG(id,144,144,true);
        id++;
        sommets.add(sommet);
        panel.repaint();
    }
    
    private SommetG getSommetClique(MouseEvent e) {
        for (SommetG sommet : sommets) {
        	System.out.println("le sommet n'est pas null"+sommet.contains(e.getPoint()));
            if (sommet.contains(e.getPoint())) {
            	 System.out.println("le sommet n'est pas null");
                return sommet;
            }
        }
        System.out.println("le sommet eeeest pas null");
        return null;
    }
    
    private void addArrete(SommetG sommet1, SommetG sommet2) {
        Graphics2D g2d = (Graphics2D) grapheTmp.getGraphics();
        g2d.setColor(Color.BLUE);
        g2d.setStroke(new BasicStroke(4));
        g2d.drawLine(sommet1.getX() + 12 , sommet1.getY() + 12, sommet2.getX() + 8, sommet2.getY() +12);
        
        //Pour le triangle//Fléches
        
        g2d.setColor(Color.GREEN);
//        g2d.setStroke(new BasicStroke(4));
//        g2d.drawLine(sommet1.getX()  , sommet1.getY() , sommet1.getX() + 8, sommet1.getY() +12);
//        g2d.drawLine(sommet1.getX()  , sommet1.getY() , sommet1.getX() - 50, sommet1.getY() -50);
//        
        double theta = Math.atan2(sommet1.getY() - sommet2.getY(), sommet1.getX() - sommet2.getX());
        AffineTransform transform = AffineTransform.getTranslateInstance(sommet1.getX()+22, sommet1.getY()+10);
        transform.rotate(theta);
        Shape arrowhead = transform.createTransformedShape(new Polygon(new int[] {0, -20, -20}, new int[] {0, 10, -10}, 3));
        //g2d.draw(new Line2D.Double(sommet2, sommet1));
        //g2d.drawLine(sommet1.getX()  , sommet1.getY() , sommet1.getX(), sommet1.getY());
        g2d.fill(arrowhead);
        
        matrix[sommet1.getId()][sommet2.getId()] = 1;
        for (SommetG sommet : sommets) {
            sommet.dessiner(g2d);
        }
    }
    

//    public static void main(String[] args) {
//        try {
//
////            EditGraphe j = new EditGraphe(1000, 800,5);
//        	EditGraphe j = new EditGraphe(1000, 800,5);
//            j.pack();
//            j.setVisible(true);
//
//            EventQueue.invokeLater(() -> {
//                j.setVisible(true);
//            });
//        } catch (Exception e) {
//            e.printStackTrace();
//            JOptionPane.showMessageDialog(null, "This Window is not available right now.");
//        }
//    }

}
