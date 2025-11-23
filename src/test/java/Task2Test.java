package test.java;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import main.java.task2.*;
import main.java.task2.Gender;

public class Task2Test {
    
    @Test
    public void testClientIdAutoIncrement() {
        Client client1 = new Client("John", 25, Gender.MALE, "john@test.com");
        Client client2 = new Client("Jane", 30, Gender.FEMALE, "jane@test.com");
        Client client3 = new Client("Bob", 35, Gender.MALE, "bob@test.com");
        
        assertTrue(client2.getId() > client1.getId());
        assertTrue(client3.getId() > client2.getId());
    }
    
    @Test
    public void testBirthdayMailStrategy() {
        Client client = new Client("John Doe", 25, Gender.MALE, "john@test.com");
        MailStrategy strategy = new BirthdayMailStrategy();
        
        String subject = strategy.generateSubject(client);
        String textContent = strategy.generateTextContent(client);
        
        assertTrue(subject.contains("Birthday"));
        assertTrue(subject.contains("John Doe"));
        assertTrue(textContent.contains("Mr. John Doe"));
    }
    
    @Test
    public void testGiftMailStrategy() {
        Client client = new Client("Jane Smith", 30, Gender.FEMALE, "jane@test.com");
        MailStrategy strategy = new GiftMailStrategy("Free Coffee");
        
        String subject = strategy.generateSubject(client);
        String htmlContent = strategy.generateHtmlContent(client);
        
        assertTrue(subject.contains("Gift"));
        assertTrue(htmlContent.contains("Free Coffee"));
        assertTrue(htmlContent.contains("Ms. Jane Smith"));
    }
    
    @Test
    public void testPromotionalMailStrategy() {
        Client client = new Client("Bob", 40, Gender.MALE, "bob@test.com");
        MailStrategy strategy = new PromotionalMailStrategy("SAVE30", 30);
        
        String subject = strategy.generateSubject(client);
        String textContent = strategy.generateTextContent(client);
        
        assertTrue(subject.contains("30%"));
        assertTrue(textContent.contains("SAVE30"));
    }
    
    @Test
    public void testMailInfo() {
        Client client = new Client("Test User", 25, Gender.MALE, "test@test.com");
        MailInfo mailInfo = new MailInfo(client, MailCode.BIRTHDAY);
        
        assertNotNull(mailInfo.getClient());
        assertEquals(MailCode.BIRTHDAY, mailInfo.getMailCode());
        assertNotNull(mailInfo.getStrategy());
        assertTrue(mailInfo.getStrategy() instanceof BirthdayMailStrategy);
    }
    
    @Test
    public void testMailBox() {
        MailBox mailBox = new MailBox();
        
        Client client1 = new Client("User1", 25, Gender.MALE, "user1@test.com");
        Client client2 = new Client("User2", 30, Gender.FEMALE, "user2@test.com");
        
        mailBox.addMailInfo(new MailInfo(client1, MailCode.BIRTHDAY));
        mailBox.addMailInfo(new MailInfo(client2, MailCode.GIFT));
        
        assertDoesNotThrow(() -> mailBox.sendAll());
    }
    
    @Test
    public void testStrategyPatternFlexibility() {
        Client client = new Client("Test", 25, Gender.MALE, "test@test.com");
        
        MailStrategy[] strategies = {
            new BirthdayMailStrategy(),
            new GiftMailStrategy("Prize"),
            new PromotionalMailStrategy("CODE", 10)
        };
        
        for (MailStrategy strategy : strategies) {
            assertNotNull(strategy.generateSubject(client));
            assertNotNull(strategy.generateTextContent(client));
            assertNotNull(strategy.generateHtmlContent(client));
        }
    }
}