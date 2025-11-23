package main.java.task2;

public class MailInfo {
    private Client client;
    private MailCode mailCode;
    private MailStrategy strategy;
    
    public MailInfo(Client client, MailCode mailCode) {
        this.client = client;
        this.mailCode = mailCode;
        this.strategy = createStrategy(mailCode);
    }
    
    private MailStrategy createStrategy(MailCode code) {
        switch (code) {
            case BIRTHDAY:
                return new BirthdayMailStrategy();
            case GIFT:
                return new GiftMailStrategy("Premium Subscription");
            case PROMOTIONAL:
                return new PromotionalMailStrategy("SAVE20", 20);
            default:
                throw new IllegalArgumentException("Unknown mail code: " + code);
        }
    }
    
    public Client getClient() {
        return client;
    }
    
    public MailCode getMailCode() {
        return mailCode;
    }
    
    public MailStrategy getStrategy() {
        return strategy;
    }
}