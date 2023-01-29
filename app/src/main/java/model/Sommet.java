package model;

public class Sommet<T> {
    T donnee;
    int id;

    public Sommet(T donnee, int id) {
        this.donnee = donnee;
        this.id = id;
    }

}
