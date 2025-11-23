package main.java.task2;

public class PromotionalMailStrategy implements MailStrategy {
    private String promoCode;
    private int discount;
    
    public PromotionalMailStrategy(String promoCode, int discount) {
        this.promoCode = promoCode;
        this.discount = discount;
    }
    
    @Override
    public String generateSubject(Client client) {
        return "$ " + discount + "% Discount Just for You!";
    }
    
    @Override
    public String generateTextContent(Client client) {
        return "Dear " + client.getName() + 
               ",\n\nGet " + discount + "% off with promo code: " + promoCode +
               "\n\nDon't miss this exclusive offer!\n\nBest regards";
    }
    
    @Override
    public String generateHtmlContent(Client client) {
        return "<h2>Special Offer Inside!</h2>" +
               "<p>Dear " + client.getName() + ",</p>" +
               "<p>Get <strong style='color: #ff6b6b; font-size: 24px;'>" + 
               discount + "% OFF</strong> your next purchase!</p>" +
               "<p>Use promo code: <strong style='background: #ffd43b; padding: 5px;'>" + 
               promoCode + "</strong></p>" +
               "<p>Offer valid for customers aged " + client.getAge() + "+</p>" +
               "<p>Best regards,<br/>Your Team</p>";
    }
}