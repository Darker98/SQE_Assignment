import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BasicTests {

    private Student student;

    @BeforeEach
    void init() {
        student = new Student("481855", "Zaid", 3.4);
    }

    // Test 1
    @Test
    void testConstructorCreatesStudent() {
        Student s = new Student("467384", "Hassan", 2.9);

        assertEquals("467384", s.getStudentId());
        assertEquals("Hassan", s.getName());
        assertEquals(2.9, s.getGpa());
    }

    // Test 2
    @Test
    void testConstructorThrowsForEmptyId() {
        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class,
                        () -> new Student("", "Bilal", 2.8));

        assertNotNull(ex);
    }

    // Test 3
    @Test
    void testConstructorThrowsForInvalidGpa() {
        assertThrows(IllegalArgumentException.class,
                () -> new Student("483723", "Tayyab", -1.0));
    }

    // Test 4
    @Test
    void testGetGradeLetterReturnsA() {
        Student s = new Student("453234", "Zaid", 3.9);
        String grade = s.getGradeLetter();

        assertEquals("A", grade);
    }

    // Test 5
    @Test
    void testGetGradeLetterVarious() {
        Student b = new Student("483453", "X", 3.1);
        Student c = new Student("345323", "X", 2.2);
        Student d = new Student("342432", "X", 1.2);
        Student f = new Student("345232", "X", 0.4);

        assertEquals("C", c.getGradeLetter());
        assertEquals("B", b.getGradeLetter());
        assertEquals("F", f.getGradeLetter());
        assertEquals("D", d.getGradeLetter());
    }

    // Test 6
    @Test
    void testIsPassedTrue() {
        Student s = new Student("500", "Omar", 2.1);
        assertTrue(s.isPassed());
    }

    // Test 7
    @Test
    void testIsPassedFalse() {
        Student s = new Student("600", "Noor", 1.7);
        assertFalse(s.isPassed());
    }

    // Test 8
    @Test
    void testUpdateGpaSucceeds() {
        boolean result = student.updateGpa(3.8);

        assertTrue(result);
        assertEquals(3.8, student.getGpa());
    }

    // Test 9
    @Test
    void testUpdateGpaFails() {
        boolean result = student.updateGpa(4.5);

        assertFalse(result);
        assertEquals(3.4, student.getGpa());
    }

    // Test 10
    @Test
    void testUpdateGpaBoundaryValues() {
        assertTrue(student.updateGpa(0.0));
        assertTrue(student.updateGpa(4.0));
        assertFalse(student.updateGpa(-0.1));
        assertFalse(student.updateGpa(4.1));
    }
}
