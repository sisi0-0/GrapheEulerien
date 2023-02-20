package gui;
import java.awt.EventQueue;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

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
