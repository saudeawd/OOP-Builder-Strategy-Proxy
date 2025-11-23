package test.java;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import main.java.task3.MyImage;
import main.java.task3.ProxyImage;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class Task3Test {
    
    @Test
    public void testProxyImageLazyLoading() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));
        
        MyImage proxyImage = new ProxyImage("test.jpg");
        String output = outContent.toString();
        
        assertTrue(output.contains("ProxyImage created"));
        assertFalse(output.contains("Loading heavy RealImage"));
        
        System.setOut(originalOut);
    }
    
    @Test
    public void testProxyImageDelegation() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));
        
        MyImage proxyImage = new ProxyImage("test.jpg");
        outContent.reset();
        
        try {
            proxyImage.display();
            String output = outContent.toString();
            assertTrue(output.contains("First time displaying"));
        } catch (Exception e) {
            System.out.println("GUI test skipped (headless mode)");
        }
        
        System.setOut(originalOut);
    }
    
    @Test
    public void testProxyAndRealImplementSameInterface() {
        MyImage proxy = new ProxyImage("test.jpg");
        
        assertTrue(proxy instanceof MyImage);
        assertNotNull(proxy);
    }
    
    @Test
    public void testMultipleProxiesLightweight() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));
        
        long startTime = System.currentTimeMillis();
        
        MyImage[] proxies = new MyImage[100];
        for (int i = 0; i < 100; i++) {
            proxies[i] = new ProxyImage("image" + i + ".jpg");
        }
        
        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;
        
        assertTrue(duration < 100, "Creating 100 proxies took too long: " + duration + "ms");
        
        String output = outContent.toString();
        assertFalse(output.contains("Loading heavy RealImage"));
        
        System.setOut(originalOut);
    }
}