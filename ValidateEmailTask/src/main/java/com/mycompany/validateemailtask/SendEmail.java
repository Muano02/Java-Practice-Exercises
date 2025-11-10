/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.validateemailtask;

import java.util.regex.Pattern;

/**
 *
 * @author RC_Student_lab
 */
public class SendEmail {
  // Method to validate the email using Regex
    
    public boolean ValidateEmailAddress( String _email)
    {
    String email_Regex ="^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,6}$";
    
    
    return  Pattern.matches(email_Regex, _email);
    }
    
     // Validate SA cellphone number (only +27 format, no leading 0)
    public boolean ValidateCellNumber(String number) {
        String saCell_Regex = "^\\+27(6\\d{8}|7\\d{8}|8\\d{8})$";
        
        return Pattern.matches(saCell_Regex, number);
    }
}
