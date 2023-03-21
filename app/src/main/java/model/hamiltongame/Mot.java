package model.hamiltongame;

public class Mot {
  private String mot, description;

  /**
   * @return the description
   */
  public String getDescription() {
    return description;
  }

  /**
   * @return the mot
   */
  public String getMot() {
    return mot;
  }

  public Mot(String mot, String description) {
    this.mot = mot;
    this.description = description;
  }

  public void show() {
    System.out.println(mot + " " + description);
  }
}
