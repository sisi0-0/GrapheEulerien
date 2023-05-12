package model.hamiltongame;

import Controller.Court;
import model.hamiltongame.CourtHamilton;

public class PlayerHamilton {
  private String nom;
  private int id;
  private int score;
  private int bonus;
  private CourtHamilton c;

  public PlayerHamilton(int id, String nom, CourtHamilton c) {
    this.id = id;
    this.nom = nom;
    this.c = c;
  }

  public PlayerHamilton() {
    this.nom = "Player";
  }

  public void setName(String nom) {
    this.nom = nom;
  }

  public void setScore(int score) {
    this.score = score;

  }


  public void incScore(int incm) {
    this.score += incm;
  }

  public void resetScore() {
    this.score = 0;
  }

  public void resetBonus() {
    this.bonus = 0;
  }

  public String getNom() {
    return this.nom;
  }

  public int getId() {
    return this.id;
  }

  public int getScore() {
    return this.score;
  }

  public int getbonus() {
    return this.bonus;
  }

}