package gui;
import java.awt.EventQueue;

public class GuiHandler {
  private View window;

  public GuiHandler() {
  }

  public void run() {
    GuiHandler gh = this;
    EventQueue.invokeLater(
      new Runnable() {
        public void run() {
          window = new View(gh);
          window.setVisible(true);
        }
      });
  }

  public void close() {
    System.exit(0);
  }
}
