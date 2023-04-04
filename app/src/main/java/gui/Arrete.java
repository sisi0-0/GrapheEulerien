package gui;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Polygon;
import java.awt.Stroke;
import java.awt.geom.AffineTransform;

public class Arrete {
    int x1,y1,x2,y2;

    public Arrete(int x1 , int y1 , int x2 , int y2 ) {
        this.x1 = x1 ;
        this.x2 = x2 ;
        this.y1 = y1 ;
        this.y2 = y2 ;
    }

    public void drawArrete(Graphics g) {
        Graphics2D g2d = (Graphics2D) g ;

        //Dessiner la ligne

        g2d.setStroke(new BasicStroke(3));
        g2d.setColor(Color.BLACK);
        g2d.drawLine(x1, y1, x2, y2);

        //le milieu

        int miX = (x1 + x2 )/2 ;
        int miY = (y1 + y2 )/2 ;

        //l'angle de la fleche

        double angle = Math.atan2(y2 - y1, x2 - x1);

        //dessiner la fleche au milieu 

        int arrowSize = 10;
        Polygon arrowHead = new Polygon();
        arrowHead.addPoint(0, 0);
        arrowHead.addPoint(-arrowSize, arrowSize);
        arrowHead.addPoint(-arrowSize, -arrowSize);
        AffineTransform oldTransform = g2d.getTransform();
        g2d.translate(miX, miY);
        g2d.rotate(angle);
        g2d.setColor(Color.BLACK);
        g2d.fill(arrowHead);
        g2d.draw(arrowHead);
        g2d.setTransform(oldTransform);


                // Dessiner la flèche au milieu de la ligne
//        int arrowSize = 10;
//        AffineTransform oldTransform = g2d.getTransform();
//        g2d.translate(midX, midY);
//        g2d.rotate(angle);
//        g2d.drawLine(0, 0, arrowSize, arrowSize);
//        g2d.drawLine(0, 0, arrowSize, -arrowSize);
//        g2d.setTransform(oldTransform);
    }
}