package csc360;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PersonTest {

    @Test
    void testGetName() {
        Person p = new Person("Robert");
        assertEquals("Robert", p.getName());
    }

    @Test
    void testToString() {
        Person p = new Person("Robert");
        assertEquals("Hello, my name is Robert", p.toString());
    }
}
