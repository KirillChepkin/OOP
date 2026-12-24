import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

/**
 * Tests for the Semester class.
 */
class SemesterTest {

    @Test
    void constructorStoresSemesterNumber() {
        Semester semester = new Semester(2);

        assertEquals(2, semester.getNumber());
    }

    @Test
    void assessmentsAreInitiallyEmpty() {
        Semester semester = new Semester(1);

        assertTrue(semester.getAssessments().isEmpty());
    }

    @Test
    void addAssessmentAddsAssessmentToList() {
        Semester semester = new Semester(1);
        Assessment assessment = new Assessment(
                "Mathematics", AssessmentType.EXAM);


        semester.addAssessment(assessment);

        assertEquals(1, semester.getAssessments().size());
        assertSame(assessment, semester.getAssessments().get(0));
    }

    @Test
    void allowsTransferToBudgetWhenAllExamsAreGoodOrExcellent() {
        Semester semester = new Semester(1);
        semester.addAssessment(createAssessment(
                AssessmentType.EXAM, Grade.GOOD));
        semester.addAssessment(createAssessment(
                AssessmentType.EXAM, Grade.EXCELLENT));

        assertTrue(semester.allowsTransferToBudget());
    }

    @Test
    void doesNotAllowTransferToBudgetWhenExamIsSatisfactory() {
        Semester semester = new Semester(1);
        semester.addAssessment(createAssessment(
                AssessmentType.EXAM, Grade.SATISFACTORY));

        assertFalse(semester.allowsTransferToBudget());
    }

    @Test
    void doesNotAllowTransferToBudgetWhenExamIsFailed() {
        Semester semester = new Semester(1);
        semester.addAssessment(createAssessment(
                AssessmentType.EXAM, Grade.FAILED));

        assertFalse(semester.allowsTransferToBudget());
    }

    @Test
    void allowsTransferToBudgetWhenOnlyCreditsArePresent() {
        Semester semester = new Semester(1);
        semester.addAssessment(createAssessment(
                AssessmentType.DIFFERENTIATED_CREDIT, Grade.SATISFACTORY));

        assertTrue(semester.allowsTransferToBudget());
    }

    @Test
    void computesAverageGrade() {
        Semester semester = new Semester(1);
        semester.addAssessment(createAssessment(
                AssessmentType.EXAM, Grade.EXCELLENT));
        semester.addAssessment(createAssessment(
                AssessmentType.EXAM, Grade.GOOD));
        semester.addAssessment(createAssessment(
                AssessmentType.EXAM, Grade.SATISFACTORY));

        assertEquals(4.0, semester.computeAverageGrade(), 0.001);
    }

    @Test
    void throwsExceptionWhenComputingAverageOfEmptySemester() {
        Semester semester = new Semester(1);

        assertThrows(
                IllegalStateException.class,
                semester::computeAverageGrade
        );
    }

    @Test
    void qualifiesForScholarshipWhenAllAssessmentsAreGoodOrExcellent() {
        Semester semester = new Semester(1);
        semester.addAssessment(createAssessment(
                AssessmentType.EXAM, Grade.GOOD));
        semester.addAssessment(createAssessment(
                AssessmentType.DIFFERENTIATED_CREDIT, Grade.EXCELLENT));

        assertTrue(semester.qualifiesForScholarship());
    }

    @Test
    void doesNotQualifyForScholarshipWhenAssessmentIsSatisfactory() {
        Semester semester = new Semester(1);
        semester.addAssessment(createAssessment(
                AssessmentType.EXAM, Grade.EXCELLENT));
        semester.addAssessment(createAssessment(
                AssessmentType.DIFFERENTIATED_CREDIT, Grade.SATISFACTORY));

        assertFalse(semester.qualifiesForScholarship());
    }

    @Test
    void doesNotQualifyForScholarshipWhenSemesterIsEmpty() {
        Semester semester = new Semester(1);

        assertFalse(semester.qualifiesForScholarship());
    }

    @Test
    void qualifiesForIncreasedScholarshipWhenAllExamsAreExcellent() {
        Semester semester = new Semester(1);
        semester.addAssessment(createAssessment(
                AssessmentType.EXAM, Grade.EXCELLENT));
        semester.addAssessment(createAssessment(
                AssessmentType.DIFFERENTIATED_CREDIT, Grade.GOOD));

        assertTrue(semester.qualifiesForIncreasedScholarship());
    }

    @Test
    void doesNotQualifyForIncreasedScholarshipWhenExamIsGood() {
        Semester semester = new Semester(1);
        semester.addAssessment(createAssessment(
                AssessmentType.EXAM, Grade.GOOD));

        assertFalse(semester.qualifiesForIncreasedScholarship());
    }

    @Test
    void doesNotQualifyForIncreasedScholarshipWhenCreditIsSatisfactory() {
        Semester semester = new Semester(1);
        semester.addAssessment(createAssessment(
                AssessmentType.EXAM, Grade.EXCELLENT));
        semester.addAssessment(createAssessment(
                AssessmentType.DIFFERENTIATED_CREDIT, Grade.SATISFACTORY));

        assertFalse(semester.qualifiesForIncreasedScholarship());
    }

    @Test
    void doesNotQualifyForIncreasedScholarshipWhenSemesterIsEmpty() {
        Semester semester = new Semester(1);

        assertFalse(semester.qualifiesForIncreasedScholarship());
    }

    @Test
    void countsExcellentGrades() {
        Semester semester = new Semester(1);
        semester.addAssessment(createAssessment(
                AssessmentType.EXAM, Grade.EXCELLENT));
        semester.addAssessment(createAssessment(
                AssessmentType.EXAM, Grade.GOOD));
        semester.addAssessment(createAssessment(
                AssessmentType.DIFFERENTIATED_CREDIT, Grade.EXCELLENT));

        assertEquals(2, semester.countExcellentGrades());
    }

    @Test
    void countsOnlyLatestGradesWhenCountingExcellentGrades() {
        Semester semester = new Semester(1);
        Assessment assessment = new Assessment(
                "Mathematics", AssessmentType.EXAM);
        assessment.addAttempt(Grade.EXCELLENT);
        assessment.addAttempt(Grade.GOOD);
        semester.addAssessment(assessment);

        assertEquals(0, semester.countExcellentGrades());
    }

    @Test
    void detectsSatisfactoryGrades() {
        Semester semester = new Semester(1);
        semester.addAssessment(createAssessment(
                AssessmentType.EXAM, Grade.EXCELLENT));
        semester.addAssessment(createAssessment(
                AssessmentType.EXAM, Grade.SATISFACTORY));

        assertTrue(semester.hasSatisfactoryGrades());
    }

    @Test
    void doesNotDetectSatisfactoryGradeWhenThereAreNone() {
        Semester semester = new Semester(1);
        semester.addAssessment(createAssessment(
                AssessmentType.EXAM, Grade.EXCELLENT));
        semester.addAssessment(createAssessment(
                AssessmentType.EXAM, Grade.GOOD));

        assertFalse(semester.hasSatisfactoryGrades());
    }

    @Test
    void doesNotDetectPreviousSatisfactoryGradeWhenLatestGradeIsGood() {
        Semester semester = new Semester(1);
        Assessment assessment = new Assessment(
                "Mathematics", AssessmentType.EXAM);
        assessment.addAttempt(Grade.SATISFACTORY);
        assessment.addAttempt(Grade.GOOD);
        semester.addAssessment(assessment);

        assertFalse(semester.hasSatisfactoryGrades());
    }

    private Assessment createAssessment(
            AssessmentType type, Grade grade) {
        Assessment assessment = new Assessment("Subject", type);
        assessment.addAttempt(grade);
        return assessment;
    }
}