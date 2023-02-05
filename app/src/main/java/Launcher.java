import gui.GuiHandler;
import model.Graphe;
import gui.SommetG;

public class Launcher {
  public static void main(String[] args) {
    // new GuiHandler().run();
    Graphe g = new Graphe(5, true);
    System.out.println(g.toString());
    // System.out.println(g.allConnected());
    System.out.println("est eulerian " + g.isEulirian());

  }
}
