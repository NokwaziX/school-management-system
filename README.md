# 🏫 School Management System — Java OOP Assessment

## Overview
In this assessment you will design and implement a school management system in Java. The system manages **Students** and **Staff** through a shared class hierarchy rooted at `Person`.

This assessment increases hierarchy depth — `Staff` now has **three levels** of specialisation.

| Principle / Concept | Where you'll apply it |
|---|---|
| Encapsulation | Private fields, controlled getters/setters, immutable fields |
| Inheritance | Three-level staff hierarchy: `Person → Staff → TeachingStaff/SupportStaff → concrete types` |
| Polymorphism | `role()`, `annualFee()`, `monthlySalary()` behave differently per type |
| Abstraction | `Person`, `Student`, `Staff`, `TeachingStaff`, `SupportStaff` are abstract |
| Interfaces | `Gradeable` — implemented by `FullTimeStudent` and `PartTimeStudent` |

---

## Class Hierarchy

```
Person  (abstract)
├── Student  (abstract)
│   ├── FullTimeStudent   (implements Gradeable)
│   ├── PartTimeStudent   (implements Gradeable)
│   └── ExchangeStudent
└── Staff  (abstract)
    ├── TeachingStaff  (abstract)
    │   ├── Teacher
    │   └── HeadOfDepartment
    └── SupportStaff  (abstract)
        └── Administrator

Gradeable  (interface)
```

---

## Project Structure

```
we-school/
  pom.xml
  src/
    main/java/za/co/wethinkcode/
      Main.java
      model/
        Person.java
        Gradeable.java
        Student.java
        FullTimeStudent.java
        PartTimeStudent.java
        ExchangeStudent.java
        Staff.java
        TeachingStaff.java
        SupportStaff.java
        Teacher.java
        HeadOfDepartment.java
        Administrator.java
      service/
        SchoolManager.java
    test/java/za/co/wethinkcode/
      PersonTest.java
      StudentTest.java
      StaffTest.java
      GradeableTest.java
      SchoolManagerTest.java
```

> Do **NOT** modify any test files or `Main.java`.

---

## Implementation Steps

### Step 1 — `Person` (Abstract)

Same as previous assessments — `firstName`, `lastName`, `email`, `phoneNumber`, abstract `role()`.

---

### Step 2 — `Gradeable` (Interface)

```java
public interface Gradeable {
    void addGrade(String subject, int grade);   // grade must be 0–100, else IllegalArgumentException
    int getGrade(String subject);               // returns -1 if subject not found
    double calculateAverage();                  // returns 0.0 if no grades recorded
}
```

---

### Step 3 — `Student` (Abstract)

#### Additional Fields
| Field | Type | Details |
|---|---|---|
| `studentId` | String | Private and immutable |
| `enrolled` | boolean | Private; defaults to `true` |
| `yearOfStudy` | int | Private |

#### Constructor
Accepts `firstName`, `lastName`, `email`, `phoneNumber`, `studentId`, `yearOfStudy`.

#### Methods
| Method | Details |
|---|---|
| `studentId()` | No setter |
| `isEnrolled()` / `setEnrolled(boolean)` | Getter and setter |
| `yearOfStudy()` / `updateYearOfStudy(int)` | Getter and setter. Throws `IllegalArgumentException` if value < 1 |
| `toString()` | Extends parent with `studentId`, `yearOfStudy`, and enrolled status |
| `annualFee()` | Abstract |
| `studyMode()` | Abstract. Returns e.g. `"Full-time"`, `"Part-time"` |

---

### Step 4 — `FullTimeStudent`, `PartTimeStudent`, `ExchangeStudent`

#### FullTimeStudent (implements Gradeable)
| Detail | Value |
|---|---|
| Extra field | `grades` — `Map<String, Integer>` — private |
| `ANNUAL_FEE` | `public static final double ANNUAL_FEE = 45_000.00` |
| `annualFee()` | Returns `ANNUAL_FEE` |
| `studyMode()` | Returns `"Full-time"` |
| `role()` | Returns `"Full-Time Student"` |
| `addGrade(String, int)` | Stores grade; throws `IllegalArgumentException` if grade < 0 or > 100 |
| `getGrade(String)` | Returns grade or `-1` if not found |
| `calculateAverage()` | Returns average of all grades, or `0.0` if none |
| `toString()` | Includes `"Full-Time Student"` and year of study |

#### PartTimeStudent (implements Gradeable)
| Detail | Value |
|---|---|
| Extra field | `grades` — `Map<String, Integer>` — private. `employer` (String) — mutable |
| `ANNUAL_FEE` | `public static final double ANNUAL_FEE = 28_000.00` |
| `annualFee()` | Returns `ANNUAL_FEE` |
| `studyMode()` | Returns `"Part-time"` |
| `role()` | Returns `"Part-Time Student"` |
| Gradeable methods | Same logic as `FullTimeStudent` |
| `employer()` / `updateEmployer(String)` | Getter and setter |
| `toString()` | Includes `"Part-Time Student"` and employer |

#### ExchangeStudent
| Detail | Value |
|---|---|
| Extra field | `homeUniversity` (String) — immutable. `hostCountry` (String) — immutable |
| Constructor | Accepts all `Student` params plus `homeUniversity` and `hostCountry` |
| `ANNUAL_FEE` | `public static final double ANNUAL_FEE = 60_000.00` |
| `annualFee()` | Returns `ANNUAL_FEE` |
| `studyMode()` | Returns `"Exchange"` |
| `role()` | Returns `"Exchange Student (" + homeUniversity + ")"` |
| `toString()` | Includes home university and host country |

---

### Step 5 — `Staff` (Abstract)

Same structure as previous assessments — `employeeId`, `yearsOfService`, abstract `monthlySalary()`, abstract `duties()`.

---

### Step 6 — `TeachingStaff` (Abstract) and `SupportStaff` (Abstract)

#### TeachingStaff (extends Staff)
Additional abstract method:
```java
public abstract String subjectArea();
```
No extra fields. Passes through constructor to `Staff`.

#### SupportStaff (extends Staff)
Additional abstract method:
```java
public abstract String department();
```
No extra fields. Passes through constructor to `Staff`.

---

### Step 7 — `Teacher`, `HeadOfDepartment`, `Administrator`

#### Teacher (extends TeachingStaff)
| Detail | Value |
|---|---|
| Extra field | `subjectArea` (String) — mutable |
| `BASE_SALARY` | `public static final double BASE_SALARY = 25_000.00` |
| `SALARY_PER_YEAR` | `public static final double SALARY_PER_YEAR = 800.00` |
| `monthlySalary()` | Returns `BASE_SALARY + (yearsOfService × SALARY_PER_YEAR)` |
| `duties()` | Returns `"Lesson delivery, assessment, and learner support"` |
| `role()` | Returns `"Teacher (" + subjectArea + ")"` |
| `subjectArea()` | Returns subject area |
| `updateSubjectArea(String)` | Updates subject area |

#### HeadOfDepartment (extends TeachingStaff)
| Detail | Value |
|---|---|
| Extra fields | `subjectArea` (String) — mutable. `departmentName` (String) — mutable |
| `BASE_SALARY` | `public static final double BASE_SALARY = 38_000.00` |
| `SALARY_PER_YEAR` | `public static final double SALARY_PER_YEAR = 1_000.00` |
| `monthlySalary()` | Returns `BASE_SALARY + (yearsOfService × SALARY_PER_YEAR)` |
| `duties()` | Returns `"Department leadership, curriculum planning, and staff mentoring"` |
| `role()` | Returns `"Head of Department (" + departmentName + ")"` |
| `subjectArea()` | Returns subject area |

#### Administrator (extends SupportStaff)
| Detail | Value |
|---|---|
| Extra field | `department` (String) — mutable |
| `MONTHLY_SALARY` | `public static final double MONTHLY_SALARY = 18_000.00` |
| `monthlySalary()` | Returns `MONTHLY_SALARY` — fixed |
| `duties()` | Returns `"Administrative support, record keeping, and scheduling"` |
| `role()` | Returns `"Administrator (" + department + ")"` |
| `department()` | Returns department |
| `updateDepartment(String)` | Updates department |

---

### Step 8 — `SchoolManager`

#### Methods
| Method | Details |
|---|---|
| `addStudent(Student)` | Adds student |
| `removeStudent(String studentId)` | Removes by ID. Throws if not found |
| `findStudent(String studentId)` | Returns `Student` or `null` |
| `students()` | Returns unmodifiable list |
| `enrolledStudents()` | Returns list of enrolled students |
| `addStaff(Staff)` | Adds staff |
| `findStaff(String employeeId)` | Returns `Staff` or `null` |
| `staffList()` | Returns unmodifiable list |
| `totalAnnualStudentRevenue()` | Sums `annualFee()` for all enrolled students |
| `totalMonthlyStaffCost()` | Sums `monthlySalary()` for all staff |
| `printAllRoles()` | Prints `role()` for every person |
| `schoolName()` | Returns school name |

---

## Comprehension Questions

**Question 1 — Object-Oriented Programming (10 marks)**
Your team lead is reviewing your code and asks you to walk them through the four core OOP principles — Encapsulation, Abstraction, Inheritance, and Polymorphism. For each principle, explain what it is, how you would identify it when reading through a codebase, and what it is used for.

**Question 2 — Problem Statements (10 marks)**
You have just joined a development team and been handed a vague brief for a new feature. A senior developer tells you to write a problem statement before writing a single line of code. Explain what a problem statement is, what it should contain, and why it is important to define it clearly before development begins.

**Question 3 — Test-Driven Development (10 marks)**
A junior developer on your team has never heard of TDD and asks you to explain it. Describe the process and the cycle that governs it, what happens at each stage, why tests are written before the implementation, and what effect this has on the quality and design of the code produced.

**Question 4 — The Super Constructor (10 marks)**
A classmate is getting a compilation error they cannot explain — their subclass constructor is failing and they do not understand why. Explain what the super constructor is, why it exists, and how it is used. Use a short code example to support your explanation.

**Question 5 — Technical Reflection (10 marks)**
Reflect on a project you have worked on during this programme. Describe it from a technical perspective, addressing the architecture, how OOP principles were applied, how components communicated, and how correctness was ensured through testing.

---

Study hard! 📝
