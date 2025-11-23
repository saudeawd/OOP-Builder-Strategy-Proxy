package main.java.task2;

public interface MailStrategy {
    String generateSubject(Client client);
    String generateTextContent(Client client);
    String generateHtmlContent(Client client);
}