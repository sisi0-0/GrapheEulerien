package model.hamiltongame;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedList;

public class Dictionnaire extends LinkedList<Word> {

  public Dictionnaire() {
    try {

      BufferedReader bufRead = new BufferedReader(new FileReader("src/main/res/dictionnaire.txt"));
      String line = bufRead.readLine();
      String[] data;
      while (line != null) {
        data = line.split("[,]", 0);
        add(new Word(data[0],data[1]));
        line = bufRead.readLine();
      }

    } catch (NumberFormatException | IOException e) {
      e.printStackTrace();
    }
  }

  public void show() {
    for(Word m : this) {
      System.out.println(m.getContent());
      System.out.println(m.getDescription() + "\n");
    }
  }

  public int indexOf(String mot) {
    for (int i = 0; i < this.size(); i++) {
      if (get(i).getContent().equals(mot)) {
        return i;
      }
    }
    return -1;
  }
}
