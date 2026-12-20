package sarana1ls;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            SalonGUI aplikacija = new SalonGUI();
            aplikacija.setVisible(true);
        });
    }
}
