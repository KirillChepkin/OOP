import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    @Test
    void constructorStoresStudentFields() {
        GradeBook gradeBook = new GradeBook();

        Student student = new Student(
                "Ivan Ivanov",
                "B01",
                StudyForm.PAID,
                gradeBook
        );

        assertEquals("Ivan Ivanov", student.getName());
        assertEquals("B01", student.getGroup());
        assertEquals(StudyForm.PAID, student.getStudyForm());
        assertSame(gradeBook, student.getGradeBook());
    }

    @Test
    void setGroupChangesStudentGroup() {
        Student student = createStudent();

        student.setGroup("B02");

        assertEquals("B02", student.getGroup());
    }

    @Test
    void setStudyFormChangesStudyForm() {
        Student student = createStudent();

        student.setStudyForm(StudyForm.BUDGET);

        assertEquals(StudyForm.BUDGET, student.getStudyForm());
    }

    @Test
    void canTransferToBudgetWhenPaidStudentHasTwoQualifyingSemesters() {
        GradeBook gradeBook = new GradeBook();
        gradeBook.addSemester(createSemester(1, Grade.GOOD));
        gradeBook.addSemester(createSemester(2, Grade.EXCELLENT));

        Student student = new Student(
                "Ivan Ivanov", "B01", StudyForm.PAID, gradeBook);

        assertTrue(student.canTransferToBudget());
    }

    @Test
    void cannotTransferToBudgetWhenStudentAlreadyStudiesOnBudget() {
        GradeBook gradeBook = new GradeBook();
        gradeBook.addSemester(createSemester(1, Grade.EXCELLENT));
        gradeBook.addSemester(createSemester(2, Grade.EXCELLENT));

        Student student = new Student(
                "Ivan Ivanov", "B01", StudyForm.BUDGET, gradeBook);

        assertFalse(student.canTransferToBudget());
    }

    @Test
    void cannotTransferToBudgetWhenThereIsOnlyOneSemester() {
        GradeBook gradeBook = new GradeBook();
        gradeBook.addSemester(createSemester(1, Grade.EXCELLENT));

        Student student = new Student(
                "Ivan Ivanov", "B01", StudyForm.PAID, gradeBook);

        assertFalse(student.canTransferToBudget());
    }

    @Test
    void cannotTransferToBudgetWhenThereAreNoSemesters() {
        Student student = createStudent();

        assertFalse(student.canTransferToBudget());
    }

    @Test
    void cannotTransferToBudgetWhenOneOfLastTwoSemestersDoesNotQualify() {
        GradeBook gradeBook = new GradeBook();
        gradeBook.addSemester(createSemester(1, Grade.EXCELLENT));
        gradeBook.addSemester(createSemester(2, Grade.SATISFACTORY));

        Student student = new Student(
                "Ivan Ivanov", "B01", StudyForm.PAID, gradeBook);

        assertFalse(student.canTransferToBudget());
    }

    @Test
    void canGetScholarshipDelegatesToGradeBook() {
        GradeBook gradeBook = new GradeBook();
        Semester semester = new Semester(1);
        semester.addAssessment(createAssessment(Grade.GOOD));
        gradeBook.addSemester(semester);

        Student student = new Student(
                "Ivan Ivanov", "B01", StudyForm.PAID, gradeBook);

        assertTrue(student.canGetScholarship());
    }

    @Test
    void cannotGetScholarshipWhenGradeBookDoesNotAllowIt() {
        Student student = createStudent();

        assertFalse(student.canGetScholarship());
    }

    @Test
    void canGetIncreasedScholarshipDelegatesToGradeBook() {
        GradeBook gradeBook = new GradeBook();
        Semester semester = new Semester(1);
        semester.addAssessment(createAssessment(Grade.EXCELLENT));
        gradeBook.addSemester(semester);

        Student student = new Student(
                "Ivan Ivanov", "B01", StudyForm.PAID, gradeBook);

        assertTrue(student.canGetIncreasedScholarship());
    }

    @Test
    void cannotGetIncreasedScholarshipWhenGradeBookDoesNotAllowIt() {
        Student student = createStudent();

        assertFalse(student.canGetIncreasedScholarship());
    }

    @Test
    void canGetRedDiplomaDelegatesToGradeBook() {
        GradeBook gradeBook = new GradeBook();
        Semester semester = new Semester(1);
        semester.addAssessment(createAssessment(Grade.EXCELLENT));

        gradeBook.addSemester(semester);
        gradeBook.setTotalAssessments(1);

        Student student = new Student(
                "Ivan Ivanov", "B01", StudyForm.PAID, gradeBook);

        assertTrue(student.canGetRedDiploma());
    }

    @Test
    void cannotGetRedDiplomaWhenGradeBookDoesNotAllowIt() {
        Student student = createStudent();

        assertFalse(student.canGetRedDiploma());
    }

    private Student createStudent() {
        return new Student(
                "Ivan Ivanov",
                "B01",
                StudyForm.PAID,
                new GradeBook()
        );
    }

    private Semester createSemester(int number, Grade grade) {
        Semester semester = new Semester(number);
        semester.addAssessment(createAssessment(grade));
        return semester;
    }

    private Assessment createAssessment(Grade grade) {
        Assessment assessment = new Assessment(
                "Subject", AssessmentType.EXAM);
        assessment.addAttempt(grade);
        return assessment;
    }
}