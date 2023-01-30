package gui;
public class Sommet {
    private int id ;
    private int x ;
    private int y ;

    public Sommet(int id , int x , int y) {
        this.setId(id) ;
        this.setX(x) ;
        this.setY(y) ;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

}