package main.java;

public class Graphe {
    static int iden;
    private int sommets;
    private int[][] matrice;

    public Graphe(int sommets) {
        this.sommets = sommets;
        iden++;
        this.matrice = new int[sommets][sommets];
    }

    public void createtour() {

    }

}
