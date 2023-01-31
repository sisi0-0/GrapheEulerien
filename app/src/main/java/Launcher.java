import gui.GuiHandler;
import model.Graphe;
import gui.Sommet;
import gui.SommetG;

public class Launcher {
  public static void main(String[] args) {
    new GuiHandler().run();
    Graphe<SommetG> g = new Graphe<>(5);
    System.out.println(g.toString());
    System.out.println(g.allConnected());
    System.out.println(g.isEulirian());

  }
}
