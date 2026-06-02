package animalCounter;

import javax.swing.JOptionPane;

public class Sheep extends Animal implements Countable {

    // constructor that initializes the count to zero
    public Sheep() {
        count = 0;
    }

    // add 2 more sheep and display correct message when applicable
    @Override
    public void incrementCount() {
        count += 2;

        JOptionPane.showMessageDialog(
            null,
            "Two sheep have been added.\nTotal sheep: " + count,
            "Sheep Counter",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
}


