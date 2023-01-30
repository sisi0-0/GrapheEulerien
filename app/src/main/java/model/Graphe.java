package model;

import java.util.*;
import java.util.Random;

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
        // genererMatriceRd();
    }

    // methode pour ajouter un nouveau sommet

    // public void addSommet(Sommet<T> sommet) {
    //
    // }

    public void addArrete(int source, int destination, boolean bidirection) {
        this.matrice[source][destination] = 1;
        if (bidirection) {
            this.matrice[destination][source] = 1;
        }
    }

    public boolean checkArrete(int source, int destination) { // pour voir si il existe un chemin entre la source et la
                                                              // destinantion
        return matrice[source][destination] == 1;
    }

    public void genererMatrice() { // pour la generation de la matrice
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

    public void genererMatriceRd() { // pour la generation de la matrice
        Random rd = new Random();
        int tmp;
        for (int i = 0; i < sommets; i++) {
            matrice[i][i] = 0;
            for (int j = i + 1; j < sommets; j++) {
                tmp = rd.nextInt(2);
                matrice[i][j] = tmp;
                matrice[j][i] = tmp;
            }
        }

    }

    public boolean isEulirian() {
        int impaire = 0;
        if (!allConnected())
            return false;

        for (int i = 0; i < sommets; i++) { // on check si le nombre d'arrtes pour chaque sommet est pair ou on trouve 2
                                            // impaires
            if (nbArrte(i) % 2 != 0) {
                impaire++;
            }
            if (impaire > 2) {
                return false;
            }
        }
        return true; // si imapire == 1 -> semi eulerian graphe
    }

    public boolean allConnected() { // pour checké si tous nos sommets sont bien relies entre eux
        boolean[] visite = new boolean[sommets];
        int node = trouveSommetConnecte();

        if (node == -1)
            return true;
        // ------ DFS -------------
        visite = DFS(node, visite);
        for (int i = 0; i < sommets; i++) {
            System.out.println("sommet i " + i + " visite " + visite[i]);
        }

        for (int i = 0; i < sommets; i++) {
            if (visite[i] == false && nbArrte(i) > 0) { // si un sommet n'a pas ete visite et il y'a un chemin retourner
                                                        // faux
                return false;
            }
        }
        return true;
    }

    public int trouveSommetConnecte() {
        for (int i = 0; i < sommets; i++) { // on prend le premier sommet qui n'est pas tout seule
            for (int j = 0; j < sommets; j++) {
                if (matrice[i][j] == 1) {
                    System.out.println("le premier node " + i);
                    return i;
                }
            }
        }
        return -1;
    }

    private boolean[] DFS(int node, boolean[] v) {
        v[node] = true;
        int i = node;
        int compteur = sommets;
        while (compteur < sommets) {
            for (int j = 0; j < sommets; j++) {
                if (checkArrete(i, j) && !v[j]) {
                    v[j] = true;
                    i = j;
                } else {
                    compteur++;
                }

            }
        }
        return v;
    }

    public String trouveChemin(int debut) {
        return "";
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

    public int getNbSommets() {
        return this.sommets;
    }

    public int[][] getMatrice() {
        return this.matrice;
    }

}
