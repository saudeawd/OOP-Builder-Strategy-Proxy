package main.java.task2;

import java.util.concurrent.atomic.AtomicInteger;

public class Client {
    private static final AtomicInteger idCounter = new AtomicInteger(0);
    
    private final int id;
    private String name;
    private int age;
    private Gender sex;
    private String email;
    
    public Client(String name, int age, Gender sex, String email) {
        this.id = idCounter.getAndIncrement();
        this.name = name;
        this.age = age;
        this.sex = sex;
        this.email = email;
    }
    
    public int getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }
    
    public int getAge() {
        return age;
    }
    
    public Gender getSex() {
        return sex;
    }
    
    public String getEmail() {
        return email;
    }
}