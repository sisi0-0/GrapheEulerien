package main.java;

import java.awt.EventQueue;
import main.java.gui.Window;

public class GuiHandler {
  private Window window;

  public GuiHandler() {
  }

  public void run() {
    GuiHandler gh = this;
    EventQueue.invokeLater(
      new Runnable() {
        public void run() {
          window = new Window(gh);
          window.setVisible(true);
        }
      });
  }

  public void close() {
    System.exit(1);
  }
}
