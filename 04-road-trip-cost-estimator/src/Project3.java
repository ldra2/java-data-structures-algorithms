import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * Author: Luis Daniel Reyes Arias
 * Date: March 21, 2026
 * Description: Professional GUI for Road Trip Cost Estimator.
 */

@SuppressWarnings("serial") // Swing frame serialization
public class Project3 extends JFrame {

    // Componentes de entrada
    private JTextField distanceTxt = new JTextField(10);
    private JTextField gasCostTxt = new JTextField(10);
    private JTextField gasMileageTxt = new JTextField(10);
    private JTextField daysTxt = new JTextField(10);
    private JTextField hotelTxt = new JTextField(10);
    private JTextField foodTxt = new JTextField(10);
    private JTextField attractionsTxt = new JTextField(10);
    private JTextField totalCostTxt = new JTextField(10);

    private JComboBox<String> distanceUnits = new JComboBox<>(new String[]{"miles", "kilometers"});
    private JComboBox<String> gasCostUnits = new JComboBox<>(new String[]{"dollars/gal", "dollars/liter"});
    private JComboBox<String> gasMileageUnits = new JComboBox<>(new String[]{"miles/gallon", "kms/liter"});

    private JButton calculateBtn = new JButton("Calculate");

    // Constantes de conversiÃ³n
    private final double KILOMETERS_PER_MILE = 1.609347;
    private final double LITERS_PER_GALLON = 3.78541178;

    public Project3() {
        setTitle("Trip Cost Estimator");
        setSize(550, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Panel principal con diseÃ±o de rejilla profesional
        JPanel mainPanel = new JPanel(new GridLayout(9, 3, 15, 12));
        mainPanel.setBorder(new EmptyBorder(25, 25, 25, 25));
        mainPanel.setBackground(Color.WHITE); 
        setContentPane(mainPanel);

        Font labelFont = new Font("Segoe UI", Font.BOLD, 13);

        // Filas alineadas profesionalmente
        addStyledRow("Distance:", distanceTxt, distanceUnits, labelFont, mainPanel);
        addStyledRow("Gasoline Cost:", gasCostTxt, gasCostUnits, labelFont, mainPanel);
        addStyledRow("Gas Mileage:", gasMileageTxt, gasMileageUnits, labelFont, mainPanel);
        addStyledRow("Number of Days:", daysTxt, new JLabel(""), labelFont, mainPanel);
        addStyledRow("Hotel Cost:", hotelTxt, new JLabel(""), labelFont, mainPanel);
        addStyledRow("Food Cost:", foodTxt, new JLabel(""), labelFont, mainPanel);
        addStyledRow("Attractions:", attractionsTxt, new JLabel(""), labelFont, mainPanel);

        mainPanel.add(new JLabel(""));
        calculateBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        mainPanel.add(calculateBtn);
        mainPanel.add(new JLabel(""));

        // Fila de resultado (no editable)
        JLabel totalLabel = new JLabel("Total Trip Cost:", SwingConstants.RIGHT);
        totalLabel.setFont(labelFont);
        mainPanel.add(totalLabel);
        
        totalCostTxt.setEditable(false);
        totalCostTxt.setFont(new Font("Segoe UI", Font.BOLD, 15));
        mainPanel.add(totalCostTxt);
        mainPanel.add(new JLabel(""));

        setupButtonListener();
        setLocationRelativeTo(null);
    }

    private void addStyledRow(String text, Component comp, Component unit, Font font, JPanel panel) {
        JLabel label = new JLabel(text, SwingConstants.RIGHT);
        label.setFont(font);
        label.setForeground(new Color(52, 73, 94));
        panel.add(label);
        panel.add(comp);
        panel.add(unit);
    }

    private void setupButtonListener() {
        calculateBtn.addActionListener(e -> {
            try {
                double dist = Double.parseDouble(distanceTxt.getText());
                if (distanceUnits.getSelectedItem().equals("kilometers")) dist /= KILOMETERS_PER_MILE;

                double cost = Double.parseDouble(gasCostTxt.getText());
                if (gasCostUnits.getSelectedItem().equals("dollars/liter")) cost *= LITERS_PER_GALLON;

                double mileage = Double.parseDouble(gasMileageTxt.getText());
                if (gasMileageUnits.getSelectedItem().equals("kms/liter")) mileage *= 2.35214;

                // Uso de la clase inmutable TripCost
                TripCost trip = new TripCost(dist, cost, mileage, 
                                            Integer.parseInt(daysTxt.getText()),
                                            Double.parseDouble(hotelTxt.getText()),
                                            Double.parseDouble(foodTxt.getText()),
                                            Double.parseDouble(attractionsTxt.getText()));

                totalCostTxt.setText(String.format("$%,.2f", trip.calculateTotalCost()));
                
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: Check your inputs.");
            }
        });
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {}

        SwingUtilities.invokeLater(() -> {
            new Project3().setVisible(true);
        });
    }
}
