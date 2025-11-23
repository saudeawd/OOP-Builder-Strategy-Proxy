package main.java.task2;

import java.util.ArrayList;
import java.util.List;

public class MailBox {
    private List<MailInfo> infos;
    private MailSender mailSender;
    
    public MailBox() {
        this.infos = new ArrayList<>();
        this.mailSender = new MailSender();
    }
    
    public void addMailInfo(MailInfo mailInfo) {
        infos.add(mailInfo);
        System.out.println("Added mail for " + mailInfo.getClient().getName() + 
                         " (Type: " + mailInfo.getMailCode() + ")");
    }
    
    public void sendAll() {
        System.out.println("\n=== Sending all mails ===\n");
        for (MailInfo info : infos) {
            mailSender.sendMail(info);
        }
        infos.clear();
        System.out.println("\n=== All mails sent! ===\n");
    }
}