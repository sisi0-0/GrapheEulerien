package model.hamiltongame;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Random;


public class GrapheHamiltonien {
    private int iden;
    private int nbSommets, nbWords;
    private LinkedList<Word> words; // liste des mots que l'utilisateur doit deviner
    private LinkedList<SommetHamiltonien> sommets;
    private int[][] matrice;

    public GrapheHamiltonien(int iden) {
      this.iden = iden;
      sommets = new LinkedList<>();
      words = new LinkedList<>();
      try {
        // on compte le nb de sommets
        // déjà on importe le fichier où est stocké le graphe
        String path = "src/main/res/hamiltonlvl"+ iden +".txt";
        System.out.println(path);
        try (BufferedReader bufReader = new BufferedReader(new FileReader(path))) {
          String line = bufReader.readLine(); // la premiere ligne est le nb de sommets
          nbSommets = Integer.parseInt(line);
          System.out.println(nbSommets);
          // le nombre de sommets est initialisé
          // on peut initialiser la matrice :
          line = bufReader.readLine();
          this.matrice = new int[nbSommets+1][nbSommets+1];
          int ligne = 0, colonne = 0;
          for (int i = 0; i < line.length(); i++) {
            if (line.charAt(i) == '/') {
              colonne = 0;
              ligne++;
            } else {
              this.matrice[ligne][colonne] = Integer.parseInt(String.valueOf(line.charAt(i)));
              colonne++;
            }
          }
          // on initialise maintenant la liste des sommets :
          line = bufReader.readLine();
          nbWords = Integer.parseInt(line);
          line = bufReader.readLine();
          String info[] = line.split("[,]", 0);
          for (String c : info) {
            sommets.add(new SommetHamiltonien(c.charAt(0)));
          }
          line = bufReader.readLine();
          for (int i = 0; i < nbWords ; i++) {
            System.out.println(line);
            words.add(new Word(line));
            line = bufReader.readLine();
          }
        }

      } catch (NumberFormatException | IOException e) {
        e.printStackTrace();
      }
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < nbSommets; i++) {
            for (int j = 0; j < nbSommets; j++) {
                builder.append(matrice[i][j] + " ");
            }
            builder.append("\n");
        }
        builder.append("\n");
        for (int i = 0; i < nbSommets; i++) {
          builder.append(sommets.get(i).getLettre());
        }
        builder.append("\n");
        for (int i = 0; i < words.size(); i++) {
          builder.append(words.get(i).getContent());
          builder.append("\n");
        }
        return (builder.toString());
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
        int tmp;
        for (int i = 0; i < nbSommets; i++) {
          matrice[i][i] = 0;
          for (int j = i + 1; j < nbSommets; j++) {
              tmp = rd.nextInt(2);
              matrice[i][j] = tmp;
              matrice[j][i] = tmp;
          }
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

    public int getNumberOfWordsToGuess() {
      return words.size();
    }

    public int[][] getSommetsCoordinates() {
        String path = "src/main/res/hamiltonlvl"+ this.iden +".txt";
        int [][] res = new int[nbSommets][2];
        try {
            try (BufferedReader bufReader = new BufferedReader(new FileReader(path))) {
              String line = bufReader.readLine();
              for (int i = 0; i < nbWords+4; i++) {
                  line = bufReader.readLine();
                  System.out.println(line);
              }
              for (int j = 0; j < nbSommets; j++) {
                  String info[] = line.split("[,]",0);
                  res[j][0] = Integer.parseInt(info[0]);
                  res[j][1] = Integer.parseInt(info[1]);
                  line = bufReader.readLine();
              }
            } catch (NumberFormatException e) {
              e.printStackTrace();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return res;
    }

    public SommetHamiltonien getSommetAt(int i) {
        return sommets.get(i);
    }

    public LinkedList<Word> getWords() {
        return words;
    }

}
