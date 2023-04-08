package gui;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Polygon;
import java.awt.Stroke;
import java.awt.geom.AffineTransform;
import java.awt.geom.Line2D;

public class Arrete {
    int x1,y1,x2,y2;

    public Arrete(int x1 , int y1 , int x2 , int y2 ) {
        this.x1 = x1 ;
        this.x2 = x2 ;
        this.y1 = y1 ;
        this.y2 = y2 ;
        // this.drawArrete(null);
    }

    public void drawArrete(Graphics g , int indice) {
        Graphics2D g2d = (Graphics2D) g ;
        g2d.setStroke(new BasicStroke(3));
        //Dessiner la ligne
        switch(indice){
            case 1 : g2d.setColor(Color.LIGHT_GRAY);break ;
            case 2 : g2d.setColor(Color.RED);break;
            case 3 : g2d.setColor(Color.BLACK);this.drawFleche(g2d);break;
        }

        g2d.drawLine(x1+5, y1+12, x2+12, y2+12);

        // g2d.setStroke(new BasicStroke(3));
        // g2d.setColor(Color.BLACK);

    }
    public void drawFleche(Graphics g) {
        Graphics2D g2d = (Graphics2D) g ;
        //le milieu

        int miX = (x1 + x2 )/2 ;
        System.out.println("x1 est "+x1+"x2 est : "+x2+" leur mid est   :");
        int miY = (y1 + y2 )/2 ;
        
        //l'angle de la fleche
        
        double angle = Math.atan2(y2 - y1, x2 - x1);
        
        //dessiner la fleche au milieu 
        
        // int arrowSize = 10;
        // Polygon arrowHead = new Polygon();
        // arrowHead.addPoint(0, 0);
        // arrowHead.addPoint(-arrowSize, arrowSize);
        // arrowHead.addPoint(-arrowSize, -arrowSize);
        // AffineTransform oldTransform = g2d.getTransform();
        // g2d.translate(miX, miY);
        // g2d.rotate(angle);
        // g2d.setColor(Color.BLACK);
        // g2d.fill(arrowHead);
        // g2d.draw(arrowHead);
        // g2d.setTransform(oldTransform);
                int arrowSize = 10;
       AffineTransform oldTransform = g2d.getTransform();
       g2d.translate(miX, miY);
       g2d.rotate(angle);
       g2d.drawLine(0, 0, arrowSize, arrowSize);
       g2d.drawLine(0, 0, arrowSize, -arrowSize);
       g2d.setTransform(oldTransform);
    }

        // //pour couleur 
        // g2d.setColor(Color.RED);
        // g2d.setStroke(new BasicStroke(4));

        // //pour le debut
        // g2d.setColor(Color.LIGHT_GRAY);
        // g2d.setStroke(new BasicStroke(2));




        // Dessiner une ligne droite entre les deux centres de cercles
        // double centerX1 = x1 + 0.5; // coordonnée X du centre du cercle 1
        // double centerY1 = y1 + 0.5; // coordonnée Y du centre du cercle 1
        // double centerX2 = x2 + 0.5; // coordonnée X du centre du cercle 2
        // double centerY2 = y2 + 0.5; // coordonnée Y du centre du cercle 2
        // double distanceX = centerX2 - centerX1;
        // double distanceY = centerY2 - centerY1;
        // double distance = Math.sqrt(distanceX * distanceX + distanceY * distanceY);
        // double directionX = distanceX / distance;
        // double directionY = distanceY / distance;
        // double startX = centerX1 + directionX * 0.5;
        // double startY = centerY1 + directionY * 0.5;
        // double endX = centerX2 - directionX * 0.5;
        // double endY = centerY2 - directionY * 0.5;
        // Line2D.Double ligne = new Line2D.Double(startX, startY, endX, endY);
        // g2d.draw(ligne);

        // Line2D.Double ligne = new Line2D.Double(x1, y1, x2, y2);
        // g2d.draw(ligne);


                // Dessiner la flèche au milieu de la ligne
//        int arrowSize = 10;
//        AffineTransform oldTransform = g2d.getTransform();
//        g2d.translate(midX, midY);
//        g2d.rotate(angle);
//        g2d.drawLine(0, 0, arrowSize, arrowSize);
//        g2d.drawLine(0, 0, arrowSize, -arrowSize);
//        g2d.setTransform(oldTransform);
    
}