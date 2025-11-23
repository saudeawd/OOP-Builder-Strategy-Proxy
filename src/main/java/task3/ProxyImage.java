package main.java.task3;

public class ProxyImage implements MyImage {
    private RealImage realImage;
    private String filename;

    public ProxyImage(String filename) {
        this.filename = filename;
        System.out.println("ProxyImage created (lightweight)");
    }

    @Override
    public void display() {
        if (realImage == null) {
            System.out.println("First time displaying - creating RealImage...");
            realImage = new RealImage(filename);
        } else {
            System.out.println("RealImage already loaded - reusing");
        }
        
        realImage.display();
    }
}