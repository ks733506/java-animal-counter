package animalCounter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AnimalCounterGUI extends JFrame {
	  private static final long serialVersionUID = 1L;

    private Alligator alligator;
    private Sheep sheep;

    private JLabel lblWelcome;
    private JLabel lblAlligatorCount;
    private JLabel lblSheepCount;

    private JButton btnAddAlligator;
    private JButton btnAddSheep;
    private JButton btnDisplayCounts;
    private JButton btnResetCounts;
    private JButton btnExit;

    private JRadioButton rdoAlligator;
    private JRadioButton rdoSheep;
    private ButtonGroup groupAnimals;

    public AnimalCounterGUI() {
        // Create the animal objects
        sheep = new Sheep();
        alligator = new Alligator(sheep);

        createComponents();
        layoutComponents();
        registerHandlers();

        setTitle("Animal Counter");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null); // center on screen
        setVisible(true);
    }

    private void createComponents() {
        // Welcome label
        lblWelcome = new JLabel("Welcome to the Animal Counter!", SwingConstants.CENTER);

        // Count labels
        lblAlligatorCount = new JLabel("Alligators: " + alligator.getCount());
        lblSheepCount = new JLabel("Sheep: " + sheep.getCount());

        // Buttons
        btnAddAlligator = new JButton("Add Alligator");
        btnAddSheep = new JButton("Add Sheep");
        btnDisplayCounts = new JButton("Display Counts");
        btnResetCounts = new JButton("Reset Counts");
        btnExit = new JButton("Exit");

        // Radio buttons
        rdoAlligator = new JRadioButton("Alligator", true);
        rdoSheep = new JRadioButton("Sheep");

        groupAnimals = new ButtonGroup();
        groupAnimals.add(rdoAlligator);
        groupAnimals.add(rdoSheep);
    }

    private void layoutComponents() {
        JPanel panelMain = new JPanel(new BorderLayout(10, 10));

        // Top: welcome message
        panelMain.add(lblWelcome, BorderLayout.NORTH);

        // Center: counts and main buttons
        JPanel panelCenter = new JPanel(new GridLayout(4, 2, 5, 5));
        panelCenter.add(new JLabel("Alligator count:"));
        panelCenter.add(lblAlligatorCount);
        panelCenter.add(new JLabel("Sheep count:"));
        panelCenter.add(lblSheepCount);

        panelCenter.add(btnAddAlligator);
        panelCenter.add(btnAddSheep);
        panelCenter.add(btnDisplayCounts);
        panelCenter.add(btnResetCounts);

        panelMain.add(panelCenter, BorderLayout.CENTER);

        // Bottom: radio buttons and Exit
        JPanel panelSouth = new JPanel(new FlowLayout());
        panelSouth.add(new JLabel("Reset which?"));
        panelSouth.add(rdoAlligator);
        panelSouth.add(rdoSheep);
        panelSouth.add(btnExit);

        panelMain.add(panelSouth, BorderLayout.SOUTH);

        add(panelMain);
    }

    private void registerHandlers() {
        ButtonHandler handler = new ButtonHandler();
        btnAddAlligator.addActionListener(handler);
        btnAddSheep.addActionListener(handler);
        btnDisplayCounts.addActionListener(handler);
        btnResetCounts.addActionListener(handler);
        btnExit.addActionListener(handler);
    }

    // Update the count labels on the GUI
    private void updateCountLabels() {
        lblAlligatorCount.setText("Alligators: " + alligator.getCount());
        lblSheepCount.setText("Sheep: " + sheep.getCount());
    }

    // Check the Step 5 conditions and show the appropriate status messages
    private void checkStatusMessages() {
        int gators = alligator.getCount();
        int sheeps = sheep.getCount();

        if (gators == 0) {
            JOptionPane.showMessageDialog(
                this,
                "No alligators now so the sheep are safe",
                "Status",
                JOptionPane.INFORMATION_MESSAGE
            );
        } else if (gators > sheeps) {
            JOptionPane.showMessageDialog(
                this,
                "Please add more sheep for the hungry alligators",
                "Status",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    // Single inner class event handler for all buttons
    private class ButtonHandler implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            Object src = e.getSource();

            if (src == btnAddAlligator) {
                alligator.incrementCount();
                updateCountLabels();
                checkStatusMessages();

            } else if (src == btnAddSheep) {
                sheep.incrementCount();
                updateCountLabels();
                checkStatusMessages();

            } else if (src == btnDisplayCounts) {
                updateCountLabels();
                JOptionPane.showMessageDialog(
                    AnimalCounterGUI.this,
                    "Current counts:\n" +
                    "Alligators: " + alligator.getCount() + "\n" +
                    "Sheep: " + sheep.getCount(),
                    "Animal Counts",
                    JOptionPane.INFORMATION_MESSAGE
                );
                checkStatusMessages();

            } else if (src == btnResetCounts) {
                if (rdoAlligator.isSelected()) {
                    alligator.resetCount();
                } else if (rdoSheep.isSelected()) {
                    sheep.resetCount();
                }
                updateCountLabels();
                checkStatusMessages();

            } else if (src == btnExit) {
                System.exit(0);
            }
        }
    }
}

