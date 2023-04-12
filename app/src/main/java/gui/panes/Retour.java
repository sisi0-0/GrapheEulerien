package gui.panes;

import javax.swing.JPanel;

import gui.View;

public class Retour {

    public static void retourArriere(View view, JPanel currentPane) {
        if (currentPane.getClass() == MenuPane.class || currentPane.getClass() == InscriptionPane.class) {
            view.goToConnection();
            return;
        }
        if (currentPane.getClass() == ParametrePane.class || currentPane.getClass() == ModeEdit.class
                || currentPane.getClass() == ModeJeu.class) {
            view.goToMenu();
            return;
        }
        if (currentPane.getClass() == Niveau.class) {
            view.goToModeJeu();
            return;
        }
        if (currentPane.getClass() == Niveau.class || currentPane.getClass() == NiveauGraphe.class
                || currentPane.getClass() == JeuPane.class) {
            view.goToModeJeu();
            return;
        }
        if (currentPane.getClass() == ModeOriente.class) {
            view.goToModeEdit();
            return;
        }
        if (currentPane.getClass() == ModeOriente.class) {
            view.goToModeEdit();
            return;
        }

    }

}
