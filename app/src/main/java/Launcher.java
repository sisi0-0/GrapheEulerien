import gui.GuiHandler;
import model.hamiltongame.GrapheHamiltonien;

public class Launcher {
  public static void main(String[] args) {
    new GuiHandler().run();

    GrapheHamiltonien test = new GrapheHamiltonien(1);
    System.out.println(test.toString());
  }
}
