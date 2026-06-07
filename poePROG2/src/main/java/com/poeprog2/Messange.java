/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poeprog2;

/**
 *
 * @author Papu
 */
import java.io.FileWriter;
import java.io.IOException;

        
public class Messange {
    
    private String messageID;
    private String recipient;       
    private String message;
    private String messageHash;
    private int messageNumber;
    private int messageOption;
    private int totalMessagesSent = 0; 
    //sentmessages here
    private static int totalMessages = 0;
    private static String sentMessages = "";
    private static String sentMessagesLog = "";
    //stored messages here
    private static String storedMessages = "";
    
    public Messange (String recipient , String messages , int messageNumber ){
        this.recipient = recipient;
        this.message = messages; 
        this.messageNumber = messageNumber;
        this.messageID = createMessageID();       
        this.messageHash = createMessageHash();
    }
    
    //here i creating messageID
    public String createMessageID(){
        String randomDigits = String.valueOf((long) (Math.random() * 1000000000L)); 
        
        while (randomDigits.length() <9){
           randomDigits = "0" +randomDigits;
        }
        String fullID = messageNumber + randomDigits;
        return fullID.substring(0, 10);
    }
    
    //here check messagrID
    public boolean checkMessageID(){
        return messageID.length() <=10;
    }
    
    //check recipient if really is valid
    public boolean recipientCellValid(){
        if (recipient.length() !=12){
          return false; 
        } 
        if (!recipient.startsWith("+27")){
          return false;
        } 
        
        for (int i = 3; i<recipient.length(); i++ ){
          if(!Character.isDigit(recipient.charAt(i))){
            return false;
          }
        }
        return true;
    }
    
    //here check recipent cell
    public String checkRecipientCell(){
        if (recipientCellValid()){
          return "Cell phone number successfuly captured.";
        }
        return "Cell phone number is incorrectly formatted or does not contain international code.Please corect the number and try again";
        
    }
    
    // message length if is valid 
    public boolean messageLengthValid(){
        return message.length() <= 250;
    }
    
    //check messages length
    public String checkMessageLength(){
        if (messageLengthValid()){
          return "Message ready to send";
        }
        
        int extraCharacters = message.length()-250;
        return "Message eceeds 250 character by "+ extraCharacters +"Characters  ";
    }
    
    public String taskMessagesLengthResult(){
        if (messageLengthValid()){
          return "Message sent";
        }
        return "Please enter a message of less than 250 characters";
    }
    
    //here creating messagehash
    public String createMessageHash(){
        String cleanMessages = "";
        
        for(int i = 0; i < message.length(); i++){
          char currentCharacter = message.charAt(i);
          
          if (Character.isLetterOrDigit(currentCharacter)
                  ||currentCharacter==' '){
                  cleanMessages += currentCharacter;
        
        }
        }
        
        cleanMessages = cleanMessages.trim();
        
        while (cleanMessages.contains("    ")){
            cleanMessages = cleanMessages.trim().replaceAll("\\s+","    ");
        }
        
        if (cleanMessages.isEmpty()){
          return messageID.substring(0,2) + ":" + messageNumber + ":";
        }
        
        String firstWord;
        String lastWord;
        int firstSpace = cleanMessages.indexOf("  ");  
        int lastSpace = cleanMessages.lastIndexOf("  ");
        
        if (firstSpace == -1){
            firstWord = cleanMessages.toUpperCase() ;
            lastWord  = cleanMessages.toUpperCase();
        }else{
            firstWord = cleanMessages.substring(0 , firstSpace).toUpperCase();
            lastWord  = cleanMessages.substring(lastSpace + 1).toUpperCase();
        }
        return( messageID.substring(0,2) + ":" + messageNumber + ":" + firstWord + lastWord).toUpperCase() ;        
    }
    
    public void setMessagesOption  (int messageOption){
        this.messageOption = messageOption; 
    }
    
    //here we send disregard or store
    public String sentMessages(){
        if (messageOption == 1){
           totalMessagesSent++;
           sentMessagesLog += printSingleMessage() + "\n";
           
           return "Message successfully sent.";
        }
        
        if(messageOption == 2){
          return "Press 0 to delete this message";
        }
        
        if (messageOption == 3){ 
            storedMessages();
            return "Message successfully stored";
        }
        return "Invalid option";
    }
    
    //print all sent messages
    public String printMessages(){
        return sentMessages; 
    }
    
    //return total sent messages
    public static int returnTotalMessages(){
        return totalMessages;
    }
    
    //here store message in JSON file intext reference: Oracle
    public void storedMessages(){
        String jsonMessage = "{"
                + "\"MessageID\":\"" +messageID+ "\","
                + "\"MessageHash\":\"" +messageHash+ "\","
                + "\"Recipient\":\"" +recipient+ "\","
                + "\"Messages\":\"" +message+ "\""
                + "}";
        if (storedMessages.isEmpty()){
           System.out.println("Error storing message");
        } 
                
                
          
    }
    //printing one message
    public String getMessageID(){
        return messageID;

    }
    public String messageIDMessages(){
        return "Message ID generated:" +messageID;
    }
    
     public String getMessageHash(){
         return messageHash;
     }
     
     public void setMessageID(String messageID){
         this.messageID = messageID;
         this.messageHash = createMessageHash();
         
     }
     
     public static void resetMessage(){
         totalMessages = 0;
         sentMessages = "";
         storedMessages = ""; 
     }

    private String printSingleMessage() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
     
          
}
        
