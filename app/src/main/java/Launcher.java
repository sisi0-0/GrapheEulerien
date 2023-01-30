import gui.GuiHandler;
import model.Graphe;
import gui.Sommet;
public class Launcher {
  public static void main(String[] args) {
    new GuiHandler().run();
    Graphe<Integer> g = new Graphe<>(4);
    System.out.println(g.toString());
  }
}
