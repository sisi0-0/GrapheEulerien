package gui;
import java.awt.EventQueue;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

import model.Level;

public class GuiHandler {
  private View window;

  public GuiHandler() {
  }

  public void run() {
    GuiHandler gh = this;
    ArrayList<Level> levels = new ArrayList<>();
    try {
      BufferedReader bufReader = new BufferedReader(new FileReader("src/main/res/levels.txt"));
      String line = bufReader.readLine();
      while (line != null) {
        String[] info = line.split("[,]", 0);
        int id = Integer.parseInt(info[0]);
        int diff = Integer.parseInt(info[1]);
        System.out.println(id + ", " + diff + " added");
        levels.add(new Level(id,diff));
        line = bufReader.readLine();
      }
    } catch (FileNotFoundException e) {
      e.printStackTrace();
    } catch (IOException e) {
      e.printStackTrace();
    }

    EventQueue.invokeLater(
      new Runnable() {
        public void run() {
          window = new View(gh,levels);
          window.setVisible(true);
        }
      });
  }

  public void close() {
    System.exit(0);
  }
}
