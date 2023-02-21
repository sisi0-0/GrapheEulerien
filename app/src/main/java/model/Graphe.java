package model;

import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.Stack;

public class Graphe {
    static int iden;
    private int nbSommets; // le nombre de sommets
    private int[][] matrice;
    private boolean oriente; // savoir si le graphe est orienté ou pas
    private int in[];
    // List<Integer> in;

    public Graphe(int nbSommets, boolean oriente) {
        this.nbSommets = nbSommets;
        iden++;
        this.matrice = new int[nbSommets][nbSommets];
        this.oriente = oriente;
        if (oriente)
            in = new int[nbSommets];
        genererMatriceRd();
        // while (isEulirian() == -1) {
        // genererMatriceRd();
        // }
    }

    public Graphe(int nbSommets, boolean oriente, String m) {
        this.nbSommets = nbSommets;
        this.matrice = new int[nbSommets][nbSommets];
        this.oriente = oriente;
        if (oriente)
            in = new int[nbSommets];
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

    public void addArrete(int source, int destination, boolean oriente) {
        this.matrice[source][destination] = 1;
        in[destination] += 1;
        if (!oriente) {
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
                if (oriente) {
                    direction = rd.nextInt(2);
                    if (direction == 1) {
                        matrice[i][j] = tmp;
                        matrice[j][i] = 1 - tmp;
                        in[j] += tmp;
                        in[i] += 1 - tmp;
                    } else {
                        matrice[i][j] = 1 - tmp;
                        matrice[j][i] = tmp;
                        in[i] += tmp;
                        in[j] += 1 - tmp;
                    }
                } else {
                    matrice[i][j] = tmp;
                    matrice[j][i] = tmp;
                }
            }
        }

    }

    public void printIn() {
        for (int i = 0; i < nbSommets; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        for (int i = 0; i < nbSommets; i++) {
            System.out.print(in[i] + " ");
        }
    }

    public int isEulirian() {
        if (!allConnected())
            return -1; // faux
        if (!oriente) {
            int impaire = 0;
            for (int i = 0; i < nbSommets; i++) { // on check si le nombre d'arrtes pour chaque sommet est pair ou on
                                                  // trouve impaires
                if (nbArete(i) % 2 != 0)
                    impaire++;
                if (impaire > 2)
                    return -1;
            }
            if (impaire == 2)
                return 1; // y'a 2 sommets avec nb impair d'aretes
            return 0; // tous impaire
        } else {
            // le graphe est orienté
            // a. At most one vertex in the graph has `out-degree = 1 + in-degree`.
            // b. At most one vertex in the graph has `in-degree = 1 + out-degree`.
            // c. Rest all vertices have `in-degree == out-degree`.
            boolean x = false, y = false;
            for (int i = 0; i < nbSommets; i++) {
                int out_degree = nbArete(i);
                int in_degree = in[i];

                if (out_degree != in_degree) {
                    if (!x && out_degree - in_degree == 1) {
                        x = true;
                    } else if (!y && in_degree - out_degree == 1) {
                        y = true;
                    } else {
                        return -1;
                    }
                }
            }
            return 0; // grape orienté eulerien
        }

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

    private void DFS(int node, boolean[] v) { // Depth First Search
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
        return oriente;
    }

    // public static void main(String[] args) {
    // Graphe g = new Graphe(5, true);
    // System.out.println(g.toString()); // la matrice
    // g.addArrete(0, 2, true);
    // g.addArrete(2, 3, true);
    // g.addArrete(3, 1, true);
    // g.addArrete(1, 0, true);
    // g.addArrete(4, 0, true);
    // System.out.println(g.toString());
    // g.printIn();
    // System.out.println(g.isEulirian());
    //
    // }

}
