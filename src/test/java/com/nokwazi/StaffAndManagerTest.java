// ===== StaffTest.java =====
package za.co.wethinkcode;

import za.co.wethinkcode.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StaffTest {
    private Teacher          teacher;
    private HeadOfDepartment hod;
    private Administrator    admin;

    @BeforeEach
    void setUp() {
        teacher = new Teacher("Dave",  "Sithole", "dave@school.com", "071 000 0004", "E001", 5, "Mathematics");
        hod     = new HeadOfDepartment("Fatima","Osman",  "fatima@school.com","071 000 0006","E003",10,"Science","Science Dept");
        admin   = new Administrator("Eve", "Khumalo", "eve@school.com", "071 000 0005", "E002", 2, "Finance");
    }

    @Test void staffIsSubclassOfPerson() {
        assertInstanceOf(Person.class, teacher);
        assertInstanceOf(Person.class, hod);
        assertInstanceOf(Person.class, admin);
    }

    @Test void teacherIsSubclassOfTeachingStaff() { assertInstanceOf(TeachingStaff.class, teacher); }
    @Test void hodIsSubclassOfTeachingStaff() { assertInstanceOf(TeachingStaff.class, hod); }
    @Test void adminIsSubclassOfSupportStaff() { assertInstanceOf(SupportStaff.class, admin); }

    @Test void employeeIdsCorrect() {
        assertEquals("E001", teacher.employeeId());
        assertEquals("E002", admin.employeeId());
        assertEquals("E003", hod.employeeId());
    }

    @Test void updateYearsOfServiceThrowsForNegative() {
        assertThrows(IllegalArgumentException.class, () -> teacher.updateYearsOfService(-1));
    }

    @Test void teacherMonthlySalaryCorrect() {
        assertEquals(Teacher.BASE_SALARY + (5 * Teacher.SALARY_PER_YEAR), teacher.monthlySalary(), 0.001);
    }

    @Test void teacherDutiesCorrect() {
        assertEquals("Lesson delivery, assessment, and learner support", teacher.duties());
    }

    @Test void teacherRoleIncludesSubjectArea() {
        assertEquals("Teacher (Mathematics)", teacher.role());
    }

    @Test void teacherSubjectAreaCorrect() { assertEquals("Mathematics", teacher.subjectArea()); }

    @Test void teacherUpdateSubjectAreaUpdatesRole() {
        teacher.updateSubjectArea("English");
        assertEquals("Teacher (English)", teacher.role());
    }

    @Test void hodMonthlySalaryCorrect() {
        assertEquals(HeadOfDepartment.BASE_SALARY + (10 * HeadOfDepartment.SALARY_PER_YEAR), hod.monthlySalary(), 0.001);
    }

    @Test void hodDutiesCorrect() {
        assertEquals("Department leadership, curriculum planning, and staff mentoring", hod.duties());
    }

    @Test void hodRoleIncludesDepartment() {
        assertEquals("Head of Department (Science Dept)", hod.role());
    }

    @Test void adminMonthlySalaryFixed() {
        assertEquals(Administrator.MONTHLY_SALARY, admin.monthlySalary(), 0.001);
    }

    @Test void adminMonthlySalaryDoesNotChangeWithYears() {
        admin.updateYearsOfService(20);
        assertEquals(Administrator.MONTHLY_SALARY, admin.monthlySalary(), 0.001);
    }

    @Test void adminDutiesCorrect() {
        assertEquals("Administrative support, record keeping, and scheduling", admin.duties());
    }

    @Test void adminRoleIncludesDepartment() {
        assertEquals("Administrator (Finance)", admin.role());
    }

    @Test void adminUpdateDepartmentUpdatesRole() {
        admin.updateDepartment("HR");
        assertEquals("Administrator (HR)", admin.role());
    }
}

// ===== SchoolManagerTest.java =====
class SchoolManagerTest {
    private SchoolManager    school;
    private FullTimeStudent  fullTime;
    private PartTimeStudent  partTime;
    private ExchangeStudent  exchange;
    private Teacher          teacher;
    private Administrator    admin;

    @BeforeEach
    void setUp() {
        school   = new SchoolManager("WeThinkCode Academy");
        fullTime = new FullTimeStudent("Alice", "Dlamini", "alice@school.com", "071 000 0001", "S001", 2);
        partTime = new PartTimeStudent("Bob",   "Nkosi",   "bob@school.com",   "071 000 0002", "S002", 1, "WeThinkCode");
        exchange = new ExchangeStudent("Carol", "Botha",   "carol@school.com", "071 000 0003", "S003", 3, "MIT", "USA");
        teacher  = new Teacher("Dave",  "Sithole", "dave@school.com", "071 000 0004", "E001", 5, "Mathematics");
        admin    = new Administrator("Eve", "Khumalo", "eve@school.com", "071 000 0005", "E002", 2, "Finance");
    }

    @Test void schoolNameCorrect() { assertEquals("WeThinkCode Academy", school.schoolName()); }
    @Test void addStudentIncreasesCount() { school.addStudent(fullTime); assertEquals(1, school.students().size()); }
    @Test void studentsReturnsUnmodifiableView() {
        school.addStudent(fullTime);
        assertThrows(UnsupportedOperationException.class, () -> school.students().add(partTime));
    }
    @Test void findStudentReturnsCorrect() {
        school.addStudent(fullTime);
        assertEquals("Alice", school.findStudent("S001").firstName());
    }
    @Test void findStudentReturnsNullForUnknown() { assertNull(school.findStudent("UNKNOWN")); }
    @Test void removeStudentDecreasesCount() {
        school.addStudent(fullTime);
        school.addStudent(partTime);
        school.removeStudent("S001");
        assertEquals(1, school.students().size());
    }
    @Test void removeStudentThrowsForUnknown() {
        assertThrows(IllegalArgumentException.class, () -> school.removeStudent("UNKNOWN"));
    }
    @Test void enrolledStudentsReturnsOnlyEnrolled() {
        school.addStudent(fullTime);
        school.addStudent(partTime);
        partTime.setEnrolled(false);
        assertEquals(1, school.enrolledStudents().size());
    }
    @Test void totalAnnualRevenueSumsEnrolledStudents() {
        school.addStudent(fullTime);
        school.addStudent(partTime);
        school.addStudent(exchange);
        double expected = FullTimeStudent.ANNUAL_FEE + PartTimeStudent.ANNUAL_FEE + ExchangeStudent.ANNUAL_FEE;
        assertEquals(expected, school.totalAnnualStudentRevenue(), 0.001);
    }
    @Test void totalAnnualRevenueExcludesUnenrolled() {
        school.addStudent(fullTime);
        school.addStudent(partTime);
        partTime.setEnrolled(false);
        assertEquals(FullTimeStudent.ANNUAL_FEE, school.totalAnnualStudentRevenue(), 0.001);
    }
    @Test void totalMonthlyStaffCostCorrect() {
        school.addStaff(teacher);
        school.addStaff(admin);
        assertEquals(teacher.monthlySalary() + admin.monthlySalary(), school.totalMonthlyStaffCost(), 0.001);
    }
    @Test void printAllRolesDoesNotThrow() {
        school.addStudent(fullTime);
        school.addStaff(teacher);
        assertDoesNotThrow(() -> school.printAllRoles());
    }
}
