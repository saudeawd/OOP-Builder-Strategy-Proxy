package main.java.task2;

import com.mailjet.client.errors.MailjetException;
import com.mailjet.client.MailjetClient;
import com.mailjet.client.MailjetRequest;
import com.mailjet.client.MailjetResponse;
import com.mailjet.client.resource.Emailv31;
import org.json.JSONArray;
import org.json.JSONObject;

public class MailSender {
    private static final String API_KEY = System.getenv("MAILJET_API_KEY");
    private static final String API_SECRET = System.getenv("MAILJET_API_SECRET");
    private static final String SENDER_EMAIL = "dobosevych@ucu.edu.ua";
    private static final String SENDER_NAME = "UCU System";
    
    private MailjetClient client;
    
    public MailSender() {
        if (API_KEY != null && API_SECRET != null) {
            this.client = new MailjetClient(API_KEY, API_SECRET);
        }
    }
    
    public void sendMail(MailInfo mailInfo) {
        Client recipient = mailInfo.getClient();
        MailStrategy strategy = mailInfo.getStrategy();
        
        System.out.println("Sending email to: " + recipient.getEmail());
        System.out.println("Subject: " + strategy.generateSubject(recipient));
        System.out.println("Content: " + strategy.generateTextContent(recipient));
        System.out.println("---");
        
        if (client != null) {
            try {
                MailjetRequest request = new MailjetRequest(Emailv31.resource)
                    .property(Emailv31.MESSAGES, new JSONArray()
                        .put(new JSONObject()
                            .put(Emailv31.Message.FROM, new JSONObject()
                                .put("Email", SENDER_EMAIL)
                                .put("Name", SENDER_NAME))
                            .put(Emailv31.Message.TO, new JSONArray()
                                .put(new JSONObject()
                                    .put("Email", recipient.getEmail())
                                    .put("Name", recipient.getName())))
                            .put(Emailv31.Message.SUBJECT, strategy.generateSubject(recipient))
                            .put(Emailv31.Message.TEXTPART, strategy.generateTextContent(recipient))
                            .put(Emailv31.Message.HTMLPART, strategy.generateHtmlContent(recipient))
                            .put(Emailv31.Message.CUSTOMID, "MailSystem-" + mailInfo.getMailCode())));
                
                MailjetResponse response = client.post(request);
                System.out.println("Status: " + response.getStatus());
                System.out.println("Response: " + response.getData());
            } catch (MailjetException e) {
                System.err.println("Error sending email: " + e.getMessage());
            }
        } else {
            System.out.println("(Demo mode - API keys not configured)");
        }
    }
}