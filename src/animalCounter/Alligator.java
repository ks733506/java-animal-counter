package animalCounter;

import javax.swing.JOptionPane;

public class Alligator extends Animal implements Countable {

    // enable access to the sheep count to "deduct 1 sheep if any are left"
    private Sheep sheep;

    // constructor that initializes count to zero
    // tracks sheep object
    public Alligator(Sheep sheep) {
        this.sheep = sheep;
        count = 0;
    }

    // override incrementCount() to:
    //  - add 1 more alligator
    //  - deduct 1 sheep if any are left
    //  - display the correct message when applicable
    @Override
    public void incrementCount() {
        // add 1 more alligator
        count++;

        // deduct 1 sheep if any are left
        if (sheep != null && sheep.getCount() > 0) {
            sheep.count--;

            JOptionPane.showMessageDialog(
                null,
                "An alligator has been added.\nOne sheep was eaten!\n\n" +
                "Alligators: " + count +
                "\nSheep: " + sheep.getCount(),
                "Alligator Counter",
                JOptionPane.INFORMATION_MESSAGE
            );
        } else {
            JOptionPane.showMessageDialog(
                null,
                "An alligator has been added,\n" +
                "but there are no sheep left to eat.\n\n" +
                "Alligators: " + count +
                "\nSheep: " + (sheep == null ? 0 : sheep.getCount()),
                "Alligator Counter",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }
}



