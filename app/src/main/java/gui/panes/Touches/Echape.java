package gui.panes.Touches;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;

import gui.View;

public class Echape extends AbstractAction {
    View v;

    public Echape(View v) {
        this.v = v;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        v.goToConnection();
        System.out.println("quit");
    }

}
