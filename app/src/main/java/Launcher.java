import gui.GuiHandler;
import model.Graphe;

public class Launcher {
  public static void main(String[] args) {
    new GuiHandler().run();
    Graphe<Integer> g = new Graphe<>(3);
    g.genGraphe();
  }
}
