package com.mycompany.motorphemployeeapp;

import static com.mycompany.motorphemployeeapp.GUIHandler.empNameField;
import static com.mycompany.motorphemployeeapp.GUIHandler.empNumField;
import static com.mycompany.motorphemployeeapp.GUIHandler.payField;

// the logic/method for clearing the current filled form in one button.
public class resetForm {
    public static void resetFormAction() {
        empNumField.setText("");
        empNameField.setText("");
        payField.setText("");
    }
}