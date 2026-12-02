/**
 * Author: Luis Reyes
 * Project: Programming Project 4
 * Date: April 5, 2026
 * Description: GUI application to test the relationships between time intervals.
 */

import javax.swing.*;
import java.awt.*;

public class Project4 extends JFrame {
    // Instance variables for the GUI components
    private JTextField start1Field = new JTextField(10);
    private JTextField end1Field = new JTextField(10);
    private JTextField start2Field = new JTextField(10);
    private JTextField end2Field = new JTextField(10);
    private JTextField timeToCheckField = new JTextField(10);
    private JTextField resultsField = new JTextField(30);

    /**
     * Constructor to initialize the GUI and its components.
     */
    public Project4() {
        super("Time Interval Checker"); //
        resultsField.setEditable(false);

        // Using GridBagLayout to keep components organized and prevent stretching
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5); 
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Row 0: Headers
        gbc.gridx = 1; gbc.gridy = 0;
        panel.add(new JLabel("Start Time", SwingConstants.CENTER), gbc);
        gbc.gridx = 2;
        panel.add(new JLabel("End Time", SwingConstants.CENTER), gbc);

        // Row 1: Time Interval 1
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Time Interval 1"), gbc);
        gbc.gridx = 1;
        panel.add(start1Field, gbc);
        gbc.gridx = 2;
        panel.add(end1Field, gbc);

        // Row 2: Time Interval 2
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Time Interval 2"), gbc);
        gbc.gridx = 1;
        panel.add(start2Field, gbc);
        gbc.gridx = 2;
        panel.add(end2Field, gbc);

        // Row 3: Compare Intervals Button
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 3;
        JButton compareBtn = new JButton("Compare Intervals");
        compareBtn.addActionListener(e -> compareIntervals());
        panel.add(compareBtn, gbc);

        // Row 4: Time to Check
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 1;
        panel.add(new JLabel("Time to Check"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 2;
        panel.add(timeToCheckField, gbc);

        // Row 5: Check Time Button
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 3;
        JButton checkTimeBtn = new JButton("Check Time");
        checkTimeBtn.addActionListener(e -> checkSingleTime());
        panel.add(checkTimeBtn, gbc);

        // Row 6: Results display
        gbc.gridx = 0; gbc.gridy = 6;
        panel.add(resultsField, gbc);

        add(panel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack(); 
        setResizable(false); 
        setLocationRelativeTo(null); 
        setVisible(true);
    }

    /**
     * Method to handle interval comparison logic.
     */
    private void compareIntervals() {
        try {
            Time s1 = new Time(start1Field.getText());
            Time e1 = new Time(end1Field.getText());
            Time s2 = new Time(start2Field.getText());
            Time e2 = new Time(end2Field.getText());

            Interval<Time> int1 = new Interval<>(s1, e1);
            Interval<Time> int2 = new Interval<>(s2, e2);

            if (int2.subinterval(int1)) {
                resultsField.setText("Interval 1 is a sub-interval of interval 2"); //
            } else if (int1.subinterval(int2)) {
                resultsField.setText("Interval 2 is a sub-interval of interval 1"); //
            } else if (int1.overlaps(int2)) {
                resultsField.setText("The intervals overlap"); //
            } else {
                resultsField.setText("The intervals are disjoint"); //
            }
        } catch (InvalidTime ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage()); //
        }
    }

    /**
     * Method to check if a specific time is within the intervals.
     */
    private void checkSingleTime() {
        try {
            Time s1 = new Time(start1Field.getText());
            Time e1 = new Time(end1Field.getText());
            Time s2 = new Time(start2Field.getText());
            Time e2 = new Time(end2Field.getText());
            Time check = new Time(timeToCheckField.getText());

            Interval<Time> int1 = new Interval<>(s1, e1);
            Interval<Time> int2 = new Interval<>(s2, e2);

            boolean in1 = int1.within(check); //
            boolean in2 = int2.within(check); //
            String timeStr = check.toString(); //

            if (in1 && in2) {
                resultsField.setText("Both intervals contain the time " + timeStr); //
            } else if (in1) {
                resultsField.setText("Only interval 1 contains the time " + timeStr); //
            } else if (in2) {
                resultsField.setText("Only interval 2 contains the time " + timeStr); //
            } else {
                resultsField.setText("Neither interval contains the time " + timeStr); //
            }
        } catch (InvalidTime ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    /**
     * Main method required to launch the application.
     */
    public static void main(String[] args) {
        new Project4();
    }
}
