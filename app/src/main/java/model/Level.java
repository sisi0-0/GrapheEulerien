package model;

public class Level {
  private final int id;
  private final int difficulty;

  public Level(int id, int difficulty) {
    this.id = id;
    this.difficulty = difficulty;
  }

  public int getId() {
    return id;
  }

  public int getDifficulty() {
    return difficulty;
  }
}
