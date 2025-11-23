package main.java.task2;

public class MailSystemDemo {
    public static void main(String[] args) {
        Client client1 = new Client("John Doe", 25, Gender.MALE, "john@example.com");
        Client client2 = new Client("Jane Smith", 30, Gender.FEMALE, "jane@example.com");
        Client client3 = new Client("Bob Wilson", 45, Gender.MALE, "bob@example.com");
        MailBox mailBox = new MailBox();

        mailBox.addMailInfo(new MailInfo(client1, MailCode.BIRTHDAY));
        mailBox.addMailInfo(new MailInfo(client2, MailCode.GIFT));
        mailBox.addMailInfo(new MailInfo(client3, MailCode.PROMOTIONAL));
        mailBox.sendAll();
    }
}