package gui;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class Labyrinthe extends JFrame implements Runnable{
  private JPanel panel;
  private int x = 200;
  private int y = 200;
  private int dx = 0;
  private int dy = 0;
  private boolean running = true;

  public Labyrinthe() {
        panel = new JPanel() {
      public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.BLUE);
        g.fillRect(x, y, 20, 20);
      }
    };

    panel.addKeyListener(new KeyListener() {
      public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();
        switch (keyCode) {
          case KeyEvent.VK_UP:
            dy = -5;
            break;
          case KeyEvent.VK_DOWN:
            dy = 5;
            break;
          case KeyEvent.VK_LEFT:
            dx = -5;
            break;
          case KeyEvent.VK_RIGHT:
            dx = 5;
            break;
        }
      }

      public void keyReleased(KeyEvent e) {
        int keyCode = e.getKeyCode();
        switch (keyCode) {
          case KeyEvent.VK_UP:
          case KeyEvent.VK_DOWN:
            dy = 0;
            break;
          case KeyEvent.VK_LEFT:
          case KeyEvent.VK_RIGHT:
            dx = 0;
            break;
        }
      }

      public void keyTyped(KeyEvent e) {
      }
    });

    panel.setFocusable(true);
    panel.requestFocusInWindow();

    add(panel);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setSize(1000, 600);
    setVisible(true);

    Thread t = new Thread(this);
    t.start();
  }

  public void run() {
    while (running) {
      x += dx;
      y += dy;
      if (x < 0) {
        x = 0;
      } else if (x > panel.getWidth()-20) {
        x = panel.getWidth()-20;
      }
      if (y < 0) {
        y = 0;
      } else if (y > panel.getHeight()-20) {
        y = panel.getHeight()-20;
      }
      panel.repaint();
      try {
        Thread.sleep(20);
      } catch (InterruptedException e) {
        e.printStackTrace();
      }
    }
  }
}