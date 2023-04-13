package gui.panes;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.JPanel;

import gui.View;

public class Retour extends AbstractAction {
    View view;
    JPanel currentPane;

    public Retour(View v, JPanel currentPane) {
        this.view = v;
        this.currentPane = currentPane;
    }

    // public static void retourArriere(View view, JPanel currentPane) {
    // if (currentPane.getClass() == MenuPane.class || currentPane.getClass() ==
    // InscriptionPane.class) {
    // view.goToConnection();
    // return;
    // }
    // if (currentPane.getClass() == ParametrePane.class || currentPane.getClass()
    // == ModeEdit.class
    // || currentPane.getClass() == ModeJeu.class) {
    // view.goToMenu();
    // return;
    // }
    // if (currentPane.getClass() == Niveau.class) {
    // view.goToModeJeu();
    // return;
    // }
    // if (currentPane.getClass() == Niveau.class || currentPane.getClass() ==
    // NiveauGraphe.class
    // || currentPane.getClass() == JeuPane.class) {
    // view.goToModeJeu();
    // return;
    // }
    // if (currentPane.getClass() == ModeOriente.class) {
    // view.goToModeEdit();
    // return;
    // }
    // if (currentPane.getClass() == ModeOriente.class) {
    // view.goToModeEdit();
    // return;
    // }}

    @Override
    public void actionPerformed(ActionEvent e) {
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
        if (currentPane.getClass() == InfoPane.class) {
            view.gotoParametrePane();
            return;
        }
    }

}
