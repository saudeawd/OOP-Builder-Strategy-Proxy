package main.java.task3;

public class ImageProxyDemo {
    public static void main(String[] args) {
        System.out.println("=== Creating ProxyImage objects ===");
        
        MyImage image1 = new ProxyImage("photo1.jpg");
        MyImage image2 = new ProxyImage("photo2.jpg");
        MyImage image3 = new ProxyImage("photo3.jpg");
        
        System.out.println("\nAll proxies created! No heavy loading yet.\n");
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("=== Now user wants to display image1 ===");
        image1.display();
        
        System.out.println("\n=== User wants to display image1 again ===");
        image1.display();
    }
}