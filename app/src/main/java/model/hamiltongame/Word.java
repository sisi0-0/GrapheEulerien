package model.hamiltongame;

public class Word {
  private String content, description;
  /**
   * @param description the description to set
   */
  public void setDescription(String description) {
    this.description = description;
  }

  /**
   * @return the description
   */
  public String getDescription() {
    return description;
  }
  private boolean guessed;

  public Word(String content) {
    this.content = content;
    this.guessed = false;
  }

  public Word(String content, String description) {
    this.content = content;
    this.description = description;
    this.guessed = false;
  }

  public String getContent() {
    return content;
  }
  public void setContent(String content) {
    this.content = content;
  }
  public boolean isGuessed() {
    return guessed;
  }
  public void setGuessed(boolean guessed) {
    this.guessed = guessed;
  }
  
  public void show() {
    System.out.println(content + " " + description);
  }
  
}
