/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.poeprog2;


import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Papu
 */
public class MessageTest {
    private Message message ;
    
    @BeforeEach
    public void setUp(){
       
    }
    
    @Test
    public void testMessageLengthSuccess(){
        message = new Message("27718693002","Hi Mike, can you join us for dinner tonigth?",0);
        assertEquals("Message ready to send", message.checkMessageLength());
    }
    
    @Test
    public void testTaskMessageLengthSuccess(){
        message = new Message("+27718685309", "Test message", 0);
        assertEquals("Message sent", messge.taskMessageLengthResult());
    } 
    
    @Test
    public void testMessageLengthFailure(){
        String longMessage= "a".repeat(260);
        Message longTextMesssage = new Message("+27718693002",longMessage, 0);
        
        assertEquals(
               "Message eceeds 250 characters by 10 characters, please reduce the size",     
                longTextMesssage.checkMessageLength());
    }
    
    @Test
    public void testTaskMessageLengthFailure(){
        String longMessage= "a".repeat(260);
        message longTextMesssage = new Message("+27718693002",longMessage, 0);
        
    assertEquals(
               "Plese enter a message of less than 250 characters",     
                longTextMesssage.taskMessageLengthResult()
        );
    }
    
     
    @Test
    public void testRecipientCellSuccess(){
        assertEquals("Cell phone number successfully captured", message.checkRecipientCell());
    }
    
    @Test
    public void testRecipientCellFailure(){
        Message wrongRecipient = Message("08575975889","Hi Keegan did you recieve the payment?",1);
        
        assertEquals("Cell phone number is incorrectly formatted or does noy contain international code.Please correct the number and try again" 
        wrongRecipient.checkRecipientCell()
        
        );
               
    }
    
     @Test
    public void testMessageHashForTestCaseOne(){
        message.setMessageID("0012345678");
        
        assertEquals("00:0:HITONIGHT", message.createMessageHash());
    }
    
     @Test
    public void testMessageHashInLoop(){
        for (int i =0;i <2 ;i++ ){
             String currentMessage;
             String currentID;
             String expectedHash;
             
             
             if(i== 1){
               currentMessage = "Hi Mike, can you join us for dinner tonigth?";
               currentID = "0012345678";
               expectedHash = "00:0:HITONIGHT" ;
             
             }else{
                  currentMessage ="Hi Keegan did you recieve the payment?" ;
                  currentID = "2512345678";
                  expectedHash = "25:1:HIPAYMENT";
             }
            Message loopMessage = new Message ("+27718693002", currentMessage, i)
            loopMessage.setMessageID(currentID); 
            
            assertEquals(expectedHash loopMessage.createMesssageHash());
        }
    }
    
     @Test
    public void testMessageIDCreated(){
        assertTrue(message.checkMessageID);
        assertTrue (message.getMessageID().matches("\\d{10}"));       
    
    }
    
     @Test
    public void testMessageDisplayFormat(){
        message.setMessageID("0012345678");
        
        assertEquals("Message ID generated:0012345678 ", message.messageIDMessage());
    }
    
    @Test
    public void testSendMessageOption(){
        message.setMessageOption(1);
         assertEquals("Message successfully sent",message.SentMessage()); 
    
    }
    
    @Test
    public void testDisregardMessageOption(){
        message.setMessageOption(2);
        assertEquals("Press 0 to delete the message",message.SentMessage()); 
    }
    
    @Test
    public void testStoreMessageOption(){
        message.setMessageOption(2);
        assertEquals("Message successfully added",message.SentMessage()); 
    }
    
    @Test
    public void testReturnTotalMessagesAfterSendAndDisregard(){
        Message firstMessage = new Message ("+27718693002","Hi Mike, can you join us for dinner tonigth?",0);
        firstMessage.setMessageOption(1); 
        firstMessage.SentMessage();

        Message secondMessage = new Message ("08575975889","Hi Keegan did you recieve the payment?",1);
        secondMessage.setMessageOption(2); 
        secondMessage.SentMessage();
        
        assertEquals(1, Message.returnTotalMessages());
    }
    
    @Test
    public void testPrintSingleMessageDisplayFullDetailsInCorrectOrder(){
        message.setMessageID ("0012345678");
        
        String expected =  "Message ID:0012345678\n"
                           + "Message hash:00:0:HITONIGHT\n"
                           + "Recipient:+27718693002\n"
                           + "Message:Hi Mike, can you join us for dinner tonigth?\n";
        assertEquals(expected,message.printSingleMessage());
    
        
    }
    
    @Test
    public void testPrintMessages(){
        message.setMessageID
        message.setMessageOption(1);
        message.SentMessage(); 
        
       
        String expected =  "Message ID:0012345678\n"
                           + "Message hash:00:0:HITONIGHT\n"
                           + "Recipient:+27718693002\n"
                           + "Message:Hi Mike, can you join us for dinner tonigth?\n";
         assertEquals(expected,message.printSingleMessage());
    
    }

    private void assertEquals(String cell_phone_number_is_incorrectly_formatte) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
        


}
 
