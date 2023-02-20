package model;

import java.util.LinkedList;

public class Court {
    private int nbPlayers;
    private LinkedList<Player> players;
    private Graphe graphe;
    private int depart;
    private boolean[][] matriceAretes;
    private LinkedList<Integer> sauv;

    public Court(int nbPlayers, int nbSommet, boolean bidirection) {
        this.nbPlayers = nbPlayers;
        this.players = new LinkedList<>();
        this.players.add(new Player());
        this.players.get(0).setScore(100);
        this.graphe = new Graphe(nbSommet, bidirection);
        // this.graphe = new Graphe(nbSommet, bidirection, "011/101/110");
        this.matriceAretes = new boolean[nbSommet][nbSommet];
        this.depart = -1;
        this.sauv = new LinkedList<>();
    }

    public Player getPlayerI(int id) { // recherche d'un joueur d'apres son id et de le renvoyer
        for (Player p : players) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public boolean fini() {
        for (int i = 0; i < graphe.getNbSommets(); i++) {
            for (int j = 0; j < graphe.getNbSommets(); j++) {
                if (graphe.checkArrete(i, j) && !isRoadToken(i, j))
                    return false;
            }
        }
        return true;
    }

    public int calculateScore() {
        return 0;
    }

    public int getPlayerScore(int id) {
        return players.get(id).getScore();
    }

    public Graphe getGraphe() {
        return this.graphe;
    }

    public boolean updateSommet(int sId) {
        System.out.println(" id source " + sId);
        if (depart == -1) {
            depart = sId;
            sauv.add(depart);
            System.out.println("depart : "+depart);
        } else {
            if (graphe.checkArrete(depart, sId) && !isRoadToken(depart, sId)) {
                this.matriceAretes[depart][sId] = true;
                if (!graphe.isOriented())
                    this.matriceAretes[sId][depart] = true;
                depart = sId;
                sauv.add(depart);
                System.out.println("arrive : "+depart);
                return true;
            }
        }
        return false;
    }

    public boolean isRoadToken(int s, int d) {
        return this.matriceAretes[s][d]; // si retourne faux == le joueur n'est pas encore passer
    }

    public boolean indice() {
        if (players.get(0).getScore() >= 50) {
            players.get(0).incScore(-50);
            graphe.trouveCheminEulerian();
            return true;
        }
        return false;
    }

    public boolean annuler() {
        if (sauv.size() > 1) {
            int arr = sauv.pop();
            int dep = sauv.getLast();
            this.matriceAretes[dep][arr] = false;
            this.depart = dep;
            return true;

        }
        return false;
    }

    public void recommencer() {
        depart = -1;
        this.matriceAretes = new boolean[graphe.getNbSommets()][graphe.getNbSommets()];
        this.sauv.removeAll(this.sauv);
        this.sauv = new LinkedList<>();
    }
    public LinkedList<Integer>getCheminEuclerien(){
        return graphe.trouveCheminEulerian();
    }

}
