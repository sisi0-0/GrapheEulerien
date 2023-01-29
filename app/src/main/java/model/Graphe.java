package model;

import java.util.*;

public class Graphe<T> {
    static int iden;
    private int sommets; // le nombre de sommets
    private int[][] matrice;
    private boolean bidirection; // savoir si le graphe est bidirectionelle ou pas
    // private Map<Sommet<T>, List<Sommet<T>>> map = new HashMap<>();

    public Graphe(int sommets) {
        this.sommets = sommets;
        iden++;
        this.matrice = new int[sommets][sommets];
        bidirection = true;
        genererMatrice();
    }

    // methode pour ajouter un nouveau sommet

    public void addSommet(Sommet<T> sommet) {

    }

    public void addArrete(int source, int destination, boolean bidirection) {
        this.matrice[source][destination] = 1;
        if (bidirection) {
            this.matrice[destination][source] = 1;
        }
    }

    public boolean checkArrete(int source, int destination) {
        return matrice[source][destination] == 1;
    }

    private void genererMatrice() {
        for (int i = 0; i < sommets; i++) {
            matrice[i][i] = 0;
            for (int j = i + 1; j < sommets; j++) {
                matrice[i][j] = 1;
                matrice[j][i] = 1;
            }
        }
        if (this.sommets == 4) {
            matrice[0][2] = 0;
            matrice[2][0] = 0;
            matrice[1][3] = 0;
            matrice[3][1] = 0;
        }
    }

    public boolean isEulirian() {
        int impaire = 0;
        if (!allConnected())
            return false;

        for (int i = 0; i < sommets; i++) {
            if (nbArrte(i) % 2 != 0) {
                impaire++;
            }
            if (impaire > 2) {
                return false;
            }
        }
        return true;
    }

    public boolean allConnected() {
        return true;
    }

    public int nbArrte(int source) {
        int somme = 0;
        for (int j = 0; j < sommets; j++) {
            somme = somme + matrice[source][j];
        }
        return somme;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < sommets; i++) {
            for (int j = 0; j < sommets; j++) {
                builder.append(matrice[i][j] + " ");
            }
            builder.append("\n");
        }
        return (builder.toString());
    }

}
