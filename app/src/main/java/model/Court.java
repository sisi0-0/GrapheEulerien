package model;

import java.util.LinkedList;

public class Court {
    private int nbPlayers;
    private LinkedList<Player> players;
    private int timer;

    public Court(int nbPlayers) {
        this.nbPlayers = nbPlayers;
        this.players = new LinkedList<>();
        this.players.add(new Player());
    }

    public Player getPlayerI(int id) { // recherche d'un joueur d'apres son id et de le renvoyer
        for (Player p : players) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }
}
