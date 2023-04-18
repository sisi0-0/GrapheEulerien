package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.PriorityQueue;

public class Court {
    private Player p;
    private Graphe graphe;
    private int depart;
    private boolean[][] matriceAretes;
    private LinkedList<Integer> sauv; // pour sauvegarder chaque mouvement du joueur
    private int mode, nbSommet, gra;

    public int[][] graphWeight;
    private int[] dist;// pour enregistrer les distances , puis la plus courte est à l'inidice de end
    private boolean[] visited;//
    private int start, end;
    Database database;
    String difficulteFile;
    String positionFile;

    public Court(boolean bidirection, Database data, int mode, char niveau, int gra) {
        // this.players = new LinkedList<>();
        setDifficultePosi(niveau);
        this.gra = gra;
        database = data;
        String pseudo = data.getUserInfo().get("pseudo") != null ? data.getUserInfo().get("pseudo") : "Player";
        String id = data.getUserInfo().get("id") != null ? data.getUserInfo().get("id") : "0";
        String scr = data.getUserInfo().get("nbr_indice") != null ? data.getUserInfo().get("nbr_indice") : "100";
        // String gData; = data.getGraphByGraphID(difficulte, gra)
        p = new Player(Integer.parseInt(id), pseudo, this);
        p.setScore(Integer.parseInt(scr));

        // -------Recupe les matrices et les positions des bons fichiers -------
        ArrayList<String> gMatrices = Database.readFile(difficulteFile);
        System.out.println("mmmmmmm" + gMatrices.size());

        // il faut une condition si gra > nbde graphe dans le fichier ...

        // -------- avec stringToMatrice on a la matrice et nbSommet------

        this.graphe = new Graphe(bidirection, gMatrices.get(gra));
        nbSommet = this.graphe.getNbSommets();

        this.mode = mode;
        this.matriceAretes = new boolean[nbSommet][nbSommet];
        this.depart = -1;
        this.sauv = new LinkedList<>();
        this.graphWeight = grapheWeight();
        longestPath();
        this.start =0;
        this.end =1;
        // int [] pathL = longestPath();
        // start = pathL[0];
        // end = pathL[1] ;
        // this.start =0;
        // this.end =nbSommet-1;
    }


   private void longestPath() {
        int n = graphe.getNbSommets() ;
        boolean oriente = graphe.isOriented();
        int [] distance = new int[n];
        int [] prev = new int[n];
            for(int i = 0 ; i<n ; i++) {
                for(int j = 0 ; j<n ; j++) {
                    if(!getGraphe().checkArrete(i, j)) {
                        this.start = i;
                        this.end = j;
                        break;
                    }
                }
            }
        // Arrays.fill(distance, Integer.MIN_VALUE);
        // PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.comparingInt(i -> -distance[i]));
        // pq.add(0);
        // distance[0] = 0;
        // while (!pq.isEmpty()) {
        //     int u = pq.poll();
        //     for (int v = 0; v < n; v++) {
        //         if (v != u && graphWeight[u][v] > 0 && distance[u] + graphWeight[u][v] > distance[v]) {
        //             distance[v] = distance[u] + graphWeight[u][v];
        //             prev[v] = u;
        //             pq.add(v);
        //         }
        //     }
        // }
        // int maxdistance = Integer.MIN_VALUE;
        // int[] longestPath = new int[2];
        // for (int i = 0; i < n; i++) {
        //     for (int j = i + 1; j < n; j++) {
        //         if (graphWeight[i][j] == 0 && distance[i] != Integer.MIN_VALUE && distance[j] != Integer.MIN_VALUE && distance[i] + distance[j] + graphWeight[i][j] > maxdistance) {
        //             maxdistance = distance[i] + distance[j] + graphWeight[i][j];
        //             longestPath[0] = i;
        //             longestPath[1] = j;
        //         }
        //     }
        // }
        // return longestPath;
    }      /**/


    private int [][] grapheWeight() {
        int [][] weight = new int [graphe.getNbSommets()][graphe.getNbSommets()] ;
        for(int i = 0 ; i < weight.length ; i++ ){
            for(int j = 0 ; j < weight.length ; j++ ){
                if(i != j  && graphe.checkArrete(i, j)){
                    weight[i][j] = weightArrete( getPIXY(i,true), getPIXY(i,false),getPIXY(j,true),getPIXY(j,false));
                }
            }
        }
        return weight ;
    }

    public int getWeight(int i, int j) {
        return graphWeight[i][j];
    }

    public void affiche(int [][] graphWeight) {
        for (int i = 0 ; i< graphWeight.length ; i++) {
            for (int j = 0 ; j< graphWeight.length ; j++) {
                System.out.println(i+"  "+j+"  "+graphWeight[i][j]);
            }
            System.out.println();
        }
    }

    private int getPIXY(int indice , boolean isX) {
        //true si c'est x 
        String position = getPositionString();
        String coord = null ;
        for(int i = 0 ; i<position.length() ; i++ ){
            if(String.valueOf(position.charAt(i)).equals(String.valueOf(indice)) && String.valueOf(position.charAt(i-1)).equals("(") ){
                i++;i++;
                if(isX){coord = position.substring(i, i + 3);System.out.println(Integer.parseInt(coord));return Integer.parseInt(coord) ;}
                else coord = position.substring(i+4, i + 7);System.out.println(Integer.parseInt(coord));return Integer.parseInt(coord);
            }else {
                i++ ;
            }
        }
        return -1;
    }

        // System.out.println(position);
        // String[] sous_chaine = position.replaceAll("\\(\\)", "").split(";");
        // System.out.println(sous_chaine);
        // String indiceC = null ;

        // for(String chaine : sous_chaine ){
        //     if(chaine.startsWith(indice+";")){
        //         indiceC = chaine ;
        //         System.out.println(chaine);
        //         break ; 
        //     }
        // }
        // if(indiceC != null ){
        //     String[] xy = indiceC.split(";");
        //     return Integer.parseInt(isX ? xy[1] : xy[2]);
        // }
        // return -1 ; 

    private void setDifficultePosi(char niv) {
        if (niv == 'd') {
            difficulteFile = "grapheD.txt";
            positionFile = "PositionsD.txt";
        } else {
            if (niv == 'm') {
                difficulteFile = "grapheM.txt";
                positionFile = "PositionsM.txt";
            } else {
                difficulteFile = "grapheF.txt";
                positionFile = "PositionsF.txt";
            }
        }
    }

    public Player getPlayerI(int id) { // recherche d'un joueur d'apres son id et de le renvoyer
        return this.p;
    }

    public boolean fini() {
        if (mode == 1) {
            for (int i = 0; i < graphe.getNbSommets(); i++) {
                for (int j = 0; j < graphe.getNbSommets(); j++) {
                    if (graphe.checkArrete(i, j) && !isRoadToken(i, j))
                        return false;
                }
            }
        } else {
            if (mode == 2) {
                // for(int i = 0 ; i<dijkstra().size()-1;i++) {
                //     if(!isRoadToken(i, i+1))return false;
                // }
                LinkedList<Integer> d = dijkstra();
                int i = 0;
                while (i < d.size() - 1) {
                    if (!isRoadToken(d.get(i), d.get(i + 1)))
                        return false;
                }

            }

        }
        return true;
    }

    public int getPlayerScore() {
        return p.getScore();
    }

    public Graphe getGraphe() {
        return this.graphe;
    }

    public String getPositionString() {
        ArrayList<String> gPositions = Database.readFile(positionFile);
        return gPositions.get(gra);
    }

    public boolean updateSommet(int sId) {
        System.out.println(" id source " + sId);
        if (depart == -1) {
            depart = sId;

            sauv.add(depart);
            System.out.println("depart : " + depart);
        } else {
            if (graphe.checkArrete(depart, sId) && !isRoadToken(depart, sId)) {
                this.matriceAretes[depart][sId] = true;
                if (!graphe.isOriented())
                    this.matriceAretes[sId][depart] = true;
                depart = sId;

                sauv.addLast(depart);
                System.out.println("arrive");

                return true;
            }
        }
        return false;
    }

    public boolean isRoadToken(int s, int d) {
        return this.matriceAretes[s][d]; // si retourne faux == le joueur n'est pas encore passer
    }

    // public boolean fini() {
    //     for(int i = 0 ; i<dijkstra().size()-1;i++) {
    //         if(!isRoadToken(i, i+1))return false;
    //     }
    //     return true;
    // }

    public boolean indice() {
        if (p.getScore() >= 50) {
            p.incScore(-50);

            if (mode == 1)
                graphe.trouveCheminEulerian();
            else
                System.out.println(dijkstra());
            return true;
        }
        return false;
    }

    public boolean prec() {
        if (!fini()) {
            if (sauv.size() > 1) {
                System.out.println(sauv.size());
                int arr = sauv.removeLast();
                int dep = sauv.getLast();
                System.out.println("le depart " + dep + " arrive " + arr);
                this.matriceAretes[dep][arr] = false;
                if (!graphe.isOriented())
                    this.matriceAretes[arr][dep] = false;
                this.depart = dep;
                return true;
            }
            if (sauv.size() == 1) {
                sauv.pop();
                this.depart = -1;
            }
        }
        return false;
    }

    public void annuler() {
        depart = -1;
        this.matriceAretes = new boolean[graphe.getNbSommets()][graphe.getNbSommets()];
        this.sauv.removeAll(this.sauv);
        this.sauv = new LinkedList<>();
    }

    public LinkedList<Integer> getCheminEuclerien() {

        if (!graphe.isOriented())
            return graphe.trouveCheminEulerian();
        return graphe.findEulerianPathDG();

    }

    public void setGrapheWeight(int[][] w) {
        this.graphWeight = w;
    }

    public void initStartEnd(int s, int e) {
        this.start = s;
        this.end = e;
    }

    public void reinitialierStartEnd() {
        this.start = -1;
        this.end = -1;
    }

    public LinkedList<Integer> dijkstra() {
        LinkedList<Integer> path = new LinkedList<>();
        dist = new int[graphe.getNbSommets()];
        int[] sommets = new int[graphe.getNbSommets()];
        Arrays.fill(sommets, -1);
        // boolean ajouter;
        visited = new boolean[graphe.getNbSommets()];
        Arrays.fill(dist, Integer.MAX_VALUE);// l'infini
        dist[start] = 0;
        for (int i = 0; i < graphWeight.length; i++) {
            int curr = getMinVertex();
            // ajouter = false;
            visited[curr] = true;
            for (int j = 0; j < graphWeight.length; j++) {
                int weight = graphWeight[curr][j];
                if (weight > 0 && !visited[j]) {
                    int newDist = dist[curr] + weight;
                    if (newDist < dist[j]) {
                        dist[j] = newDist;
                        sommets[j] = curr;
                    }
                }
            }
        }
        return this.getPath(sommets);
    }

    private int getMinVertex() {
        int minVertex = -1;
        for (int i = 0; i < dist.length; i++) {
            if (!visited[i] && (minVertex == -1 || dist[i] < dist[minVertex])) {
                minVertex = i;
            }
        }
        return minVertex;
    }

    private LinkedList<Integer> getPath(int[] s) {
        LinkedList<Integer> path = new LinkedList<Integer>();
        int curr = end;
        while (curr != start) {
            path.addFirst(curr);
            curr = s[curr];
        }
        path.addFirst(start);
        return path;
    }



    private int weightArrete(int x1 , int y1 , int x2 , int y2) {
        int dx = x2 - x1;
        int dy = y2 - y1;
        return (int) (Math.sqrt(dx * dx + dy * dy))/100;
    }

    public int getShortestDistance() {
        return dist[end];
    }

    public int getMode() {
        return this.mode;
    }

    public void updateBonus(int nbr_indice) {
        if (database != null)
            database.updateUserBonus(nbr_indice);
    }

    public int getNbSommets() {
        return graphe.getNbSommets();
    }

    public boolean isgGrapheOriented() {
        return graphe.isOriented();
    }

}
