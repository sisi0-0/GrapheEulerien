package gui;

import java.util.LinkedList;
import java.util.Stack;

public class Touches {
    public static String entrer = "ENTER";
    public static String retour = "R";
    public static String echape = "Q";
    public static String annuler = "A";
    public static String indice = "I";
    public static String prec = "P";
    public static String sauv = "S";

    public LinkedList<String> toucheDispo;
    public String[] toucheTakan;

    public Touches() {
        toucheTakan = new String[8];
        toucheTakan[0] = entrer;
        toucheTakan[1] = retour;
        toucheTakan[2] = echape;
        toucheTakan[3] = indice;
        toucheTakan[4] = annuler;
        toucheTakan[5] = prec;
        toucheTakan[6] = sauv;
        toucheTakan[7] = "N";

        toucheDispo = new LinkedList<>();
        toucheDispo.addFirst("UP");
        toucheDispo.addFirst("DOWN");
        toucheDispo.addFirst("SPACE");
        char car = 'B';
        while (car <= 'Z') {
            if (car != 'I' || car != 'P' || car != 'S' || car != 'R' || car != 'Q' || car != 'N')
                toucheDispo.addFirst(car + "");
            car++;
        }
    }

    public String changerTouche(int indiceTouche) {

        String toucheNv = toucheDispo.pop();
        System.out.println("touche recuperee " + toucheNv);

        toucheDispo.addLast(toucheTakan[indiceTouche]);
        toucheTakan[indiceTouche] = toucheNv;

        return toucheNv;
    }

}
