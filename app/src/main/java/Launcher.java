import java.util.LinkedList;

import gui.GuiHandler;
import model.Graphe;
	
public class Launcher {
	  public static void main(String[] args) {
	    new GuiHandler().run();
	  
	   int [][]matrice={{0,0,0,0,0,0,0}, {0,0,1,1,0,0,0},{0,0,1,0,2,0,0},{0,1,1,0,0,1,0},{0,0,0,1,0,0,1},{0,0,0,0,0,0,1},{0,0,0,1,0,0,0}};
	   Graphe graphe=new Graphe(matrice);
	   LinkedList<Integer>path=graphe.findEulerianPathDG();
	   
	   //graphe.afficheTab(graphe.in);
	   //graphe.afficheTab(graphe.out);
	   System.out.println(graphe.edges);
	   for (int i : path){
	    System.out.print(i+"->" );
	   }
	   System.out.println();
	 }
}

		
