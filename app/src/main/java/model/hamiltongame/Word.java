package model.hamiltongame;

public class Word {
  private String content;
  private boolean guessed;

  public Word(String content) {
    this.content = content;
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
  

  
}
