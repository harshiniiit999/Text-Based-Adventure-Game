 package garbagemanagement;
 import javax.swing.*;
 import java.awt.*;
 import java.awt.event.ActionEvent;
 import java.awt.event.ActionListener;
 import java.util.ArrayList;
 import java.util.Random;

 // Class representing a garbage bin
 class GarbageBin {
     String area;
     int binNumber;
     String type;  // Biodegradable or Non-Biodegradable
     int fullness; // Fullness percentage

     public GarbageBin(String area, int binNumber, String type) {
         this.area = area;
         this.binNumber = binNumber;
         this.type = type;
         this.fullness = 0;
     }

     public void increaseFullness() {
         Random random = new Random();
         this.fullness += random.nextInt(20);
         if (this.fullness > 100) {
             this.fullness = 100;
         }
     }

     @Override
     public String toString() {
         return "Bin " + binNumber + " (" + area + ", " + type + ") - Fullness: " + fullness + "%";
     }
 }

 public class GarbageBinManagement extends JFrame {
     private ArrayList<GarbageBin> bins = new ArrayList<>();
     private DefaultListModel<String> binListModel = new DefaultListModel<>();

     public GarbageBinManagement() {
         setTitle("Garbage Bin Management System");
         setSize(600, 400);
         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         setLayout(new BorderLayout());

         // Panel for input
         JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
         inputPanel.setBorder(BorderFactory.createTitledBorder("Add New Bin"));

         JLabel areaLabel = new JLabel("Area:");
         JTextField areaField = new JTextField();
         JLabel numberLabel = new JLabel("Bin Number:");
         JTextField numberField = new JTextField();
         JLabel typeLabel = new JLabel("Type:");
         JComboBox<String> typeComboBox = new JComboBox<>(new String[]{"Biodegradable", "Non-Biodegradable"});

         JButton addButton = new JButton("Add Bin");

         inputPanel.add(areaLabel);
         inputPanel.add(areaField);
         inputPanel.add(numberLabel);
         inputPanel.add(numberField);
         inputPanel.add(typeLabel);
         inputPanel.add(typeComboBox);
         inputPanel.add(new JLabel());  // Empty space
         inputPanel.add(addButton);

         add(inputPanel, BorderLayout.NORTH);

         // Panel for displaying bins
         JList<String> binList = new JList<>(binListModel);
         JScrollPane scrollPane = new JScrollPane(binList);
         scrollPane.setBorder(BorderFactory.createTitledBorder("Bin Status"));

         add(scrollPane, BorderLayout.CENTER);

         // Button to update fullness
         JButton updateButton = new JButton("Update Fullness");
         add(updateButton, BorderLayout.SOUTH);

         // Action Listener to add bins
         addButton.addActionListener(new ActionListener() {
             @Override
             public void actionPerformed(ActionEvent e) {
                 String area = areaField.getText();
                 int binNumber = Integer.parseInt(numberField.getText());
                 String type = (String) typeComboBox.getSelectedItem();

                 GarbageBin bin = new GarbageBin(area, binNumber, type);
                 bins.add(bin);

                 binListModel.addElement(bin.toString());
                 areaField.setText("");
                 numberField.setText("");
             }
         });

         // Action Listener to update fullness
         updateButton.addActionListener(new ActionListener() {
             @Override
             public void actionPerformed(ActionEvent e) {
                 binListModel.clear();
                 for (GarbageBin bin : bins) {
                     bin.increaseFullness();
                     binListModel.addElement(bin.toString());
                 }
             }
         });
     }

     public static void main(String[] args) {
         SwingUtilities.invokeLater(() -> {
             new GarbageBinManagement().setVisible(true);
         });
     }
 }
