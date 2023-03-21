package gui.hamiltongame;

import java.awt.event.MouseEvent;
import java.util.LinkedList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.event.MouseInputListener;
import java.awt.*;
import model.hamiltongame.CourtHamilton;
import model.hamiltongame.SommetHamiltonien;
import model.hamiltongame.Word;

public class GrapheHamiltonienGUI extends JPanel implements MouseInputListener {
    private LinkedList<SommetHamiltonGUI> sommets;
    private int width,height;
    CourtHamilton court;
    // private LinkedList<Graphics2D> arretes;

    public GrapheHamiltonienGUI(int width, int height, CourtHamilton court) {
        // ------------ graphe modele ----------------
        this.court = court;
        // this.graphe = graphe; // init graphe avec court.getGraphe()

        this.width = width;
        this.height = height;
        System.out.println(court.getGraphe().toString());
        // --------grapheG -----------------------
        this.setPreferredSize(new Dimension(width, height));
        this.setLayout(null);
        this.setBackground(Color.white);

        this.sommets = new LinkedList<>();
        int[][] coords = court.getGraphe().getSommetsCoordinates();
        for (int i = 0; i < court.getGraphe().getNbSommets(); i++) {
            SommetHamiltonGUI s = new SommetHamiltonGUI(court.getGraphe().getSommetAt(i).getLettre(), coords[i][0], coords[i][1], i);
            sommets.add(s);
            this.add(s);
            repaint();
        }

        revalidate();
        repaint();

    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D gr = (Graphics2D) g;
        for (int i = 0; i < sommets.size(); i++) {
            for (int j = i + 1; j < sommets.size(); j++) {
                if (court.getGraphe().checkArrete(i, j)) {
                    if (court.isRoadToken(i, j)) {
                        gr.setColor(Color.RED);
                        gr.setStroke(new BasicStroke(4));
                    } else {
                        gr.setColor(Color.LIGHT_GRAY);
                        gr.setStroke(new BasicStroke(2));
                    }
                    gr.drawLine(sommets.get(i).getX() + 10, sommets.get(i).getY() + 25,
                            sommets.get(j).getX() + 10,
                            sommets.get(j).getY());
                }
            }
        }

        // drawing middle seperation :
        gr.setColor(Color.BLACK);
        gr.drawLine(width/2,0,width/2,height);

        // drawing words :

        int x = ((width/2)+(width/4)-40); 
        int y = 50;
        gr.setFont(new Font("Courier", Font.BOLD, 20));
        for (Word s : court.getGraphe().getWords()) {
          if (s.isGuessed()) {
              gr.drawString(s.getContent(),x,y);
          }
          else {
              String underscores = "";
              for (int i = 0; i < s.getContent().length(); i++) {
                  underscores = underscores + "-";
              }
              gr.drawString(underscores,x,y);
          }
          y += 50;
        }

        // drawing info box :
        gr.setColor(Color.BLACK);
        gr.drawLine(0, 500, width / 2, 500);

        gr.setFont(new Font("Courier", Font.BOLD, 20));
        gr.drawString("Info :", 5, 498);
        if (court.getJustGuessed() != null) {
            gr.drawString(court.getInfoBoxWord() + " :", 5, 530);
            gr.setFont(new Font("Courier", Font.BOLD, 10));
            gr.drawString(court.getInfoBoxDescription(), 5, 550);
        }
        

    }
    
    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mouseEntered(MouseEvent arg0) {
    }

    @Override
    public void mouseExited(MouseEvent arg0) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
        System.out.println("mouse pressed");
        int x = e.getX();
        int y = e.getY();
        for (SommetHamiltonGUI s : sommets) {
            if (x >= (s.getX() + 10) && x <= (s.getX() + 10) + 25 && y >= (s.getY() + 106)
                    && y <= (s.getY() + 106) + 25) {
                System.out.println("sommet " + s.getId());
                court.addPlay(s.getId());
                for (SommetHamiltonien i : court.getPlays()) {
                  System.out.println(i.getLettre());
                }
                if (court.updateSommet(s.getId())) {
                    repaint();
                    System.out.println("5ra");
                    if (court.endGame()) {
                        repaint();
                        JOptionPane.showMessageDialog(null, "Bravo vous avez reussi");
                        return;
                    }
                }
            }
        }
    }

    @Override
    public void mouseReleased(MouseEvent arg0) {
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        // for (SommetG s : sommets) {
        // if (e.getX() >= s.getX() && e.getX() <= s.getX() + 10
        // && e.getY() >= s.getY() && e.getY() <= s.getY() + 10) {
        // arrivee = s;
        // if (arrivee != null)
        // System.out.println("arrivv");
        // break;
        // }
        // }
    }

    @Override
    public void mouseMoved(MouseEvent arg0) {
    }

    public void setCourt(CourtHamilton court) {
      this.court = court;
      removeAll();
      this.sommets = new LinkedList<>();
        int[][] coords = court.getGraphe().getSommetsCoordinates();
        for (int i = 0; i < court.getGraphe().getNbSommets(); i++) {
            SommetHamiltonGUI s = new SommetHamiltonGUI(court.getGraphe().getSommetAt(i).getLettre(), coords[i][0], coords[i][1], i);
            sommets.add(s);
            this.add(s);
            repaint();
        }

        revalidate();
        repaint();
    }

}
