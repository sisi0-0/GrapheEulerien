package model.hamiltongame;

import java.util.LinkedList;
import model.Player;

public class CourtHamilton {
    private Player player;
    private GrapheHamiltonien graphe;
    private Dictionnaire dico;
    private Word justGuessed;
    private int depart;
    private int wordsGuessed;
    private int currentLevel;
    private boolean[][] matriceAretes;
    private LinkedList<Integer> sauv;
    private LinkedList<SommetHamiltonien> plays;

    public CourtHamilton() {
        this.player = new Player();
        this.player.setScore(100);
        currentLevel = 1;
        this.graphe = new GrapheHamiltonien(currentLevel);
        this.dico = new Dictionnaire();
        this.matriceAretes = new boolean[graphe.getNbSommets()][graphe.getNbSommets()];
        this.depart = -1;
        this.sauv = new LinkedList<>();
        this.plays = new LinkedList<>();
    }

    public CourtHamilton(int lvl) {
      this.player = new Player();
      this.player.setScore(100);
      currentLevel = lvl;
      this.graphe = new GrapheHamiltonien(currentLevel);
      this.matriceAretes = new boolean[graphe.getNbSommets()][graphe.getNbSommets()];
      this.depart = -1;
      this.sauv = new LinkedList<>();
      this.plays = new LinkedList<>();
  }

    public boolean endGame() {
        return wordsGuessed == graphe.getNumberOfWordsToGuess();
    }

    public int calculateScore() {
        return 0;
    }

    public GrapheHamiltonien getGraphe() {
        return this.graphe;
    }

    public boolean updateSommet(int sId) {
        System.out.println(" id source " + sId);
        if (depart == -1) {
            depart = sId;
            sauv.addLast(depart);
            System.out.println("depart");
        } else {
            if (graphe.checkArrete(depart, sId) && !isRoadToken(depart, sId)) {
                this.matriceAretes[depart][sId] = true;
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


    // public boolean annuler() {
    //     if (!fini()) {
    //         if (sauv.size() > 1) {
    //             System.out.println(sauv.size());
    //             int arr = sauv.removeLast();
    //             int dep = sauv.getLast();
    //             System.out.println("le depart " + dep + " arrive " + arr);
    //             this.matriceAretes[dep][arr] = false;
    //             this.depart = dep;
    //             return true;
    //         }
    //         if (sauv.size() == 1) {
    //             sauv.pop();
    //             this.depart = -1;
    //         }
    //     }
    //     return false;

    // }

    public void recommencer() {
        depart = -1;
        player.setScore(100);
        this.matriceAretes = new boolean[graphe.getNbSommets()][graphe.getNbSommets()];
        this.sauv.clear();
        this.plays.clear();
        justGuessed = null;
        wordsGuessed = 0;
        for (Word s : graphe.getWords()) {
          s.setGuessed(false);
        }
    }

    public void newStart() {
      depart = -1;
      this.matriceAretes = new boolean[graphe.getNbSommets()][graphe.getNbSommets()];
      this.sauv.clear();
    }

    public Player getPlayer() {
      return player;
    }

    public void addPlay(int id) {
        plays.add(graphe.getSommetAt(id));
    }

    public boolean computePlay() {
        StringBuilder builder = new StringBuilder();
        for (SommetHamiltonien s : plays) {
            builder.append(s.getLettre());
        }
        plays.clear();
        String guess = builder.toString();
        guess = guess.toLowerCase();
        System.out.println(guess);
        for (Word s : graphe.getWords()) {
          System.out.println("testing : " + s.getContent());
            if (guess.equals(s.getContent()) && !s.isGuessed()) {
                player.incScore(50);
                s.setGuessed(true);
                wordsGuessed++;
                System.out.println("bravo!");
                justGuessed = s;
                s.setDescription(dico.get(dico.indexOf(guess)).getDescription());
                justGuessed.show();
                return true;
            }
            else {
              System.out.println("noob");
            }
        }
        return false;
    }

    public LinkedList<SommetHamiltonien> getPlays() {
      return plays;
    }

    public void incrementLevel() {
      this.currentLevel++;
    }

    public String getInfoBoxWord() {
      return justGuessed.getContent();
    }

    public String getInfoBoxDescription() {
      return justGuessed.getDescription();
    }

    public Word getJustGuessed() {
      return justGuessed;
    }


}
