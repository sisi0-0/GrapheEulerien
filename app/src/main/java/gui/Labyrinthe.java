package gui;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.KeyEvent;
import java.awt.*;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.math.*;
import javax.swing.JFrame;
import javax.swing.JPanel;

import org.checkerframework.checker.units.qual.radians;

public class Labyrinthe extends JFrame implements Runnable{
  private Game game;
  private boolean running = true;

  public class Key extends JPanel {
    int x,y;

    public Key(int x ,int y) { // Classe interne Key -> représente une clef sur la fenêtre
      this.x = x;
      this.y = y;
    }

    public void paintComponent(Graphics g) {
      super.paintComponent(g);
      g.setColor(Color.YELLOW);
      g.fillRect(x, y, 20, 20);
    }
  }

  public class Player extends JPanel { // Classe interne Player -> représente le cercle que contrôle le joueur
    int x,y,radius;
    int dx = 0,
        dy = 0;

    public Player(int x, int y, int radius) {
      this.x = x;
      this.y = y;
      this.radius = radius;
    }

    public void moveUp() {
      dy = -2;
    }

    public void moveDown() {
      dy = +2;
    }
    
    public void moveLeft() {
      dx = -2;
    }

    public void moveRight() {
      dx = +2;
    }

    public void setDx(int dx) {
      this.dx = dx;
    }

    public void setDy(int dy) {
      this.dy = dy;
    }

    public int getX() {
      return x;
    }

    public int getY() {
      return y;
    }

    public void setX(int x) {
      this.x = x;
    }

    public void setY(int y) {
      this.y = y;
    }

    public void update(Path path) {
      x += dx;
      y += dy;
      BufferedImage pathImage = new BufferedImage(path.getWidth(), path.getHeight(), BufferedImage.TYPE_INT_RGB);
      path.paintImmediately(0,0,path.getWidth(),path.getHeight());
      path.paintComponent(pathImage.getGraphics());
      int color = pathImage.getRGB(x+dx, y+dy);
      System.out.println(color);
      if (color != -1) {
        x -= dx;
        y -= dy;
      } 
    }



    public void paintComponent(Graphics g) {
      super.paintComponent(g);
      g.setColor(new Color(0,204,204));
      drawCenteredCircle(g,x,y,20);
    }

    public void drawCenteredCircle(Graphics g, int x, int y, int r) {
      x = x-(r/2);
      y = y-(r/2);

      g.fillOval(x,y,r,r);
    }
  }

  public class Path extends JPanel { // Classe interne Path -> représente le chemin par lequel le joueur peut passer.
    float[][] vertex; // indique les coordonnées de chaque sommets par exemple vertex[0][0] : 0.x et vertex[0][1] : 0.y
    int[][] bridges; // tableau de taille int[x][2] qui indique 2 points reliés. Par exemple, bridge[0][0] : 1 et bridge[0][1] : 2 donc il existe une liaison entre vertex[0] et vertex[1].

    public Path(int nbVertex) { // L'initialisation du chemin se fait à partir d'un fichier contenant les coordonnées de tous les sommets
      vertex = new float[nbVertex][2];
      bridges = new int[30][2];
      setBackground(Color.DARK_GRAY);
      setBounds(0, 0, 1000, 600);
      requestFocus();
      try { 
        BufferedReader bRead = new BufferedReader(new FileReader("src/main/res/labyrintheCoords.txt"));
        String line = bRead.readLine();
        String[] info;
        for(int i = 0; i < nbVertex; i++) {
          info = line.split("[,]",0);
          vertex[i][0] = Float.parseFloat(info[0]);
          vertex[i][1] = Float.parseFloat(info[1]);
          line = bRead.readLine();
        }
        System.out.println("vertex init done.");
        for (int i = 0; i < nbVertex; i++) {
          System.out.println(vertex[i][0]+","+vertex[i][1]);
        }
        int i = 0;
        while (line != null) {
          info = line.split("[,]",0);
          bridges[i][0] = Integer.parseInt(info[0]);
          bridges[i][1] = Integer.parseInt(info[1]);
          line = bRead.readLine();
          i++;
        }
        System.out.println("\nbridges init done.");
        for (int j = 0; j < 30; j++) {
          System.out.println(bridges[j][0]+","+bridges[j][1]);
        }
        bRead.close();
      }
      catch(IOException e) {
        e.printStackTrace();
      }
    }

    public void paintComponent(Graphics g) {
      super.paintComponent(g);
      g.setColor(Color.WHITE);
      Graphics2D g2 = (Graphics2D) g;
      g2.setStroke(new BasicStroke(40, BasicStroke.CAP_ROUND,BasicStroke.JOIN_MITER));
      // drawing path
      for (int i = 0; i < bridges.length; i++) {
        int x1 = (int)(vertex[bridges[i][0]-1][0]*100);
        int y1 = (int)(vertex[bridges[i][0]-1][1]*100);
        int x2 = (int)(vertex[bridges[i][1]-1][0]*100);
        int y2 = (int)(vertex[bridges[i][1]-1][1]*100);
        g2.drawLine(x1, y1, x2, y2);
      }
    }

    public float[] getPlayerStart() {
      return vertex[0];
    }

  }

  public class Game extends JPanel {
    private Path path;
    private Player player;
    private Key key;

    public Game() {
      path = new Path(20);
      key = new Key(390,420);
      player = new Player((int)(path.getPlayerStart()[0]*100),(int)(path.getPlayerStart()[1]*100),20);

      addKeyListener(new KeyListener() {
        public void keyPressed(KeyEvent e) {
          int keyCode = e.getKeyCode();
          switch (keyCode) {
            case KeyEvent.VK_UP:
              player.moveUp();
              break;
            case KeyEvent.VK_DOWN:
              player.moveDown();
              break;
            case KeyEvent.VK_LEFT:
              player.moveLeft();
              break;
            case KeyEvent.VK_RIGHT:
              player.moveRight();
              break;
          }
        }

        public void keyReleased(KeyEvent e) {
          int keyCode = e.getKeyCode();
          switch (keyCode) {
            case KeyEvent.VK_UP:
            case KeyEvent.VK_DOWN:
              player.setDy(0);
              break;
            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_RIGHT:
              player.setDx(0);
              break;
          }
        }
        
        public void keyTyped(KeyEvent e) {
          // Nothing
        }
      });


    }

    public void paintComponent(Graphics g) {
      super.paintComponent(g);
      g.setColor(new Color(64, 64, 64));
      g.fillRect(0,0,1000,600);
  
      path.paintComponent(g);

      key.paintComponent(g);

      player.paintComponent(g);
    

    }

    public Player getPlayer() {
      return player;
    }

    public Path getPath() {
      return path;
    }
  }

  public Labyrinthe() {
    game = new Game();

    game.setFocusable(true);
    game.requestFocusInWindow();
    
    add(game);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setSize(1000, 600);
 
    Thread t = new Thread(this);
    t.start();

    setVisible(true);
  }

  public void run() { 
    while (running) {
      game.getPlayer().update(game.getPath()); 
      game.repaint();
      try {
        Thread.sleep(20);
      } catch (InterruptedException e) {
        e.printStackTrace();
      }
    }
  }
}
