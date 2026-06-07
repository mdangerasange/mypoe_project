/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poeprog2;

/**
 *
 * @author Papu
 */
public class Login {
    private String storedUserName;
    private String storedPassword;
    
    // Check username method
    public boolean checkUsername(String username) {
        // Must contain "_" and be no more than 5 characters
        return username.contains("_") && username.length() <= 5;
    }
    
        // Check password complexity
    public boolean checkPasswordComplexity(String password) {
        if (password.length()<8) 
                return false;
        
        boolean hasCapital = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;
        
        for (char ch : password.toCharArray()) {
            if (Character.isUpperCase(ch)) hasCapital = true;
            else if (Character.isDigit(ch)) hasNumber = true;
            else if (!Character.isLetterOrDigit(ch)) hasSpecial = true;
            if (hasCapital && hasNumber && hasSpecial) return true;
        }
        return false;
    }
    
    // Check cellphone number 
    public boolean checkCellPhoneNumber(String phoneNumber) {
        if(!phoneNumber.startsWith("+")){
            return false;    
        }
        String digitsOnly = phoneNumber.replaceAll("\\D", "");// remove non-digits
        return digitsOnly.length() == 11 && digitsOnly.startsWith("27");
    }
    // Register user 
 public String registerUser(String username, String password) {
     if (checkUsername(username)) {
     } else {
         return "Username is not correctly formatted. It must contain an underscore and be no more than 5 characters";
        }
     
     if (!checkPasswordComplexity(password)) {
         return "Password is not correctly formatted. It must be at least 8 characters, contain a capital letter, and special character.";
     }
     
     // storing details
     storedUserName = username;
     storedPassword = password;
     
     return "User has been registered successfully";
 } 
 
 // Login user m
 public boolean loginUser(String username, String password) {
     return username.equals(storedUserName) && password.equals(storedPassword);
 }
 
 // Return login status 
 public String returnLoginStatus(boolean loginSuccess) {
     if (loginSuccess) {
         return "Login successful.";
     } else {
         return "login failed.";
     }
 }


}
