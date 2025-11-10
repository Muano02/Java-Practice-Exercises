/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.validateemailtask;

import javax.swing.JOptionPane;

/**
 *
 * We are creating a program that validate an email address by prompting the
 * user to choose between options. Apply JoptionPane.
 */
public class ValidateEmailTask {

    static SendEmail email_obj = new SendEmail();

    public static void main(String[] args) {

        System.out.println("Start the application ");
        boolean stop = false;

        while (!stop) {
            String user_option = JOptionPane.showInputDialog(" SELECT AN OPTION \n (1). Validate Email\n (2). Validate Cell Number \n (3). Stop");

            if (user_option == null) {
                break;
            }
            // Switch 

            switch (user_option) {

                case "1":
                    String user_email = JOptionPane.showInputDialog("Please Enter Your Email Address");
                    String convert_email_up = user_email.toUpperCase();
                    if (!email_obj.ValidateEmailAddress(convert_email_up)) {
                        JOptionPane.showMessageDialog(null, "The email is invalid");
                        break;
                    }
                    JOptionPane.showMessageDialog(null, "The email is valid");
                    break;
                case "2":
                    // Provide a code to validate the cell number
                    String user_number = JOptionPane.showInputDialog("Please Enter Your Cellphone Number in +27 format, after +27 it must be 6, 7, or 8 (e.g. +27821234567))");

                    if (!email_obj.ValidateCellNumber(user_number)) {
                        JOptionPane.showMessageDialog(null, "Invalid cellphone number. Follow +27 format, after +27 it must be 6, 7, or 8 (e.g. +27821234567)");
                        break;
                    }

                    JOptionPane.showMessageDialog(null, "Valid cellphone number.");
                    break;
                case "3":
                    stop = true;
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Please select an option");
            }

        }

        JOptionPane.showMessageDialog(null, "Thanks for using my programm");

    }
}
