package main;

import gui.TarefaFrame;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Garantindo que a GUI seja executada na Thread de Despacho de Eventos do Java
        SwingUtilities.invokeLater(() -> {
            TarefaFrame frame = new TarefaFrame();
            frame.setVisible(true);
        });
    }
}