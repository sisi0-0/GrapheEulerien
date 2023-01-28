package model;

import java.util.*;

public class Graphe<T> {
    static int iden;
    private int sommets; // le nombre de sommets
    private int[][] matrice;
    private boolean bidirection; // savoir si le graphe est bidirectionelle ou pas
    private Map<T, List<T>> map = new HashMap<>();

    public Graphe(int sommets) {
        this.sommets = sommets;
        iden++;
        this.matrice = new int[sommets][sommets];
    }

    // methode pour ajouter un nouveau sommet
    public void nvSommet(T s) {
        map.put(s, new LinkedList<T>());
    }

    public void nvArete(T source, T destination, boolean bidirection) {
        if (!map.containsKey(source))
            nvSommet(source);
        if (!map.containsKey(destination))
            nvSommet(destination);
        map.get(source).add(destination);
        if (bidirection == true) {
            map.get(destination).add(source);
        }
    }

    public void createtour() {
        if (this.sommets == 3) {
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (i == j) {
                        matrice[i][j] = 0;
                    } else {
                        matrice[i][j] = 1;
                    }
                }
            }
        }
        if (this.sommets == 4) {

        }
    }

    public boolean isEulirian() {
        int impaire = 0;
        int somme;
        if (!allConnected())
            return false;

        for (int i = 0; i < sommets; i++) {
            somme = 0;
            for (int j = 0; j < sommets; j++) {
                if (matrice[i][j] == 1) {
                    somme++;
                }
            }
            if (somme % 2 != 0) {
                impaire++;
            }
            if (impaire > 2) {
                return false;
            }
        }
        return true;
    }

    public boolean allConnected() {
        return false;
    }

    public String[] cheminPossible(int id) {
        return new String[1];
    }

    public void nbAretes(boolean bidirection) {
        int count = 0;
        for (T v : map.keySet()) {
            count = count + map.get(v).size();
        }
        if (bidirection == true) {
            count = count / 2;
        }
        System.out.println("le nombre d'aretes: " + count);
    }

    // s == source et d = destination
    public void containsArete(T s, T d) {
        if (map.get(s).contains(d)) {
            System.out.println("Le graphe a une arete entre  " + s + " et " + d + ".");
        } else {
            System.out.println("y a pas d'arete entre " + s + " et " + d + ".");
        }
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        // foreach loop that iterates over the keys
        for (T v : map.keySet()) {
            builder.append(v.toString() + ": ");
            // foreach loop for getting the vertices
            for (T w : map.get(v)) {
                builder.append(w.toString() + " ");
            }
            builder.append("\n");
        }
        return (builder.toString());
    }

    public Graphe<T> genGraphe() {
        // creating an object of the Graph class
        Graphe<Integer> graph = new Graphe<Integer>(3);
        // adding edges to the graph
        graph.nvArete(0, 1, true);
        graph.nvArete(0, 4, true);
        graph.nvArete(1, 2, true);
        graph.nvArete(1, 3, true);
        graph.nvArete(1, 4, true);
        graph.nvArete(2, 3, true);
        graph.nvArete(2, 4, true);
        graph.nvArete(3, 0, true);
        graph.nvArete(2, 0, true);

        System.out.println("liste adjacente :\n" + graph.toString());

        graph.nbAretes(true);
        // checks whether an edge is present or not between the two specified vertices
        graph.containsArete(3, 4);
        graph.containsArete(2, 4);
        return null;
    }
}
