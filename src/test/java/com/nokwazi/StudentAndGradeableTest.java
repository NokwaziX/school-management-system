// ===== StudentTest.java =====
package za.co.wethinkcode;

import za.co.wethinkcode.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StudentTest {
    private FullTimeStudent fullTime;
    private PartTimeStudent partTime;
    private ExchangeStudent exchange;

    @BeforeEach
    void setUp() {
        fullTime = new FullTimeStudent("Alice", "Dlamini", "alice@school.com", "071 000 0001", "S001", 2);
        partTime = new PartTimeStudent("Bob",   "Nkosi",   "bob@school.com",   "071 000 0002", "S002", 1, "WeThinkCode");
        exchange = new ExchangeStudent("Carol", "Botha",   "carol@school.com", "071 000 0003", "S003", 3, "MIT", "USA");
    }

    @Test void studentsDefaultEnrolled() {
        assertTrue(fullTime.isEnrolled());
        assertTrue(partTime.isEnrolled());
        assertTrue(exchange.isEnrolled());
    }

    @Test void setEnrolledUpdatesValue() {
        fullTime.setEnrolled(false);
        assertFalse(fullTime.isEnrolled());
    }

    @Test void studentIdCorrect() {
        assertEquals("S001", fullTime.studentId());
        assertEquals("S002", partTime.studentId());
        assertEquals("S003", exchange.studentId());
    }

    @Test void yearOfStudyCorrect() {
        assertEquals(2, fullTime.yearOfStudy());
    }

    @Test void updateYearOfStudyUpdatesValue() {
        fullTime.updateYearOfStudy(3);
        assertEquals(3, fullTime.yearOfStudy());
    }

    @Test void updateYearOfStudyThrowsForZeroOrNegative() {
        assertThrows(IllegalArgumentException.class, () -> fullTime.updateYearOfStudy(0));
        assertThrows(IllegalArgumentException.class, () -> fullTime.updateYearOfStudy(-1));
    }

    @Test void studentIsSubclassOfPerson() {
        assertInstanceOf(Person.class, fullTime);
        assertInstanceOf(Person.class, partTime);
        assertInstanceOf(Person.class, exchange);
    }

    @Test void fullTimeAnnualFeeCorrect() { assertEquals(FullTimeStudent.ANNUAL_FEE, fullTime.annualFee(), 0.001); }
    @Test void fullTimeStudyModeCorrect() { assertEquals("Full-time", fullTime.studyMode()); }
    @Test void fullTimeRoleCorrect() { assertEquals("Full-Time Student", fullTime.role()); }
    @Test void fullTimeToStringContainsRole() { assertTrue(fullTime.toString().contains("Full-Time Student")); }

    @Test void partTimeAnnualFeeCorrect() { assertEquals(PartTimeStudent.ANNUAL_FEE, partTime.annualFee(), 0.001); }
    @Test void partTimeStudyModeCorrect() { assertEquals("Part-time", partTime.studyMode()); }
    @Test void partTimeRoleCorrect() { assertEquals("Part-Time Student", partTime.role()); }
    @Test void partTimeEmployerCorrect() { assertEquals("WeThinkCode", partTime.employer()); }
    @Test void partTimeUpdateEmployerUpdatesValue() {
        partTime.updateEmployer("Accenture");
        assertEquals("Accenture", partTime.employer());
    }
    @Test void partTimeToStringContainsEmployer() { assertTrue(partTime.toString().contains("WeThinkCode")); }

    @Test void exchangeAnnualFeeCorrect() { assertEquals(ExchangeStudent.ANNUAL_FEE, exchange.annualFee(), 0.001); }
    @Test void exchangeStudyModeCorrect() { assertEquals("Exchange", exchange.studyMode()); }
    @Test void exchangeRoleIncludesHomeUniversity() { assertEquals("Exchange Student (MIT)", exchange.role()); }
    @Test void exchangeHomeUniversityCorrect() { assertEquals("MIT", exchange.homeUniversity()); }
    @Test void exchangeHostCountryCorrect() { assertEquals("USA", exchange.hostCountry()); }
    @Test void exchangeToStringContainsHomeUniversityAndCountry() {
        assertTrue(exchange.toString().contains("MIT"));
        assertTrue(exchange.toString().contains("USA"));
    }

    @Test void annualFeesAreDistinct() {
        assertNotEquals(FullTimeStudent.ANNUAL_FEE, PartTimeStudent.ANNUAL_FEE);
        assertNotEquals(FullTimeStudent.ANNUAL_FEE, ExchangeStudent.ANNUAL_FEE);
        assertNotEquals(PartTimeStudent.ANNUAL_FEE, ExchangeStudent.ANNUAL_FEE);
    }
}

// ===== GradeableTest.java =====
class GradeableTest {
    private FullTimeStudent fullTime;
    private PartTimeStudent partTime;

    @BeforeEach
    void setUp() {
        fullTime = new FullTimeStudent("Alice", "Dlamini", "alice@school.com", "071 000 0001", "S001", 2);
        partTime = new PartTimeStudent("Bob",   "Nkosi",   "bob@school.com",   "071 000 0002", "S002", 1, "WeThinkCode");
    }

    @Test void addAndRetrieveGrade() {
        fullTime.addGrade("Maths", 85);
        assertEquals(85, fullTime.getGrade("Maths"));
    }

    @Test void getGradeReturnsMinusOneForUnknownSubject() {
        assertEquals(-1, fullTime.getGrade("Physics"));
    }

    @Test void addGradeThrowsForGradeBelowZero() {
        assertThrows(IllegalArgumentException.class, () -> fullTime.addGrade("Maths", -1));
    }

    @Test void addGradeThrowsForGradeAbove100() {
        assertThrows(IllegalArgumentException.class, () -> fullTime.addGrade("Maths", 101));
    }

    @Test void calculateAverageCorrect() {
        fullTime.addGrade("Maths", 80);
        fullTime.addGrade("Science", 90);
        assertEquals(85.0, fullTime.calculateAverage(), 0.001);
    }

    @Test void calculateAverageReturnsZeroWhenNoGrades() {
        assertEquals(0.0, fullTime.calculateAverage(), 0.001);
    }

    @Test void partTimeStudentIsGradeable() {
        partTime.addGrade("Java", 75);
        assertEquals(75, partTime.getGrade("Java"));
    }

    @Test void fullTimeStudentImplementsGradeable() {
        assertInstanceOf(Gradeable.class, fullTime);
    }

    @Test void partTimeStudentImplementsGradeable() {
        assertInstanceOf(Gradeable.class, partTime);
    }
}
