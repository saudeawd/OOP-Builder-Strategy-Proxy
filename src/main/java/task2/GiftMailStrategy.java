package main.java.task2;

public class GiftMailStrategy implements MailStrategy {
    private String giftName;
    
    public GiftMailStrategy(String giftName) {
        this.giftName = giftName;
    }
    
    @Override
    public String generateSubject(Client client) {
        return "Special Gift for " + client.getName();
    }
    
    @Override
    public String generateTextContent(Client client) {
        String greeting = client.getSex() == Gender.MALE ? "Dear Mr. " : "Dear Ms. ";
        return greeting + client.getName() + 
               ",\n\nWe have a special gift for you: " + giftName + 
               "!\n\nPlease visit our store to claim it.\n\nBest regards";
    }
    
    @Override
    public String generateHtmlContent(Client client) {
        String greeting = client.getSex() == Gender.MALE ? "Dear Mr. " : "Dear Ms. ";
        return "<h2>You've Received a Gift!</h2>" +
               "<p>" + greeting + client.getName() + ",</p>" +
               "<p>We are excited to offer you: <strong>" + giftName + "</strong>!</p>" +
               "<p style='color: #51cf66;'>Visit our store to claim your gift today!</p>" +
               "<p>Best regards,<br/>Your Team</p>";
    }
}