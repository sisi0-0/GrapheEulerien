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
    
    //     JPanel panel = new JPanel() {
    //         @Override
    //         public void paintComponent(Graphics g) {
    //             super.paintComponent(g);
    //             // g.setColor(Color.RED);
    //             // g.fillRect(50, 50 , 50 , 50);
    //             // g.setColor(Color.BLUE);
    //             // g.fillRect(125, 125, 50 , 50);
    //             // g.setColor(Color.GREEN);
    //             // g.fillRect(100, 200, 50, 50);
    //             // g.drawLine(50, 50, 100, 200);
                
    //                 g.setColor(Color.black);
    //                 g.fillRect(x, y, 10, 10);
    //         }
    //     };
        
	// }

}