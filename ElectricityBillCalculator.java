// ElectricityBillCalculator.java
// Main GUI window built with Swing.
// Layout managers used: BorderLayout (main frame), GridBagLayout (input form),
// FlowLayout (buttons). Events are handled with ActionListener.
//
// Compile:  javac *.java
// Run:      java ElectricityBillCalculator

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ElectricityBillCalculator extends JFrame implements ActionListener {

    // input fields
    private JTextField txtConsumerNo, txtName, txtPrevReading, txtCurrReading;
    private JComboBox<String> cmbType;

    // buttons
    private JButton btnCalculate, btnClear, btnExit;

    // output area where the bill is printed
    private JTextArea txtBill;

    public ElectricityBillCalculator() {
        setTitle("Electricity Bill Calculator");
        setSize(560, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        add(createHeading(), BorderLayout.NORTH);
        add(createInputPanel(), BorderLayout.CENTER);
        add(createBottomPanel(), BorderLayout.SOUTH);
    }

    private JLabel createHeading() {
        JLabel heading = new JLabel("Electricity Bill Calculator", SwingConstants.CENTER);
        heading.setFont(new Font("SansSerif", Font.BOLD, 20));
        heading.setBorder(new EmptyBorder(12, 0, 0, 0));
        return heading;
    }

    // form for customer details, laid out with GridBagLayout
    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(0, 15, 0, 15),
                new TitledBorder("Customer Details")));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtConsumerNo  = new JTextField(15);
        txtName        = new JTextField(15);
        cmbType        = new JComboBox<>(new String[] {"Residential", "Commercial"});
        txtPrevReading = new JTextField(15);
        txtCurrReading = new JTextField(15);

        addRow(panel, gbc, 0, "Consumer No:", txtConsumerNo);
        addRow(panel, gbc, 1, "Customer Name:", txtName);
        addRow(panel, gbc, 2, "Connection Type:", cmbType);
        addRow(panel, gbc, 3, "Previous Reading:", txtPrevReading);
        addRow(panel, gbc, 4, "Current Reading:", txtCurrReading);

        return panel;
    }

    // helper so each label + field pair doesn't need repeated code
    private void addRow(JPanel panel, GridBagConstraints gbc, int row,
                        String label, JComponent field) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;
        panel.add(new JLabel(label), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        panel.add(field, gbc);
    }

    // buttons on top, bill output below
    private JPanel createBottomPanel() {
        JPanel bottom = new JPanel(new BorderLayout(5, 5));
        bottom.setBorder(new EmptyBorder(0, 15, 15, 15));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        btnCalculate = new JButton("Calculate Bill");
        btnClear     = new JButton("Clear");
        btnExit      = new JButton("Exit");

        // same listener (this class) handles all three buttons
        btnCalculate.addActionListener(this);
        btnClear.addActionListener(this);
        btnExit.addActionListener(this);

        buttonPanel.add(btnCalculate);
        buttonPanel.add(btnClear);
        buttonPanel.add(btnExit);

        txtBill = new JTextArea(13, 40);
        txtBill.setEditable(false);
        txtBill.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scroll = new JScrollPane(txtBill);
        scroll.setBorder(new TitledBorder("Bill"));

        bottom.add(buttonPanel, BorderLayout.NORTH);
        bottom.add(scroll, BorderLayout.CENTER);
        return bottom;
    }

    // event handling: check which button was clicked
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCalculate) {
            calculateBill();
        } else if (e.getSource() == btnClear) {
            clearFields();
        } else if (e.getSource() == btnExit) {
            System.exit(0);
        }
    }

    private void calculateBill() {
        String consumerNo = txtConsumerNo.getText().trim();
        String name = txtName.getText().trim();

        if (consumerNo.isEmpty() || name.isEmpty()) {
            showError("Please enter consumer number and name.");
            return;
        }

        int prev, curr;
        try {
            prev = Integer.parseInt(txtPrevReading.getText().trim());
            curr = Integer.parseInt(txtCurrReading.getText().trim());
        } catch (NumberFormatException ex) {
            showError("Meter readings must be whole numbers.");
            return;
        }

        if (prev < 0 || curr < 0) {
            showError("Readings cannot be negative.");
            return;
        }
        if (curr < prev) {
            showError("Current reading cannot be less than previous reading.");
            return;
        }

        String type = (String) cmbType.getSelectedItem();
        Customer customer = new Customer(consumerNo, name, type, prev, curr);

        // polymorphism: the Tariff reference points to Residential or Commercial
        Tariff tariff = Tariff.forType(type);

        int units = customer.getUnitsConsumed();
        double energy = tariff.calculateEnergyCharge(units);
        double fixed = tariff.getFixedCharge();
        double duty = tariff.calculateDuty(energy);
        double total = energy + fixed + duty;

        txtBill.setText(formatBill(customer, units, energy, fixed, duty, total));
    }

    private String formatBill(Customer c, int units, double energy,
                              double fixed, double duty, double total) {
        String line = "------------------------------------------\n";
        StringBuilder sb = new StringBuilder();
        sb.append("           ELECTRICITY BILL\n");
        sb.append(line);
        sb.append(String.format("Consumer No     : %s%n", c.getConsumerNo()));
        sb.append(String.format("Name            : %s%n", c.getName()));
        sb.append(String.format("Connection      : %s%n", c.getConnectionType()));
        sb.append(String.format("Previous / Curr : %d / %d%n",
                c.getPreviousReading(), c.getCurrentReading()));
        sb.append(String.format("Units Consumed  : %d%n", units));
        sb.append(line);
        sb.append(String.format("Energy Charge   : Rs. %10.2f%n", energy));
        sb.append(String.format("Fixed Charge    : Rs. %10.2f%n", fixed));
        sb.append(String.format("Duty (%.0f%%)      : Rs. %10.2f%n", Tariff.DUTY_PERCENT, duty));
        sb.append(line);
        sb.append(String.format("TOTAL AMOUNT    : Rs. %10.2f%n", total));
        return sb.toString();
    }

    private void clearFields() {
        txtConsumerNo.setText("");
        txtName.setText("");
        txtPrevReading.setText("");
        txtCurrReading.setText("");
        cmbType.setSelectedIndex(0);
        txtBill.setText("");
        txtConsumerNo.requestFocus();
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Invalid Input", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        // Swing components should be created on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new ElectricityBillCalculator().setVisible(true));
    }
}
