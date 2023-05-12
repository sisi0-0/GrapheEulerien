package Vue.hamiltongame;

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
        this.setLayout(null);
        this.setBounds(0, 80, width, height);
        this.setBackground(Color.WHITE);

        this.sommets = new LinkedList<>();
        int[][] coords = court.getGraphe().getSommetsCoordinates();
        for (int i = 0; i < court.getGraphe().getNbSommets(); i++) {
            SommetHamiltonGUI s = new SommetHamiltonGUI(court.getGraphe().getSommetAt(i).getLettre(), court, coords[i][0], coords[i][1], i);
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
            SommetHamiltonGUI s = new SommetHamiltonGUI(court.getGraphe().getSommetAt(i).getLettre(), court, coords[i][0], coords[i][1], i);
            sommets.add(s);
            this.add(s);
            repaint();
        }

        revalidate();
        repaint();
    }

}
