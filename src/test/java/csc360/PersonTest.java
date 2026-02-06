package csc360;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PersonTest {

    private Person r;
    private Person j;

    @BeforeEach
    void setUp() throws PersonException {
        r = new Person("Romeo", "Mon", 15);
        j = new Person("Juliet", "Cap", 13);
    }

    @Test
    void testToString() {
        assertEquals("Person: Romeo Mon, 15", r.toString());
    }

    @Test
    void testMakePerson() throws PersonException {
        Person child = r.makePerson(j);

        assertEquals(r.getFirstName(), child.getFirstName());
        assertEquals(j.getLastName(), child.getLastName());
        assertEquals(0, child.getAge());
    }

    @Test
    void testBadAgeThrows() {
        assertThrows(PersonException.class, () -> new Person("A", "B", -1));
    }
}
