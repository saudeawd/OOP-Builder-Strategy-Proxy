package main.java.task2;

public class BirthdayMailStrategy implements MailStrategy {
    
    @Override
    public String generateSubject(Client client) {
        return "Happy Birthday, " + client.getName() + "!";
    }
    
    @Override
    public String generateTextContent(Client client) {
        String greeting = client.getSex() == Gender.MALE ? "Dear Mr. " : "Dear Ms. ";
        return greeting + client.getName() + 
               ",\n\nWishing you a wonderful birthday filled with joy and happiness!\n\nBest regards";
    }
    
    @Override
    public String generateHtmlContent(Client client) {
        String greeting = client.getSex() == Gender.MALE ? "Dear Mr. " : "Dear Ms. ";
        return "<h2>Happy Birthday!</h2>" +
               "<p>" + greeting + client.getName() + ",</p>" +
               "<p>Wishing you a wonderful " + client.getAge() + "th birthday " +
               "filled with joy and happiness!</p>" +
               "<p style='color: #ff6b6b;'>May all your wishes come true!</p>" +
               "<p>Best regards,<br/>Your Team</p>";
    }
}