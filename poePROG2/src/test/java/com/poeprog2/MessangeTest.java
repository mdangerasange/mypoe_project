/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.poeprog2;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Papu
 */
public class MessangeTest {
    
    public MessangeTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of createMessageID method, of class Messange.
     */
    @Test
    public void testCreateMessageID() {
        System.out.println("createMessageID");
        Messange instance = null;
        String expResult = "";
        String result = instance.createMessageID();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of checkMessageID method, of class Messange.
     */
    @Test
    public void testCheckMessageID() {
        System.out.println("checkMessageID");
        Messange instance = null;
        boolean expResult = false;
        boolean result = instance.checkMessageID();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of recipientCellValid method, of class Messange.
     */
    @Test
    public void testRecipientCellValid() {
        System.out.println("recipientCellValid");
        Messange instance = null;
        boolean expResult = false;
        boolean result = instance.recipientCellValid();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of checkRecipientCell method, of class Messange.
     */
    @Test
    public void testCheckRecipientCell() {
        System.out.println("checkRecipientCell");
        Messange instance = null;
        String expResult = "";
        String result = instance.checkRecipientCell();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of messageLengthValid method, of class Messange.
     */
    @Test
    public void testMessageLengthValid() {
        System.out.println("messageLengthValid");
        Messange instance = null;
        boolean expResult = false;
        boolean result = instance.messageLengthValid();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of checkMessageLength method, of class Messange.
     */
    @Test
    public void testCheckMessageLength() {
        System.out.println("checkMessageLength");
        Messange instance = null;
        String expResult = "";
        String result = instance.checkMessageLength();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of taskMessagesLengthResult method, of class Messange.
     */
    @Test
    public void testTaskMessagesLengthResult() {
        System.out.println("taskMessagesLengthResult");
        Messange instance = null;
        String expResult = "";
        String result = instance.taskMessagesLengthResult();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of createMessageHash method, of class Messange.
     */
    @Test
    public void testCreateMessageHash() {
        System.out.println("createMessageHash");
        Messange instance = null;
        String expResult = "";
        String result = instance.createMessageHash();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of setMessagesOption method, of class Messange.
     */
    @Test
    public void testSetMessagesOption() {
        System.out.println("setMessagesOption");
        int messageOption = 0;
        Messange instance = null;
        instance.setMessagesOption(messageOption);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of sentMessages method, of class Messange.
     */
    @Test
    public void testSentMessages() {
        System.out.println("sentMessages");
        Messange instance = null;
        String expResult = "";
        String result = instance.sentMessages();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of printMessages method, of class Messange.
     */
    @Test
    public void testPrintMessages() {
        System.out.println("printMessages");
        Messange instance = null;
        String expResult = "";
        String result = instance.printMessages();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of returnTotalMessages method, of class Messange.
     */
    @Test
    public void testReturnTotalMessages() {
        System.out.println("returnTotalMessages");
        int expResult = 0;
        int result = Messange.returnTotalMessages();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of storedMessages method, of class Messange.
     */
    @Test
    public void testStoredMessages() {
        System.out.println("storedMessages");
        Messange instance = null;
        instance.storedMessages();
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of getMessageID method, of class Messange.
     */
    @Test
    public void testGetMessageID() {
        System.out.println("getMessageID");
        Messange instance = null;
        String expResult = "";
        String result = instance.getMessageID();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of messageIDMessages method, of class Messange.
     */
    @Test
    public void testMessageIDMessages() {
        System.out.println("messageIDMessages");
        Messange instance = null;
        String expResult = "";
        String result = instance.messageIDMessages();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of getMessageHash method, of class Messange.
     */
    @Test
    public void testGetMessageHash() {
        System.out.println("getMessageHash");
        Messange instance = null;
        String expResult = "";
        String result = instance.getMessageHash();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of setMessageID method, of class Messange.
     */
    @Test
    public void testSetMessageID() {
        System.out.println("setMessageID");
        String messageID = "";
        Messange instance = null;
        instance.setMessageID(messageID);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of resetMessage method, of class Messange.
     */
    @Test
    public void testResetMessage() {
        System.out.println("resetMessage");
        Messange.resetMessage();
        // TODO review the generated test code and remove the default call to fail.
        
    }
    
}
