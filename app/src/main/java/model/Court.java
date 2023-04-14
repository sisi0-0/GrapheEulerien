package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;

public class Court {
    private Player p;
    private Graphe graphe;
    private int depart;
    private boolean[][] matriceAretes;
    private LinkedList<Integer> sauv; // pour sauvegarder chaque mouvement du joueur
    private int mode;

    private int[][] graphWeight;
    private int[] dist;// pour enregistrer les distances , puis la plus courte est à l'inidice de end
    private int sommets[];
    private boolean[] visited;//
    private int start, end;
    Database database;

    public Court(int nbSommet, boolean bidirection, Database data, int mode) {
        // this.players = new LinkedList<>();
        database = data;
        String pseudo = data.getUserInfo().get("pseudo") != null ? data.getUserInfo().get("pseudo") : "Player";
        String id = data.getUserInfo().get("id") != null ? data.getUserInfo().get("id") : "0";
        String scr = data.getUserInfo().get("nbr_indice") != null ? data.getUserInfo().get("nbr_indice") : "100";
        String gData = data.getGraphByGraphID(0);
        p = new Player(Integer.parseInt(id), pseudo,this);
        p.setScore(Integer.parseInt(scr));
        // this.players.add(new Player());
        // this.players.get(0).setScore(100);
        ArrayList<String> position = Database.readFile("graph.txt");
        gData = position.get(1);

        if (gData == null)
            this.graphe = new Graphe(nbSommet, bidirection);
        else
            this.graphe = new Graphe(nbSommet, bidirection, gData);
        this.mode = mode;
        // this.grapheG = new GrapheG(nbPlayers, nbSommet, null);
        // this.graphe = new Graphe(nbSommet, bidirection, "011/101/110");
        this.matriceAretes = new boolean[nbSommet][nbSommet];
        this.depart = -1;
        this.sauv = new LinkedList<>();

        start = 0;
        graphWeight = graphe.getMatrice();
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

    public int calculateScore() {
        return 0;
    }

    public int getPlayerScore() {
        return p.getScore();
    }

    public Graphe getGraphe() {
        return this.graphe;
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

    public boolean indice() {
        if (p.getScore() >= 50) {
            p.incScore(-50);
            
            if (mode == 1)
                graphe.trouveCheminEulerian();
            else
                dijkstra();
            return true;
        }
        return false;
    }

    public boolean annuler() {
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

    public void recommencer() {
        depart = -1;
        this.matriceAretes = new boolean[graphe.getNbSommets()][graphe.getNbSommets()];
        this.sauv.removeAll(this.sauv);
        this.sauv = new LinkedList<>();
    }

    public LinkedList<Integer> getCheminEuclerien() {
        return graphe.trouveCheminEulerian();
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
        sommets = new int[graphe.getNbSommets()];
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
                        // if (!ajouter) {
                        //     path.add(curr);
                        //     ajouter = true;
                        // }
                    }
                }
            }
        }
        path.add(end);
        for (int ele : path)
            System.out.print(ele + " -mm> ");
        return path;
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

    private LinkedList<Integer> getPath() {
	    LinkedList<Integer> path = new LinkedList<Integer>();
	    int curr = end;
	    while (curr != start) {
	        path.addFirst(curr);
	        curr = sommets[curr];
	    }
	    path.addFirst(start);
	    return path;
	}

    public int getShortestDistance() {
        return dist[end];
    }

    public int getMode() {
        return this.mode;
    }

    public void updateBonus(int nbr_indice) {
        database.updateUserBonus(nbr_indice);
    }

}
