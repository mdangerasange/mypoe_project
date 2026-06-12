/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.poeprog2;


import java.util.Scanner;
import java.util.Random;
import java.io.FileReader;
import java.nio.file.Files;
import java.nio.file.Path;
import org.json.JSONArray;
import org.json.JSONObject;


/**
 * 
 * @author Papu
 */

public class PoePROG2 {

    static Scanner input = new Scanner(System.in);
    static Random random = new Random();

    // Stores all the messages that are going to be sent
    static String[] messageIDs    = new String[100];
    static String[] recipients    = new String[100];
    static String[] messages      = new String[100];
    static String[] messageHashes = new String[100];

    
    static int totalMessagesSent = 0;

    public static void main(String[] args) {

       
        // Step 1.1  login
        Scanner input = new Scanner(System.in);
        Login userlogin = new Login();
        
        String username;
        String password;
        String phoneNumber;
        
        // UserName validation
        do {
            System.out.println("Enter your name");
            username = input.nextLine();
            
            if (!userlogin.checkUsername(username)) {
                System.out.println("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.");
            }
            
        } while (!userlogin.checkUsername(username));
        
        System.out.println("Username successfully captured");
        
        // Password validation
        do {
            System.out.println("Enter your password:");
            password = input.nextLine();
            
            if (!userlogin.checkPasswordComplexity(password)) {
                System.out.println("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character");
            }
        } while (!userlogin.checkPasswordComplexity(password));
        
        System.out.println("Password successfully captured");
        
        // Phone number validation
        do {
            System.out.println("Enter your cellphone number");
            phoneNumber = input.nextLine();
            
            if (!userlogin.checkCellPhoneNumber(phoneNumber)) {
                System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
            }     
        } while (!userlogin.checkCellPhoneNumber(phoneNumber));
        
        System.out.println("Phone number successfully captured");
        
        // Register user 
        String registrationMessage = userlogin.registerUser(username, password);
        System.out.println(registrationMessage);
        
        // This is the login section
        System.out.println("\n=== LOGIN ===");
        
        System.out.println("Enter username: ");
        String loginUsername = input.nextLine();
        
        System.out.println("Enter password: ");
        String loginPassword = input.nextLine();
        
        boolean loginResult = userlogin.loginUser(loginUsername, loginPassword);
        
        // Display login status
        System.out.println(userlogin.returnLoginStatus(loginResult));
        
        
    
        
        // Step 1.2   welcome
        System.out.println("Welcome to QuickChat");

        // Step 1.3  many messages the user wants to send
        System.out.print("How many messages do you want to send? ");
        int maxMessages = Integer.parseInt(input.nextLine());
        
        loadStoredMessagesFromJSON(); 
  

        // Step 2  menu
        boolean running = true;
        while (running) {
            System.out.println("\n--- Menu ---");
            System.out.println("1) Send Message");
            System.out.println("2) Show Recently Sent Messages");
            System.out.println("3) Stored Messages");
             System.out.println("4) Quit");
            System.out.print("Choose an option: ");

            String choiceStr = input.nextLine().trim(); 

            switch (choiceStr) {
                case "1" -> sendMessage(maxMessages);
                case "2" -> showSentMessages();
                case "3" -> storedMessagesMenu();
                case "4" -> { running = false; System.out.println("Goodbye."); }
                default  -> System.out.println("Invalid option. Try again.");
            }
        }
    }

    
    // sendMessage has recipient message, message ID  hash and  stores messages
   
    static void sendMessage(int maxMessages) {

        if (totalMessagesSent >= maxMessages) {
            System.out.println("You have reached your message limit!");
            return;
        }

        // Recipient
        System.out.print("Enter recipient cell number (with international code, max 13 characters): ");
        String recipient = input.nextLine().trim();

        // Must start with '+' has max 13 characters
        if (!recipient.startsWith("+") || recipient.length() > 13) {
            System.out.println("Cell number is not correctly formatted, please ensure the number "
                    + "starts with '+' and is no more than 13 characters.");
            return;
        }

        // Message text
        System.out.print("Enter your message (max 250 characters): ");
        String message = input.nextLine();

        if (message.length() > 250) {
            System.out.println("Please enter a message of less than 250 characters.");
            return;
        }

        
        // MESSAGE ID
       
        long rawID = 1_000_000_000L + (long) (Math.random() * 9_000_000_000L);
        String newMessageID = String.valueOf(rawID); 

        
        // MESSAGE HASH 
        
        String first2Digits = newMessageID.substring(0, 2);

        String[] words    = message.trim().split("\\s+");   
        String firstWord  = words[0];
        String lastWord   = words[words.length - 1];

        // totalMessagesSent 
    
        String hash = (first2Digits + ":" + totalMessagesSent + ":" + firstWord + lastWord)
                      .toUpperCase();   

        // Send Disregard Store menu
        System.out.println("\nWhat do you want to do?");
        System.out.println("1) Send Message");
        System.out.println("2) Disregard Message");
        System.out.println("3) Store Message to send later");
        System.out.print("Choose: ");
        String sendChoiceStr = input.nextLine().trim();

        switch (sendChoiceStr) {
            case "1" -> {
                 
                Message.storedSenders.add("Me");
                Message.storedRecipients.add(recipient);
                Message.storedMessages.add(message);
                Message.messageHashes.add(hash);
                Message.storedMessageIDs.add(newMessageID);
                        
                Message.totalMessagesSent++;
                 

                System.out.println("\nMessage successfully sent.");
                System.out.println("--- Message Details ---");
                System.out.println("Message ID   : " + newMessageID);
                System.out.println("Message Hash : " + hash);
                System.out.println("Recipient    : " + recipient);
                System.out.println("Message      : " + message);
                        // Show running total of sent messages

                System.out.println("\nTotal messages sent : " + Message.totalMessagesSent);
            }
            case "2" -> System.out.println("Message disregarded.");
            case "3" ->{
                Message.storedSenders.add("Me");
                Message.storedRecipients.add(recipient);
                Message.storedMessages.add(message);
                Message.messageHashes.add(hash);
                Message.storedMessageIDs.add(newMessageID);
                        
                       
                
                System.out.println("Message stored for later.");
       
                
            
            }
            default  -> System.out.println("Invalid option.");
        }

        
    }

   
    // showSentMessages – lists every message that was actually sent
  
    static void showSentMessages() {
        if (totalMessagesSent == 0) {
            System.out.println("No messages sent yet.");
            return;
        }
        System.out.println("\n=== Sent Messages ===");
        for (int i = 0; i < totalMessagesSent; i++) {
            System.out.println("\nMessage #" + (i + 1));
            System.out.println("  ID        : " + messageIDs[i]);
            System.out.println("  Hash      : " + messageHashes[i]);
            System.out.println("  Recipient : " + recipients[i]);
            System.out.println("  Message   : " + messages[i]);
        }
    }

    //here part3 starts //
     static void storedMessagesMenu(){
         boolean back = false;
         
         while (!back){
             System.out.println("\n___Stored Messages Menu___");
             System.out.println("a) Display sender and recipient of all stored messages");
             System.out.println("b) Display longest stored message ");
             System.out.println("c) Search by Message ID");
             System.out.println("d) Search by Recipient ");
             System.out.println("e) Delete message by Hash");
             System.out.println("f) Display full report");
             System.out.println("x) Back to main menu ");
             System.out.print("Choose: ");
             String opt = input.nextLine().trim().toLowerCase();
             
             if (opt.equals("a")){
                 System.out.println(StoredMessages.displaySenderAndRecipient()); 
             }else if (opt.equals("b")){
                 System.out.println(StoredMessages.displayLongestMessage());   
             }else if (opt.equals("c")){
                 System.out.print("Enter Message ID: ");
                 String id = input.nextLine().trim();
                 System.out.println(StoredMessages.searchByMessageID(id));
             }else if (opt.equals("d")){
                 System.out.print("Enter Recipient number: ");
                 String rec = input.nextLine().trim();
                 System.out.println(StoredMessages.searchByRecipient(rec));
             }else if (opt.equals("e")){
                 System.out.print("Enter Message Hash: ");
                 String hash = input.nextLine().trim();
                 System.out.println(StoredMessages.deleteByHash(hash));
             }else if (opt.equals("f")){
                 System.out.println(StoredMessages.displayFullReport());
             }else if (opt.equals("x")){
                 back = true;
             }else{
                 System.out.println("Invalid option.Please choose a, b, c, d, e, f or x.");
             }
         }
    }
 
    // here are stored messages from JOSN file into static arrays //
    
    static void loadStoredMessagesFromJSON(){
         
         try (FileReader reader = new FileReader("stored_messages.json")){
             String content = Files.readString(Path.of("stored_messages.json"));
             JSONArray jsonArray = new JSONArray(content);
             
             for (int i = 0 ; i < jsonArray .length(); i++){
                 JSONObject jsonObj   = jsonArray.getJSONObject(i);
                 String     sender    = jsonObj.optString("sender");
                 String     recipient = jsonObj.optString("recipient");
                 String     message   = jsonObj.optString("message");
                 String     hash      = jsonObj.optString("hash");
                 String     msgId      = jsonObj.optString("Id");
                 
                 Message.storedMessages.add(message);
                 Message.storedMessages.add(sender);
                 Message.storedMessages.add(recipient);
                 Message.storedMessages.add(hash);
                 Message.storedMessages.add(msgId);
                 
                 
               
             }
             System.out.println("Stored messages loaded from file.");
         }catch (Exception e){
            System.out.println("No existing stored messages file . Starting fresh.");
         }
    
    }

}