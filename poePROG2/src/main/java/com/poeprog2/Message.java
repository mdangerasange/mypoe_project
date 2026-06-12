/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poeprog2;

/**
 * 
 * 
 * @author Papu (updated)
 */

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import org.json.simple.JSONObject;
import org.json.simple.JSONArray;





public class Message {

    public String messageID;
    public int    messageNumber;
    public  String recipient;
    public String message;
    public  String messageHash;
    public String sender;
    public static int totalMessagesSent = 0;

    // Static ArrayLists — populated at runtime, never hard-coded
    public static ArrayList<String> sentMessages        = new ArrayList<>();
    public static ArrayList<String> disregardedMessages = new ArrayList<>();
    public static ArrayList<String> storedMessages      = new ArrayList<>();
    public static ArrayList<String> messageHashes       = new ArrayList<>();
    public static ArrayList<String> storedMessageIDs          = new ArrayList<>();
    public static ArrayList<String> storedSenders       = new ArrayList<>();
    public static ArrayList<String> storedRecipients    = new ArrayList<>();
     
  
    
   

    public Message(String sender, String recipient, String message, String messageNumber, String newMessageID) {
        this.sender        = sender;
        this.recipient     = recipient;
        this.message       = message;
        int messageNumbers =  Integer.parseInt(messageNumber);
        this.messageNumber = messageNumbers;
        this.messageID     = createMessageID();
        this.messageHash   = createMessageHash();
    }

    // -------------------------------------------------------------------------
    // MESSAGE ID
    // -------------------------------------------------------------------------

    /** Generates a random 10-digit message ID. */
    public String createMessageID() {
        Random rand = new Random();
        long id = (long)(rand.nextDouble() * 9_000_000_000L) + 1_000_000_000L;
        return String.valueOf(id);
    }

    /** Returns true if the message ID is no more than 10 characters. */
    public boolean checkMessageID() {
        return messageID != null && messageID.length() <= 10;
    }

    // -------------------------------------------------------------------------
    // RECIPIENT VALIDATION
    // -------------------------------------------------------------------------

    /** Returns true if the recipient number is valid (e.g. +27XXXXXXXXX). */
    public boolean recipientCellValid() {
        return recipient != null
                && recipient.matches("^\\+\\d{1,11}$")
                && recipient.length() <= 12;
    }

    /** Returns a user-facing message about the recipient number validity. */
    public String checkRecipientCell() {
        if (recipientCellValid()) {
            return "Cell phone number successfully captured.";
        }
        return "Cell phone number is incorrectly formatted or does not contain an international code. "
             + "Please correct the number and try again.";
    }

    // -------------------------------------------------------------------------
    // MESSAGE LENGTH
    // -------------------------------------------------------------------------

    /** Returns true if the message is 250 characters or fewer. */
    public boolean messageLengthValid() {
        return message != null && message.length() <= 250;
    }

    /** Returns a user-facing message about message length. */
    public String checkMessageLength() {
        if (messageLengthValid()) {
            return "Message ready to send.";
        }
        int excess = (message == null) ? 250 : message.length() - 250;
        return "Message exceeds 250 characters by " + excess + "; please reduce the size.";
    }

    // -------------------------------------------------------------------------
    // MESSAGE HASH
    // -------------------------------------------------------------------------

    /**
     * Creates the message hash:
     * First 2 digits of ID + ":" + message number + ":" + first word + last word — all uppercase.
     * Example: 00:0:HITONIGHT
     */
    public String createMessageHash() {
        if (message == null || message.trim().isEmpty()) {
            return (messageID.substring(0, 2) + ":" + messageNumber + ":").toUpperCase();
        }
        String[] words   = message.trim().split("\\s+");
        String firstWord = words[0];
        String lastWord  = words[words.length - 1].replaceAll("[^a-zA-Z0-9]", "");
        return (messageID.substring(0, 2) + ":" + messageNumber + ":" + firstWord + lastWord).toUpperCase();
    }

    // -------------------------------------------------------------------------
    // SEND / DISREGARD / STORE
    // -------------------------------------------------------------------------

    /**
     * Handles the send / disregard / store choice.
     * 1 = Send, 2 = Disregard, 3 = Store
     */
    public String sentMessages(int choice) {
        if (choice == 1) {
            sentMessages.add(message);
            messageHashes.add(messageHash);
            storedMessageIDs.add(messageID);
            totalMessagesSent++;
            return "Message successfully sent.";

        } else if (choice == 2) {
            disregardedMessages.add(message);
            return "Press 0 to delete the message.";

        } else if (choice == 3) {
            storedMessages.add(message);
            storedSenders.add(sender);
            storedRecipients.add(recipient);
            messageHashes.add(messageHash);
            storedMessageIDs.add(messageID);
            storedMessages();          // persist to JSON
            return "Message successfully stored.";

        } else {
            return "Invalid option.";
        }
    }

    // -------------------------------------------------------------------------
    // PRINT / REPORT
    // -------------------------------------------------------------------------

    /** Returns a formatted string of all sent messages. */
    public String printMessages() {
        if (sentMessages.isEmpty()) {
            return "No messages sent.";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < sentMessages.size(); i++) {
            sb.append("Message ").append(i + 1).append(": ").append(sentMessages.get(i)).append("\n");
        }
        return sb.toString();
    }

    /** Returns the total number of messages sent. */
    public static int returnTotalMessages() {
        return totalMessagesSent;
    }

    // -------------------------------------------------------------------------
    // JSON STORAGE
    // -------------------------------------------------------------------------

 
     
    @SuppressWarnings("unchecked")
    public void storedMessages() {
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < storedMessages.size(); i++) {
            JSONObject obj = new JSONObject();
            obj.put("sender",    storedSenders.size()    > i ? storedSenders.get(i)    : "Unknown");
            obj.put("recipient", storedRecipients.size() > i ? storedRecipients.get(i) : "Unknown");
            obj.put("message",   storedMessages.get(i));
            obj.put("hash",      messageHashes.size()    > i ? messageHashes.get(i)    : "");
            obj.put("id",       storedMessageIDs.size()       > i ?storedMessageIDs.get(i)       : "");
            jsonArray.add(obj);
        }
        try (FileWriter file = new FileWriter("stored_messages.json")) {
            file.write(jsonArray.toJSONString());
            file.flush();
        } catch (IOException e) {
            System.out.println("Error storing message: " + e.getMessage());
        }
    }

    // -------------------------------------------------------------------------
    // RESET (useful for unit tests)
    // -------------------------------------------------------------------------

    /** Resets all static state — useful between unit-test runs. */
    public static void resetMessages() {
        totalMessagesSent = 0;
        sentMessages.clear();
        disregardedMessages.clear();
        storedMessages.clear();
        messageHashes.clear();
        storedMessageIDs.clear();
        storedSenders.clear();
        storedRecipients.clear();
    }

    // -------------------------------------------------------------------------
    // GETTERS / SETTERS
    // -------------------------------------------------------------------------

    public String getMessageID()     { return messageID; }
    public String getMessageHash()   { return messageHash; }
    public String getRecipient()     { return recipient; }
    public String getMessage()       { return message; }
    public String getSender()        { return sender; }
    public int    getMessageNumber() { return messageNumber; }

    public void setMessageID(String messageID) {
        this.messageID   = messageID;
        this.messageHash = createMessageHash();  // recalculate hash when ID changes
    }

    public String messageIDMessages() {
        return "Message ID generated: " + messageID;
    }

    
}
        
