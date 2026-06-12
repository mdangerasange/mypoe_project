/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poeprog2;

/**
 *
 * @author Papu
 */
public class StoredMessages {
    
    public static String displaySenderAndRecipient(){
       if (Message.storedMessages.isEmpty()){
           return "No stored messages found.";
       }
       
       StringBuilder sb = new StringBuilder ("___Stored Messages : Sender and Recipient___\n");
       for (int i=0 ; i < Message.storedMessages.size(); i++){
           String sender   = Message.storedSenders.size()   > i ? Message.storedSenders.get(i)  :"Unknown";
           String recipient = Message.storedRecipients.size()   > i ? Message.storedRecipients.get(i)  :"Unknown";
           sb.append("Message ").append(i + 1).append("\n");
           sb.append(" Sender ").append(sender).append("\n");
           sb.append(" Recipient ").append(recipient).append("\n");
       }
       return sb.toString();
    }
    
    //display longest message 
    public static String displayLongestMessage(){
        if (Message.storedMessages.isEmpty()){
           return "No stored messages found.";
        }
        
        String longest = "";
        int    index   = 0;
        for (int i=0 ; i < Message.storedMessages.size(); i++){
            if (Message.storedMessages.get(i).length() > longest.length()){
                longest = Message.storedMessages.get(i);
                index   = i;
            }
        }
        return "___Longest Stored Message___\n"
              +"Message " + (index + 1) + ": " + longest
              +"\nLength: " + longest.length() + " characters.";
    }
    
    //search bymessage id and display the recipient and message 
    public static String searchByMessageID(String searchID){
        for (int i = 0 ; i < Message.storedMessageIDs.size(); i++){
            if (Message.storedMessageIDs.get(i).equals(searchID)){
                String recipient = Message.storedRecipients.size()>i
                ?Message.storedRecipients.get(i) : "N/A";
                String message   = Message.storedMessages.size()>i
                ? Message.storedMessages.get(i) : "N/A";        
                return "___Search Result___\n"
                       +"Message ID : " + searchID +"\n"
                       +"Recipient : " + recipient +"\n"
                       +"Message : "+ message ;                      
            }
        
        }
        return " No messages found with ID: " + searchID; 
    } 
    
    //search messages stored for a recipient
    public static String searchByRecipient(String searchRecipient){
        StringBuilder sb = new StringBuilder ("___Messages for Recipient: " + searchRecipient +"___\n");
        boolean found = false ;
        
        for (int i=0 ; i < Message.storedRecipients.size(); i++){
            if(Message.storedRecipients.get(i).equals(searchRecipient)){
                sb.append("Message ").append(i + 1).append(": ")
                  .append(Message.storedMessages.get(i)).append("\n");
                found = true ;
            }
        }
        if (!found){
            return "No messages found with recipient: " + searchRecipient; 
        }
        return sb.toString();
    }
    
    //delete a message using message hash 
    public static String deleteByHash(String hash ){
        for(int i = 0 ; i < Message.messageHashes.size();i++){
            if ( Message.messageHashes.get(i).equalsIgnoreCase(hash)){
                String deleted = Message.storedMessages.size() > i ? Message.storedMessages.get(i) : "";
                Message.messageHashes.remove(i);
                if( Message.storedMessages.size() > i ){ Message.storedMessages.remove(i);}
                if( Message.storedSenders.size() > i ){ Message.storedSenders.remove(i);}
                if( Message.storedRecipients.size() > i ){ Message.storedRecipients.remove(i);}
                if( Message.storedMessageIDs.size() > i ){ Message.storedMessageIDs.remove(i);}
                return "Message successfully deleted.\nDeleted: " + deleted;
            }
        }
        return "No messages found with hash : " +hash ;
    }
    
    //display full report
     public static String displayFullReport(){
         if(Message.storedMessages.isEmpty()){
             return "No stored messages to report.";
         }
         
         StringBuilder sb = new StringBuilder ("---Stored Messages Report---\n");
         for (int i = 0 ; i < Message.storedMessages.size(); i++){
             sb.append("---------------------------------------------\n");
             sb.append("Message #  : ").append (i + 1).append("\n");
             sb.append("Message ID  : ").append ( Message.storedMessageIDs.size()  > i ?  Message.storedMessageIDs.get(i) : "N/A").append("\n");
             sb.append("Message Hash  : ").append ( Message.messageHashes.size()  > i ?  Message.messageHashes.get(i) : "N/A").append("\n");
             sb.append("Sender  : ").append ( Message.storedSenders.size()  > i ?  Message.storedSenders.get(i) : "N/A").append("\n");
             sb.append("Recipient  : ").append ( Message.storedRecipients.size()  > i ?  Message.storedRecipients.get(i) : "N/A").append("\n");       
             sb.append("Message  : ").append((String) ( Message.storedMessages.size()  > i ?  Message.storedMessages.get(i) : "N/A")).append("\n");
         }
         sb.append("=====================================================\n");
         sb.append("Total  Stored Messages : ").append( Message.storedMessages.size()).append("\n");
         return sb.toString();
         
         
     
     } 
    
}
