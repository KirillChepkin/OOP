import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * Tests for the GradeBook class.
 */
class GradeBookTest {

    @Test
    void semestersAreInitiallyEmpty() {
        GradeBook gradeBook = new GradeBook();

        assertTrue(gradeBook.getSemesters().isEmpty());
    }

    @Test
    void totalAssessmentsIsInitiallyZero() {
        GradeBook gradeBook = new GradeBook();

        assertEquals(0, gradeBook.getTotalAssessments());
    }

    @Test
    void addSemesterAddsSemesterToList() {
        GradeBook gradeBook = new GradeBook();
        Semester semester = new Semester(1);

        gradeBook.addSemester(semester);

        assertEquals(1, gradeBook.getSemesters().size());
        assertSame(semester, gradeBook.getSemesters().get(0));
    }

    @Test
    void getLastTwoSemestersReturnsTwoMostRecentSemesters() {
        GradeBook gradeBook = new GradeBook();
        Semester first = new Semester(1);
        Semester second = new Semester(2);
        Semester third = new Semester(3);

        gradeBook.addSemester(first);
        gradeBook.addSemester(third);
        gradeBook.addSemester(second);

        List<Semester> result = gradeBook.getLastTwoSemesters();

        assertEquals(2, result.size());
        assertSame(third, result.get(0));
        assertSame(second, result.get(1));
    }

    @Test
    void getLastTwoSemestersReturnsAllSemestersWhenThereAreLessThanTwo() {
        GradeBook gradeBook = new GradeBook();
        Semester semester = new Semester(1);
        gradeBook.addSemester(semester);

        List<Semester> result = gradeBook.getLastTwoSemesters();

        assertEquals(1, result.size());
        assertSame(semester, result.get(0));
    }

    @Test
    void getLastTwoSemestersReturnsEmptyListWhenThereAreNoSemesters() {
        GradeBook gradeBook = new GradeBook();

        assertTrue(gradeBook.getLastTwoSemesters().isEmpty());
    }

    @Test
    void calculatesAverageGradeAcrossAllAssessments() {
        final GradeBook gradeBook = new GradeBook();
        Semester first = new Semester(1);
        Semester second = new Semester(2);

        first.addAssessment(createAssessment(Grade.EXCELLENT));
        first.addAssessment(createAssessment(Grade.GOOD));
        second.addAssessment(createAssessment(Grade.SATISFACTORY));

        gradeBook.addSemester(first);
        gradeBook.addSemester(second);

        assertEquals(4.0, gradeBook.calculateAverageGrade(), 0.001);
    }

    @Test
    void ignoresAssessmentsWithoutGradesWhenCalculatingAverage() {
        GradeBook gradeBook = new GradeBook();
        Semester semester = new Semester(1);

        semester.addAssessment(createAssessment(Grade.EXCELLENT));
        semester.addAssessment(
                new Assessment("Mathematics", AssessmentType.EXAM));

        gradeBook.addSemester(semester);

        assertEquals(5.0, gradeBook.calculateAverageGrade(), 0.001);
    }

    @Test
    void returnsZeroAverageWhenThereAreNoAssessments() {
        GradeBook gradeBook = new GradeBook();

        assertEquals(0.0, gradeBook.calculateAverageGrade(), 0.001);
    }

    @Test
    void getCurrentSemesterReturnsSemesterWithHighestNumber() {
        GradeBook gradeBook = new GradeBook();
        Semester first = new Semester(1);
        Semester third = new Semester(3);
        Semester second = new Semester(2);

        gradeBook.addSemester(first);
        gradeBook.addSemester(third);
        gradeBook.addSemester(second);

        assertSame(third, gradeBook.getCurrentSemester());
    }

    @Test
    void getCurrentSemesterReturnsNullWhenThereAreNoSemesters() {
        GradeBook gradeBook = new GradeBook();

        assertNull(gradeBook.getCurrentSemester());
    }

    @Test
    void canGetScholarshipWhenCurrentSemesterQualifies() {
        GradeBook gradeBook = new GradeBook();
        Semester semester = new Semester(1);
        semester.addAssessment(createAssessment(Grade.GOOD));
        gradeBook.addSemester(semester);

        assertTrue(gradeBook.canGetScholarship());
    }

    @Test
    void cannotGetScholarshipWhenCurrentSemesterDoesNotQualify() {
        GradeBook gradeBook = new GradeBook();
        Semester semester = new Semester(1);
        semester.addAssessment(createAssessment(Grade.SATISFACTORY));
        gradeBook.addSemester(semester);

        assertFalse(gradeBook.canGetScholarship());
    }

    @Test
    void cannotGetScholarshipWhenThereAreNoSemesters() {
        GradeBook gradeBook = new GradeBook();

        assertFalse(gradeBook.canGetScholarship());
    }

    @Test
    void canGetIncreasedScholarshipWhenCurrentSemesterQualifies() {
        GradeBook gradeBook = new GradeBook();
        Semester semester = new Semester(1);
        semester.addAssessment(createAssessment(Grade.EXCELLENT));
        gradeBook.addSemester(semester);

        assertTrue(gradeBook.canGetIncreasedScholarship());
    }

    @Test
    void cannotGetIncreasedScholarshipWhenCurrentSemesterDoesNotQualify() {
        GradeBook gradeBook = new GradeBook();
        Semester semester = new Semester(1);
        semester.addAssessment(createAssessment(Grade.GOOD));
        gradeBook.addSemester(semester);

        assertFalse(gradeBook.canGetIncreasedScholarship());
    }

    @Test
    void cannotGetIncreasedScholarshipWhenThereAreNoSemesters() {
        GradeBook gradeBook = new GradeBook();

        assertFalse(gradeBook.canGetIncreasedScholarship());
    }

    @Test
    void cannotGetRedDiplomaWhenTotalAssessmentsIsZero() {
        GradeBook gradeBook = new GradeBook();
        gradeBook.addSemester(new Semester(1));

        assertFalse(gradeBook.canGetRedDiploma());
    }

    @Test
    void cannotGetRedDiplomaWhenThereAreNoSemesters() {
        GradeBook gradeBook = new GradeBook();
        gradeBook.setTotalAssessments(5);

        assertFalse(gradeBook.canGetRedDiploma());
    }

    @Test
    void canGetRedDiplomaWhenProjectedExcellentPercentageIs75Percent() {
        GradeBook gradeBook = new GradeBook();
        Semester semester = new Semester(1);

        semester.addAssessment(createAssessment(Grade.EXCELLENT));
        semester.addAssessment(createAssessment(Grade.GOOD));

        gradeBook.addSemester(semester);
        gradeBook.setTotalAssessments(4);

        assertTrue(gradeBook.canGetRedDiploma());
    }

    @Test
    void cannotGetRedDiplomaWhenProjectedExcellentPercentageIsBelow75Percent() {
        GradeBook gradeBook = new GradeBook();
        Semester semester = new Semester(1);

        semester.addAssessment(createAssessment(Grade.GOOD));
        semester.addAssessment(createAssessment(Grade.GOOD));

        gradeBook.addSemester(semester);
        gradeBook.setTotalAssessments(4);

        assertFalse(gradeBook.canGetRedDiploma());
    }

    @Test
    void cannotGetRedDiplomaWhenThereIsOneSatisfactoryGrade() {
        GradeBook gradeBook = new GradeBook();
        Semester semester = new Semester(1);

        semester.addAssessment(createAssessment(Grade.EXCELLENT));
        semester.addAssessment(createAssessment(Grade.SATISFACTORY));

        gradeBook.addSemester(semester);
        gradeBook.setTotalAssessments(2);

        assertFalse(gradeBook.canGetRedDiploma());
    }

    @Test
    void canGetRedDiplomaWhenFinalWorkIsExcellent() {
        GradeBook gradeBook = new GradeBook();
        Semester semester = new Semester(1);

        semester.addAssessment(createAssessment(Grade.EXCELLENT));

        gradeBook.addSemester(semester);
        gradeBook.setFinalWork(new FinalWork("Thesis", Grade.EXCELLENT));
        gradeBook.setTotalAssessments(2);

        assertTrue(gradeBook.canGetRedDiploma());
    }

    @Test
    void cannotGetRedDiplomaWhenFinalWorkIsNotExcellent() {
        GradeBook gradeBook = new GradeBook();
        Semester semester = new Semester(1);

        semester.addAssessment(createAssessment(Grade.EXCELLENT));

        gradeBook.addSemester(semester);
        gradeBook.setFinalWork(new FinalWork("Thesis", Grade.GOOD));
        gradeBook.setTotalAssessments(2);

        assertFalse(gradeBook.canGetRedDiploma());
    }

    @Test
    void cannotGetRedDiplomaWhenCompletedAssessmentsExceedTotalAssessments() {
        GradeBook gradeBook = new GradeBook();
        Semester semester = new Semester(1);

        semester.addAssessment(createAssessment(Grade.EXCELLENT));
        semester.addAssessment(createAssessment(Grade.EXCELLENT));

        gradeBook.addSemester(semester);
        gradeBook.setTotalAssessments(1);

        assertFalse(gradeBook.canGetRedDiploma());
    }

    private Assessment createAssessment(Grade grade) {
        Assessment assessment = new Assessment(
                "Subject", AssessmentType.EXAM);
        assessment.addAttempt(grade);
        return assessment;
    }
}