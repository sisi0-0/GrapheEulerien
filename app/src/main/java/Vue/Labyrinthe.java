package Vue;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.KeyEvent;
import java.awt.*;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import Abstrait.GuiHandler;
import Controller.ViewController;
import Vue.Labyrinthe.Path.Vertex;
import Controller.ViewController;
import Abstrait.Abstract;

public class Labyrinthe extends JFrame implements Runnable {
  private Game game;
  private ViewController view;
  private boolean running = true;

  public class Player extends JPanel { // Classe interne Player -> représente le cercle que contrôle le joueur
    int x, y, radius;
    Vertex currentVertex = null;
    int dx = 0,
        dy = 0;

    public Player(int x, int y, int radius) {
      this.x = x;
      this.y = y;
      this.radius = radius;
    }

    public void moveUp() {
      dy = -1;
    }

    public void moveDown() {
      dy = +1;
    }

    public void moveLeft() {
      dx = -1;
    }

    public void moveRight() {
      dx = +1;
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
      path.paintImmediately(0, 0, path.getWidth(), path.getHeight());
      path.paintComponent(pathImage.getGraphics());
      int color = pathImage.getRGB((x + dx * 2), (y + dy * 2));
      if (color == Abstract.appColorDark.getRGB() || color == Color.RED.getRGB()) {
        x -= dx;
        y -= dy;
      }
      if (color == Color.GREEN.getRGB()) {
        currentVertex = path.getClosestVertex(x, y);
        currentVertex.playerCrossing();
      }
      if (currentVertex.isPlayerCrossing() && color == Abstract.appColorLight.getRGB()) {
        currentVertex.cross();
        path.setLast(currentVertex);
      }
      if (path.lastVertex()) {
        path.getPlayerStart().setColor(Color.BLUE);
      }
      if (color == Color.BLUE.getRGB()) {
        path.finish();
      }

    }

    public void paintComponent(Graphics g) {
      super.paintComponent(g);
      g.setColor(Abstract.appColorDark);
      Graphics2D g2 = (Graphics2D) g;
      g2.setStroke(new BasicStroke(18, BasicStroke.CAP_ROUND, BasicStroke.JOIN_MITER));
      // g2.drawLine(x, y, (1000 / 2), (600 / 2)-10);

      g.setColor(Color.BLUE);
      drawCenteredCircle(g, x, y, 15);
    }

    public void drawCenteredCircle(Graphics g, int x, int y, int r) {
      x = x - (r / 2);
      y = y - (r / 2);

      g.fillOval(x, y, r, r);
    }
  }

  public class Path extends JPanel { // Classe interne Path -> représente le chemin par lequel le joueur peut passer.
    int[][] bridges; // tableau de taille int[x][2] qui indique 2 points reliés. Par exemple,
                     // bridge[0][0] : 1 et bridge[0][1] : 2 donc il existe une liaison entre
                     // vertex[0] et vertex[1].
    Vertex[] vertexG;
    boolean end = false;
    Vertex last;
    int nbCrossed = 0;
    int currentLevel;

    public class Vertex extends JPanel { // Classe interne de Path qui représentera les sommets à traverser
      int key;
      private int x, y;
      public boolean isCrossed, isPlayerCrossing;
      public Color color;

      public Vertex(int x, int y, int key) {
        this.x = x;
        this.y = y;
        this.key = key;
        isCrossed = false;
        isPlayerCrossing = false;
        color = Color.GREEN;
      }

      public void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(color);

        drawCenteredCircle(g, x, y, 50);

        g.setColor(Color.BLACK);

        // g.drawString(Integer.toString(key), x-5, y);

      }

      public void drawCenteredCircle(Graphics g, int x, int y, int r) {
        x = x - (r / 2);
        y = y - (r / 2);

        g.fillOval(x, y, r, r);
      }

      public void cross() {
        isCrossed = true;
        isPlayerCrossing = false;
        color = Color.RED;
        nbCrossed++;
        repaint();
      }

      public int getX() {
        return x;
      }

      public int getY() {
        return y;
      }

      public void playerCrossing() {
        color = Color.YELLOW;
        isPlayerCrossing = true;
      }

      public boolean isPlayerCrossing() {
        return isPlayerCrossing;
      }

      public void uncross() {
        isCrossed = false;
        isPlayerCrossing = false;
        color = Color.GREEN;
        nbCrossed--;
        repaint();
      }

      public void setColor(Color color) {
        this.color = color;
      }

      public Color getColor() {
        return color;
      }

      public String toString() {
        return "vertex : " + key + "; " + x + "," + y + "crossed? = " + isCrossed;
      }
    }

    public Path(int level) { // L'initialisation du chemin se fait à partir d'un fichier contenant les
                             // coordonnées de tous les sommets
      last = null;
      currentLevel = level;
      int nbVertex;
      setBackground(Abstract.appColorDark);
      setBounds(0, 0, 1000, 600);
      requestFocus();
      try {
        BufferedReader bRead = new BufferedReader(new FileReader("src/main/res/labyrintheCoords" + level + ".txt"));
        String line = bRead.readLine();
        nbVertex = Integer.parseInt(line);
        vertexG = new Vertex[nbVertex];
        line = bRead.readLine();
        String[] info;
        for (int i = 0; i < nbVertex; i++) {
          info = line.split("[,]", 0);
          int x = (int) (Float.parseFloat(info[0]) * 100);
          int y = (int) (Float.parseFloat(info[1]) * 100);
          Vertex v = new Vertex(x, y, i);
          vertexG[i] = v;
          System.out.println(v.toString());
          line = bRead.readLine();
        }

        int i = 0;
        int nbBridges = Integer.parseInt(line);
        bridges = new int[nbBridges][2];
        line = bRead.readLine();
        while (line != null) {
          info = line.split("[,]", 0);
          bridges[i][0] = Integer.parseInt(info[0]);
          bridges[i][1] = Integer.parseInt(info[1]);
          line = bRead.readLine();
          i++;
        }
        System.out.println("\nbridges init done.");
        for (int j = 0; j < nbBridges; j++) {
          System.out.println(bridges[j][0] + "," + bridges[j][1]);
        }
        bRead.close();
      } catch (IOException e) {
        e.printStackTrace();
      }
    }

    public void finish() {
      end = true;
    }

    public boolean end() {
      return end;
    }

    public boolean lastVertex() {
      return nbCrossed == vertexG.length;
    }

    public void paintComponent(Graphics g) {
      super.paintComponent(g);
      g.setColor(Abstract.appColorLight);
      g.setFont(new Font("Courier", Font.PLAIN, 20));
      g.drawString("R pour recommencer.", 20, 20);
      g.drawString("fleches pour se déplacer", 20, 50);
      g.drawString("U pour annuler le dernier vertex", 20, 80);
      Graphics2D g2 = (Graphics2D) g;
      g2.setStroke(new BasicStroke(18, BasicStroke.CAP_ROUND, BasicStroke.JOIN_MITER));
      // drawing path
      int x1, y1, x2, y2;
      for (int i = 0; i < bridges.length; i++) {
        x1 = (int) (vertexG[bridges[i][0] - 1].getX());
        y1 = (int) (vertexG[bridges[i][0] - 1].getY());
        if (currentLevel == 1) {
          x2 = (int) (vertexG[bridges[i][1] - 1].getX()) + 10;
          y2 = (int) (vertexG[bridges[i][1] - 1].getY()) + 10;
        } else {
          x2 = (int) (vertexG[bridges[i][1] - 1].getX());
          y2 = (int) (vertexG[bridges[i][1] - 1].getY());
        }
        g2.drawLine(x1, y1, x2, y2);
      }

      for (Vertex e : vertexG) {
        e.paintComponent(g);
      }
    }

    public Vertex getPlayerStart() {
      return vertexG[0];
    }

    public Vertex getClosestVertex(int x, int y) { // TODO resoudre algo
      Vertex closest = null;
      double minDistance = 1000;
      System.out.println("checking vertex");

      for (Vertex v : vertexG) {
        double distance = Math.sqrt(Math.pow(v.getX() - x, 2) + Math.pow(v.getY() - y, 2));
        if (distance < minDistance) {
          minDistance = distance;
          closest = v;
        }
      }
      if (closest != null) {
        System.out.println(closest.getX() + "," + closest.getY());
        return closest;
      } else {
        return null;
      }
    }

    public void setLast(Vertex g) {
      last = g;
    }

    public void undo() {
      last.uncross();
    }

  }

  public class Game extends JPanel {
    private Path path;
    private Player player;
    int currentLevel;

    public Game() {
      currentLevel = 1;
      path = new Path(currentLevel);
      player = new Player((int) (path.getPlayerStart().getX()), (int) (path.getPlayerStart().getY()), 20);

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
            case KeyEvent.VK_U:
              path.undo();
              break;
            case KeyEvent.VK_R:
              reset();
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
      g.fillRect(0, 0, 1000, 600);

      path.paintComponent(g);

      player.paintComponent(g);

    }

    public void reset() {
      path = new Path(currentLevel);
      player = new Player((int) (path.getPlayerStart().getX()), (int) (path.getPlayerStart().getY()), 20);
    }

    public Player getPlayer() {
      return player;
    }

    public Path getPath() {
      return path;
    }

    public int getCurrentLevel() {
      return currentLevel;
    }

    public void nextLevel() {
      currentLevel++;
    }
  }

  public Labyrinthe(ViewController view) {
    game = new Game();
    this.view = view;
    game.setFocusable(true);
    game.requestFocusInWindow();

    add(game);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setSize(1000, 600);

    Thread t = new Thread(this);
    t.start();

    setVisible(true);
  }

  public void retour() {
    removeAll();
    setVisible(false);
    view.goToMenu();
  }

  public void run() {
    while (running) {
      game.getPlayer().update(game.getPath());
      game.repaint();
      if (game.getPath().end() && game.getCurrentLevel() == 3) {
        JOptionPane.showMessageDialog(null, "Bravo vous avez reussi");
        running = false;
        retour();
      } else if (game.getPath().end()) {
        game.nextLevel();
        game.reset();
      }
      try {
        Thread.sleep(20);
      } catch (InterruptedException e) {
        e.printStackTrace();
      }
    }
  }
}