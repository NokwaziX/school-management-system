// ===== PersonTest.java =====
package za.co.wethinkcode;

import za.co.wethinkcode.model.FullTimeStudent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PersonTest {
    private FullTimeStudent person;

    @BeforeEach
    void setUp() {
        person = new FullTimeStudent("Alice", "Dlamini", "alice@school.com", "071 000 0001", "S001", 2);
    }

    @Test void constructorSetsAllFields() {
        assertEquals("Alice", person.firstName());
        assertEquals("Dlamini", person.lastName());
        assertEquals("alice@school.com", person.email());
        assertEquals("071 000 0001", person.phoneNumber());
    }
    @Test void fullNameReturnsCombinedName() { assertEquals("Alice Dlamini", person.fullName()); }
    @Test void addEmailUpdatesValue() { person.addEmail("new@email.com"); assertEquals("new@email.com", person.email()); }
    @Test void addPhoneUpdatesValue() { person.addPhoneNumber("082 111 2222"); assertEquals("082 111 2222", person.phoneNumber()); }
    @Test void roleIsNonNull() { assertNotNull(person.role()); assertFalse(person.role().isBlank()); }
    @Test void toStringContainsNameAndEmail() {
        assertTrue(person.toString().contains("Alice"));
        assertTrue(person.toString().contains("Dlamini"));
        assertTrue(person.toString().contains("alice@school.com"));
    }
}
