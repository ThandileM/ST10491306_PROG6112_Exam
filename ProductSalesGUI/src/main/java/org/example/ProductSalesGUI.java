package org.example;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class ProductSalesGUI extends JFrame {
    private ProductSales productSales = new productSales();
    private JTextArea textArea;
    private JLabel yearsProcessedLabel;
    private JLabel totalSalesLabel;
    private JLabel averageSalesLabel;
    private JLabel salesOverLimitLabel;
    private JLabel salesUnderLimitedLabel;

    public ProductSalesGUI(){
        initializeGUI();
        updateResults();
    }
    private void initializeGUI() {
        setTitle("Product Sales Application");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 500);
        setLocationRelativeTo(null);

        //Create menu bar
        createMenuBar();

        //Create mian panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        //Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton loadButton = new JButton("Load Product Data");
        JButton saveButton = new JButton("Save Product Data");

        loadButton.addActionListener(new LoadButtonListener());
        saveButton.addActionListener(new SaveButtonListener());

        buttonPanel.add(loadButton);
        buttonPanel.add(saveButton);

        //Text Area
        textArea = new JTextArea(10, 40);
        textArea.setEditable(true);
        JScrollPane scrollPane = new JScrollPane(textArea);

        //Results panel
        JPanel resultsPanel = createResultsPanel();

        //Components to main
        mainPanel.add(buttonPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(resultsPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }
    private JPanel createResultsPanel() {
        JPanel resultsPanel = new JPanel(new GridLayout(5, 2, 5, 5));

        resultsPanel.setBorder(BorderFactory.createTitledBorder("Sales Results"));

        totalSalesLabel = new JLabel("0");
        averageSalesLabel = new JLabel("0");
        salesOverLimitLabel = new JLabel("0");
        salesUnderLimitedLabel = new JLabel("0");
        yearsProcessedLabel = new JLabel("0");

        resultsPanel.add(new JLabel("Total Sales: "));
        resultsPanel.add(totalSalesLabel);

        resultsPanel.add(new JLabel("Average Sales: "));
        resultsPanel.add(averageSalesLabel);

        resultsPanel.add(new JLabel("Sales over limit: "));
        resultsPanel.add(salesOverLimitLabel);

        resultsPanel.add(new JLabel("Sales under limit: "));
        resultsPanel.add(salesUnderLimitedLabel);

        resultsPanel.add(new JLabel("Years Processed: "));
        resultsPanel.add(yearsProcessedLabel);

        return resultsPanel;
    }
    private void createMenuBar(){
        JMenuBar menuBar = new JMenuBar();

        //File Menu
        JMenu fileMenu = new JMenu("File");
        JMenuItem exitMenuItem = new JMenuItem("Exit");

        exitMenuItem.addActionListener(e -> System.exit(0));

        //Tools Menu
        JMenu toolsMenu = new JMenu("Tools");
        JMenuItem loadMenuItem = new JMenuItem("Load Product Data");
        JMenuItem saveMenuItem = new JMenuItem("Save Product Data");
        JMenuItem clearMenuItem = new JMenuItem("Clear");

        loadMenuItem.addActionListener(new LoadButtonListener());
        saveMenuItem.addActionListener(new LoadButtonListener());
        clearMenuItem.addActionListener(e -> clearData());

        fileMenu.add(exitMenuItem);
        toolsMenu.add(loadMenuItem);
        toolsMenu.add(saveMenuItem);
        toolsMenu.add(clearMenuItem);

        menuBar.add(fileMenu);
        menuBar.add(toolsMenu);

        setJMenuBar(menuBar);
    }
    private void updateResults() {
        totalSalesLabel.setText(String.valueOf(productSales.GetTotalSales()));
        averageSalesLabel.setText(String.format("%.0f", productSales.GetAverageSales()));
        salesOverLimitLabel.setText(String.valueOf(productSales.GetSalesOverLimit()));
        salesUnderLimitedLabel.setText(String.valueOf(productSales.GetSalesUnderLimit()));
        yearsProcessedLabel.setText(String.valueOf(productSales.GetProductsProcessed()));

// Update text area with current data
        updateTextArea();
    }

    private void updateTextArea() {
        StringBuilder sb = new StringBuilder();
        int[][] salesData = productSales.GetProductSales();
        String[] products = {"Microphone", "Speakers", "Talking Device"};
        String[] years = {"Sales for year 1", "Sales for year 2"};

// Create header
        sb.append(String.format("%-15s", ""));
        for (String product : products) {
            sb.append(String.format("%-15s", product));
        }
        sb.append("\n");

// Add sales data
        for (int i = 0; i < salesData.length; i++) {
            sb.append(String.format("%-15s", years[i]));
            for (int j = 0; j < salesData[i].length; j++) {
                sb.append(String.format("%-15d", salesData[i][j]));
            }
            sb.append("\n");
        }

        textArea.setText(sb.toString());
    }

    private void clearData() {
        textArea.setText("");
        yearsProcessedLabel.setText("0");
        totalSalesLabel.setText("0");
        averageSalesLabel.setText("0");
        salesOverLimitLabel.setText("0");
        salesUnderLimitedLabel.setText("0");
    }

    private class LoadButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {

            productSales = new ProductSales() {
                @Override
                public int GetProductProcessed() {
                    return 0;
                }
            }; // Reload default data
            updateResults();

            JOptionPane.showMessageDialog(ProductSalesGUI.this,
                    "Product data loaded successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private class SaveButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Save Product Data");
            fileChooser.setSelectedFile(new File("data.txt"));

            int userSelection = fileChooser.showSaveDialog(ProductSalesGUI.this);

            if (userSelection == JFileChooser.APPROVE_OPTION) {
                File fileToSave = fileChooser.getSelectedFile();

                try (PrintWriter writer = new PrintWriter(new FileWriter(fileToSave))) {
                    writer.println("DATA_LOG");
                    writer.println("*******************************");
                    writer.println("Total Sales: " + productSales.GetTotalSales());
                    writer.println("Average Sales: " + String.format("%.0f", productSales.GetAverageSales()));
                    writer.println("Sales over limit: " + productSales.GetSalesOverLimit());
                    writer.println("Sales under limit: " + productSales.GetSalesUnderLimit());
                    writer.println("*******************************");

                    JOptionPane.showMessageDialog(ProductSalesGUI.this,
                            "Product data saved successfully to " + fileToSave.getName(),
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE);

                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(ProductSalesGUI.this,
                            "Error saving file: " + ex.getMessage(),
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ProductSalesGUI().setVisible(true);
        });
    }

    private class productSales extends ProductSales {
        @Override
        public int GetProductProcessed() {
            return 0;
        }
    }
}


