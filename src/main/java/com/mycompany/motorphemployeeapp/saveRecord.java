package com.mycompany.motorphemployeeapp;

import static com.mycompany.motorphemployeeapp.GUIHandler.empNameField;
import static com.mycompany.motorphemployeeapp.GUIHandler.empNumField;
import static com.mycompany.motorphemployeeapp.GUIHandler.payField;
import javax.swing.JOptionPane;

// the logic/method for saving user inputs, and printing them out.
public class saveRecord {
    public static void saveRecordAction() {
            String id = empNumField.getText();
            String name = empNameField.getText();
            String pay = payField.getText();
           
            // Input Validation Block: Check for empty input, or invalid input (e.g., letters for employee number). Regex are used.
            if (id.isBlank() || name.isBlank() || pay.isBlank()) {
                JOptionPane.showMessageDialog(null, "ERROR: ALL FIELDS must be filled in.", 
                                              "Invalid Input", JOptionPane.ERROR_MESSAGE);
            }else if (!id.matches("\\d+")) {
                JOptionPane.showMessageDialog(null, "ERROR: Employee NUMBER must be numbers only.",
                                              "Invalid Input", JOptionPane.ERROR_MESSAGE);
            }else if (!name.matches("[a-zA-Z\\s]+")) {
                JOptionPane.showMessageDialog(null, "ERROR: Employee NAME must be letters only.",
                                              "Invalid Input", JOptionPane.ERROR_MESSAGE);
            }else if (!pay.matches("\\d+")) {
                JOptionPane.showMessageDialog(null, "ERROR: PAY COVERAGE must be numbers only.",
                                              "Invalid Input", JOptionPane.ERROR_MESSAGE);
            } else {String message = "SUCCESS: Employee record saved!\n" +
                             "Employee Number: " + id + "\n" +
                             "Employee Name: " + name + "\n" +
                             "Pay Coverage: " + pay; 
            // when valid input is given, print and display the user's entered data into the format above (message).
            JOptionPane.showMessageDialog(null, message,
                                          "Request Completed", JOptionPane.INFORMATION_MESSAGE);
                                  
            }
      }
}