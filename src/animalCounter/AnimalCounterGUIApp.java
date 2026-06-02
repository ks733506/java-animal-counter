package animalCounter;

public class AnimalCounterGUIApp {

    public static void main(String[] args) {
        // Launch the GUI
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new AnimalCounterGUI();
            }
        });
    }
}

