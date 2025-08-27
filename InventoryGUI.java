package computer;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.awt.event.ActionEvent;

public class InventoryGUI extends JFrame {
    private Inventory inventory;
    private JTable computerTable;
    private JTextField nameField, priceField, categoryField, quantityField;
    private DefaultTableModel tableModel;
    private TableRowSorter<DefaultTableModel> sorter;

    public InventoryGUI() {
        inventory = new Inventory(50); // Initialize inventory with a capacity of 50
        createAdvancedUI();
    }

    private void createAdvancedUI() {
        setTitle("COMPUTER TECH INVENTORY");
        setSize(1200, 600); // window size
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10)); 

        // Main container
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        add(mainPanel);

        // Table Panel
        String[] columnNames = {"Name", "Price", "Category", "Quantity"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 1) return Double.class; // Ensure numeric sorting for price
                return String.class;
            }
        };

        computerTable = new JTable(tableModel);
        sorter = new TableRowSorter<>(tableModel);
        computerTable.setRowSorter(sorter);

        // Table styling
        computerTable.setRowHeight(25);
        computerTable.setSelectionBackground(new Color(184, 207, 229));
        computerTable.setSelectionForeground(Color.BLACK);
        computerTable.setFont(new Font("Arial", Font.PLAIN, 14));

        // Center-align all columns
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < computerTable.getColumnCount(); i++) {
            computerTable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        JScrollPane tableScrollPane = new JScrollPane(computerTable);
        tableScrollPane.setPreferredSize(new Dimension(800, 400));
        mainPanel.add(tableScrollPane, BorderLayout.CENTER);

        // Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Computer Details"));
        mainPanel.add(inputPanel, BorderLayout.WEST);

        // Creating uniform text fields with the same dimensions
        Dimension textFieldSize = new Dimension(200, 30);

        nameField = createStyledTextField(textFieldSize);
        priceField = createStyledTextField(textFieldSize);
        categoryField = createStyledTextField(textFieldSize);
        quantityField = createStyledTextField(textFieldSize);

        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Price:"));
        inputPanel.add(priceField);
        inputPanel.add(new JLabel("Category:"));
        inputPanel.add(categoryField);
        inputPanel.add(new JLabel("Quantity:"));
        inputPanel.add(quantityField);

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        buttonPanel.setBorder(BorderFactory.createTitledBorder("Actions"));
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        JButton addButton = createStyledButton("Add Computer");
        JButton removeButton = createStyledButton("Remove Computer");
        JButton updateButton = createStyledButton("Update Quantity");
        JButton searchButton = createStyledButton("Search by Category");
        JButton sortButton = createStyledButton("Sort by Price");
        JButton undoButton = createStyledButton("Undo Remove");

        buttonPanel.add(addButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(sortButton);
        buttonPanel.add(undoButton);

        // Button Actions
        addButton.addActionListener(this::addComputer);
        removeButton.addActionListener(this::removeComputer);
        updateButton.addActionListener(this::updateQuantity);
        searchButton.addActionListener(this::searchByCategory);
        sortButton.addActionListener(this::sortByPrice);
        undoButton.addActionListener(this::undoRemove);
    }

    private JTextField createStyledTextField(Dimension size) {
        JTextField textField = new JTextField();
        textField.setFont(new Font("Arial", Font.PLAIN, 14));
        textField.setPreferredSize(size);
        textField.setBackground(Color.WHITE);
        textField.setForeground(Color.BLACK);
        textField.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        return textField;
    }

    private JButton createStyledButton(String text) {
    JButton button = new JButton(text);
    button.setFont(new Font("Arial", Font.BOLD, 14));
    button.setBackground(new Color(25, 182, 193)); // Light pink
    button.setForeground(Color.WHITE);
    button.setFocusPainted(false);
    button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.GRAY, 1),
            BorderFactory.createEmptyBorder(5, 15, 5, 15)
    ));
    return button;
}


    // Button Actions
    private void addComputer(ActionEvent e) {
        try {
            String name = nameField.getText();
            double price = Double.parseDouble(priceField.getText());
            String category = categoryField.getText();
            int quantity = Integer.parseInt(quantityField.getText());

            Computer computer = new Computer(name, price, category, quantity);
            inventory.addComputer(computer);
            updateTable();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid input. Please check your data.");
        }
    }

    private void removeComputer(ActionEvent e) {
        String name = nameField.getText();
        inventory.removeComputer(name);
        updateTable();
    }

    private void updateQuantity(ActionEvent e) {
        String name = nameField.getText();
        try {
            int quantity = Integer.parseInt(quantityField.getText());
            inventory.updateQuantity(name, quantity);
            updateTable();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid quantity.");
        }
    }

    private void searchByCategory(ActionEvent e) {
        String category = categoryField.getText();
        var computers = inventory.searchByCategory(category);
        if (computers.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No computers found in this category.");
        } else {
            StringBuilder result = new StringBuilder("Computers in " + category + " category:\n");
            for (Computer computer : computers) {
                result.append(computer).append("\n");
            }
            JOptionPane.showMessageDialog(this, result.toString());
        }
    }

    private void sortByPrice(ActionEvent e) {
        inventory.sortByPrice();
        updateTable();
    }

    private void undoRemove(ActionEvent e) {
        inventory.undoRemove();
        updateTable();
    }

    private void updateTable() {
        tableModel.setRowCount(0);
        for (Computer computer : inventory.getComputerArray()) {
            if (computer != null) {
                tableModel.addRow(new Object[]{
                        computer.getName(),
                        computer.getPrice(),
                        computer.getCategory(),
                        computer.getQuantity()
                });
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            InventoryGUI gui = new InventoryGUI();
            gui.setVisible(true);
        });
    }
}