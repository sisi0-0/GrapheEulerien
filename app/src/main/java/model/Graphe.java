package model;

import java.util.LinkedList;
import java.util.Random;
import java.util.Stack;

public class Graphe {
    static int iden;
    private int nbSommets; // le nombre de sommets
    private int[][] matrice;
    private boolean bidirection; // savoir si le graphe est bidirectionelle ou pas
    // private Map<Sommet<T>, List<Sommet<T>>> map = new HashMap<>();e

    public Graphe(int nbSommets, boolean bidirection) {
        this.nbSommets = nbSommets;
        iden++;
        this.matrice = new int[nbSommets][nbSommets];
        this.bidirection = bidirection;
        genererMatriceRd();
        while (isEulirian() == -1) {
            genererMatriceRd();
        }
    }

    public Graphe(int nbSommets, boolean bidirection, String m) {
        this.nbSommets = nbSommets;
        this.matrice = new int[nbSommets][nbSommets];
        this.bidirection = bidirection;
        int ligne = 0, colonne = 0;
        for (int i = 0; i < m.length(); i++) {
            if (m.charAt(i) == '/') {
                colonne = 0;
                ligne++;
            } else {
                this.matrice[ligne][colonne] = Integer.parseInt(String.valueOf(m.charAt(i)));
                colonne++;
            }
        }

    }

    // methode pour ajouter un nouveau sommet

    // public void addSommet(Sommet<T> sommet) {
    //
    // }
    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < nbSommets; i++) {
            for (int j = 0; j < nbSommets; j++) {
                builder.append(matrice[i][j] + " ");
            }
            builder.append("\n");
        }
        return (builder.toString());
    }

    public void addArrete(int source, int destination, boolean bidirection) {
        this.matrice[source][destination] = 1;
        if (bidirection) {
            this.matrice[destination][source] = 1;
        }
    }

    public int nbArete(int source) {
        int somme = 0;
        for (int j = 0; j < nbSommets; j++) {
            somme = somme + matrice[source][j];
        }
        return somme;
    }

    public boolean checkArrete(int source, int destination) { // pour voir si il existe un chemin entre la source et la
                                                              // destinantion
        return matrice[source][destination] == 1;
    }

    public void genererMatrice() { // pour la generation de la matrice
        for (int i = 0; i < nbSommets; i++) {
            matrice[i][i] = 0;
            for (int j = i + 1; j < nbSommets; j++) {
                matrice[i][j] = 1;
                matrice[j][i] = 1;
            }
        }
        if (this.nbSommets == 4) {
            matrice[0][2] = 0;
            matrice[2][0] = 0;
            matrice[1][3] = 0;
            matrice[3][1] = 0;
        }
    }

    public void genererMatriceRd() { // pour la generation de la matrice
        Random rd = new Random();
        int tmp, direction = 0;
        for (int i = 0; i < nbSommets; i++) {
            matrice[i][i] = 0;
            for (int j = i + 1; j < nbSommets; j++) {
                tmp = rd.nextInt(2);
                if (!bidirection) {
                    direction = rd.nextInt(2);
                    if (direction == 1) {
                        matrice[i][j] = tmp;
                        matrice[j][i] = 1 - tmp;
                    } else {
                        matrice[i][j] = 1 - tmp;
                        matrice[j][i] = tmp;
                    }
                } else {
                    matrice[i][j] = tmp;
                    matrice[j][i] = tmp;
                }
            }
        }

    }

    public int isEulirian() {
        int impaire = 0;
        if (!allConnected())
            return -1; // faux

        for (int i = 0; i < nbSommets; i++) { // on check si le nombre d'arrtes pour chaque sommet est pair ou on trouv
                                              //
                                              // impaires
            if (nbArete(i) % 2 != 0) {
                impaire++;
            }
            if (impaire > 2) {
                return -1;
            }
        }
        if (impaire == 2) {
            return 1; // y'a 2 sommets avec nb impair d'aretes
        }
        return 0; // tous impaire
    }

    public boolean allConnected() { // pour checké si tous nos sommets sont bien relies entre eux
        boolean[] visite = new boolean[nbSommets];
        int node = trouveSommetConnecte();

        if (node == -1)
            return true;
        // ------ DFS -------------
        DFS(node, visite);
        for (int i = 0; i < nbSommets; i++) {
            System.out.println("sommet i " + i + " visite " + visite[i]);
        }

        for (int i = 0; i < nbSommets; i++) {
            if (!visite[i]) { // si un sommet n'a pas ete visite et il y'a un chemin retourner
                // && nbArete(i) > 0
                // faux
                return false;
            }
        }
        return true;
    }

    private int trouveSommetConnecte() {
        for (int i = 0; i < nbSommets; i++) { // on prend le premier sommet qui n'est pas tout seule
            for (int j = 0; j < nbSommets; j++) {
                if (matrice[i][j] == 1) {
                    System.out.println("le premier node " + i);
                    return i;
                }
            }
        }
        return -1;
    }

    private void DFS(int node, boolean[] v) {
        v[node] = true;
        for (int j = 0; j < nbSommets; j++) {
            if (j != node && checkArrete(node, j) && !v[j]) {
                DFS(j, v);
            }
        }
    }

    public LinkedList<Integer> trouveCheminEulerian() {
        Stack<Integer> pile = new Stack<>();
        LinkedList<Integer> path = new LinkedList<>();
        int[][] mat = getMatrice();
        int courant = 0;
        if (isEulirian() == 1) { // si ils ne sont pas tous pairs on recherche le premier un nombre imapire
            System.out.println("impaaair");
            for (int s = 0; s < nbSommets; s++) {
                if (nbArete(s) % 2 != 0) {
                    courant = s;
                    break;
                }
            }
        }
        while (!pile.isEmpty() || nbArete(courant) != 0) {
            if (nbArete(courant) == 0) {
                path.add(courant);
                courant = pile.pop();
            } else {
                for (int i = 0; i < nbSommets; i++) {
                    if (checkArrete(courant, i)) {
                        pile.add(courant);
                        matrice[courant][i] = 0;
                        matrice[i][courant] = 0;
                        courant = i;
                        break;
                    }
                }
            }
        }
        for (int ele : path)
            System.out.print(ele + " -> ");
        System.out.println(courant);
        matrice = mat;
        System.out.println(this.toString());
        return path;

    }

    public int getNbSommets() {
        return this.nbSommets;
    }

    // public int[][] getMatrice() {
    // return this.matrice;
    // }

    public int[][] getMatrice() {
        int[][] mat = new int[nbSommets][nbSommets];
        for (int i = 0; i < nbSommets; i++) {
            for (int j = 0; j < nbSommets; j++) {
                mat[i][j] = matrice[i][j];
            }
        }
        return mat;
    }

    public String getMatriceStr() {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < nbSommets; i++) {
            for (int j = 0; j < nbSommets; j++) {
                builder.append(matrice[i][j] + ",");
            }
            builder.append("/");
        }
        return (builder.toString());
    }

    public boolean isOriented() {
        return !bidirection;
    }

}
