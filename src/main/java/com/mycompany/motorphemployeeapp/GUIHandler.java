package com.mycompany.motorphemployeeapp;

import static com.mycompany.motorphemployeeapp.resetForm.resetFormAction;   // needed import to connect with saveRecord.java file
import static com.mycompany.motorphemployeeapp.saveRecord.saveRecordAction; // needed import to connect with resetForm.java file
import javax.swing.*;                                 // import all classes and interfaces of this package (JFrame, JButton, etc.)
import java.awt.*;                                    // import Java's original framework for building GUIs.

public class GUIHandler {
    // create text fields for employee number, name, and pay coverage. Being static makes them accessible for any static method.
    static JTextField empNumField = new JTextField(15);
    static JTextField empNameField = new JTextField(15);
    static JTextField payField = new JTextField(15);
    
    // wrap Window logic inside createAndShowGUI() to safely build, set up, and display the GUI from visual glitches/crashes.
    public static void createAndShowGUI() {
        JFrame frame = new JFrame("MotorPH Employee App");    // create a new window. assign its title (in parentheses).
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // closes program when you press X (exit).
        frame.setResizable(false);                            // prevent window resizing by user.
        frame.setSize(600, 400);                              // set the window size.
        frame.setLayout(new GridLayout(5, 3, 20, 20));        // provide spacing between the fields and buttons.
        
        // Adding labels to the Text Fields. Display the text fields from above with the .add() method.
        frame.add(new JLabel("Employee Number:"));           
        frame.add(empNumField);
        frame.add(new JLabel("Employee Name:"));
        frame.add(empNameField);
        frame.add(new JLabel("Pay Coverage:"));
        frame.add(payField);
        
        // Create the clickable buttons for the "Save Record" and "Reset Form" features of the program.
        JButton saveBtn = new JButton("Save Record");         
        JButton resetBtn = new JButton("Reset Form");         

        // Assigning the respective logics for the two buttons, "Save Record" and "Reset Form". (logic is in the other java files)
        saveBtn.addActionListener(e -> saveRecordAction());
        resetBtn.addActionListener(e -> resetFormAction());
        
        // Display the two buttons on the window with the .add() method.
        frame.add(saveBtn);
        frame.add(resetBtn);
        
        // required method to make the window VISIBLE.
        frame.setVisible(true);
    }
}