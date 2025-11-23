package test.java;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import main.java.task1.User;
import main.java.task1.Gender;

public class Task1Test {
    
    @Test
    public void testUserBuilder() {
        User user = User.builder()
                .name("John Doe")
                .age(25)
                .gender(Gender.MALE)
                .weight(75.5)
                .height(180.0)
                .build();
        
        assertEquals("John Doe", user.getName());
        assertEquals(25, user.getAge());
        assertEquals(Gender.MALE, user.getGender());
        assertEquals(75.5, user.getWeight());
        assertEquals(180.0, user.getHeight());
    }
    
    @Test
    public void testUserBuilderPartial() {
        User user = User.builder()
                .name("Jane Smith")
                .gender(Gender.FEMALE)
                .build();
        
        assertEquals("Jane Smith", user.getName());
        assertEquals(Gender.FEMALE, user.getGender());
        assertEquals(0, user.getAge());
    }
    
    @Test
    public void testUserBuilderWithSingular() {
        User user = User.builder()
                .name("Bob")
                .hobby("Reading")
                .hobby("Gaming")
                .hobby("Coding")
                .build();
        
        assertEquals("Bob", user.getName());
        assertEquals(3, user.getHobbies().size());
        assertTrue(user.getHobbies().contains("Reading"));
        assertTrue(user.getHobbies().contains("Gaming"));
        assertTrue(user.getHobbies().contains("Coding"));
    }
    
    @Test
    public void testFluentInterface() {
        User user = User.builder()
                .name("Alice")
                .age(30)
                .gender(Gender.FEMALE)
                .weight(60.0)
                .height(165.0)
                .hobby("Swimming")
                .build();
        
        assertNotNull(user);
        assertEquals("Alice", user.getName());
        assertEquals(1, user.getHobbies().size());
    }
}