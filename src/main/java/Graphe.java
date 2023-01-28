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

    // public String[] cheminPossible(int id) {
    //
    // }

}
