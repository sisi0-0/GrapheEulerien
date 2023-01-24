package gui;
import java.awt.EventQueue;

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
    System.exit(0);
  }
}
