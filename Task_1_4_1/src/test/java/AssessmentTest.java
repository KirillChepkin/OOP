import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AssessmentTest {

    @Test
    void constructorStoresSubjectNameAndType() {
        Assessment assessment = new Assessment(
                "Mathematics",
                AssessmentType.EXAM
        );

        assertEquals("Mathematics", assessment.getSubjectName());
        assertEquals(AssessmentType.EXAM, assessment.getType());
    }

    @Test
    void attemptsAreInitiallyEmpty() {
        Assessment assessment = new Assessment(
                "Mathematics",
                AssessmentType.EXAM
        );

        assertTrue(assessment.getAttempts().isEmpty());
    }

    @Test
    void getLastGradeReturnsNullWhenNoAttemptsExist() {
        Assessment assessment = new Assessment(
                "Mathematics",
                AssessmentType.EXAM
        );

        assertNull(assessment.getLastGrade());
    }

    @Test
    void addAttemptStoresGrade() {
        Assessment assessment = new Assessment(
                "Mathematics",
                AssessmentType.EXAM
        );

        assessment.addAttempt(Grade.EXCELLENT);

        assertEquals(1, assessment.getAttempts().size());
        assertEquals(Grade.EXCELLENT, assessment.getLastGrade());
    }

    @Test
    void getLastGradeReturnsMostRecentAttempt() {
        Assessment assessment = new Assessment(
                "Mathematics",
                AssessmentType.EXAM
        );

        assessment.addAttempt(Grade.SATISFACTORY);
        assessment.addAttempt(Grade.GOOD);
        assessment.addAttempt(Grade.EXCELLENT);

        assertEquals(Grade.EXCELLENT, assessment.getLastGrade());
    }

    @Test
    void allowsScholarshipWhenLastGradeIsGood() {
        Assessment assessment = new Assessment(
                "Mathematics",
                AssessmentType.EXAM
        );

        assessment.addAttempt(Grade.GOOD);

        assertTrue(assessment.allowsScholarship());
    }

    @Test
    void allowsScholarshipWhenLastGradeIsExcellent() {
        Assessment assessment = new Assessment(
                "Mathematics",
                AssessmentType.EXAM
        );

        assessment.addAttempt(Grade.EXCELLENT);

        assertTrue(assessment.allowsScholarship());
    }

    @Test
    void doesNotAllowScholarshipWhenLastGradeIsSatisfactory() {
        Assessment assessment = new Assessment(
                "Mathematics",
                AssessmentType.EXAM
        );

        assessment.addAttempt(Grade.SATISFACTORY);

        assertFalse(assessment.allowsScholarship());
    }

    @Test
    void doesNotAllowScholarshipWhenLastGradeIsFailed() {
        Assessment assessment = new Assessment(
                "Mathematics",
                AssessmentType.EXAM
        );

        assessment.addAttempt(Grade.FAILED);

        assertFalse(assessment.allowsScholarship());
    }

    @Test
    void doesNotAllowScholarshipWhenNoAttemptsExist() {
        Assessment assessment = new Assessment(
                "Mathematics",
                AssessmentType.EXAM
        );

        assertFalse(assessment.allowsScholarship());
    }

    @Test
    void allowsIncreasedScholarshipForExamWithExcellentGrade() {
        Assessment assessment = new Assessment(
                "Mathematics",
                AssessmentType.EXAM
        );

        assessment.addAttempt(Grade.EXCELLENT);

        assertTrue(assessment.allowsIncreasedScholarship());
    }

    @Test
    void doesNotAllowIncreasedScholarshipForExamWithGoodGrade() {
        Assessment assessment = new Assessment(
                "Mathematics",
                AssessmentType.EXAM
        );

        assessment.addAttempt(Grade.GOOD);

        assertFalse(assessment.allowsIncreasedScholarship());
    }

    @Test
    void allowsIncreasedScholarshipForCreditWithGoodGrade() {
        Assessment assessment = new Assessment(
                "Programming",
                AssessmentType.DIFFERENTIATED_CREDIT
        );

        assessment.addAttempt(Grade.GOOD);

        assertTrue(assessment.allowsIncreasedScholarship());
    }

    @Test
    void allowsIncreasedScholarshipForCreditWithExcellentGrade() {
        Assessment assessment = new Assessment(
                "Programming",
                AssessmentType.DIFFERENTIATED_CREDIT
        );

        assessment.addAttempt(Grade.EXCELLENT);

        assertTrue(assessment.allowsIncreasedScholarship());
    }

    @Test
    void doesNotAllowIncreasedScholarshipForCreditWithSatisfactoryGrade() {
        Assessment assessment = new Assessment(
                "Programming",
                AssessmentType.DIFFERENTIATED_CREDIT
        );

        assessment.addAttempt(Grade.SATISFACTORY);

        assertFalse(assessment.allowsIncreasedScholarship());
    }

    @Test
    void doesNotAllowIncreasedScholarshipWhenNoAttemptsExist() {
        Assessment assessment = new Assessment(
                "Mathematics",
                AssessmentType.EXAM
        );

        assertFalse(assessment.allowsIncreasedScholarship());
    }

    @Test
    void scholarshipEligibilityUsesLastAttempt() {
        Assessment assessment = new Assessment(
                "Mathematics",
                AssessmentType.EXAM
        );

        assessment.addAttempt(Grade.SATISFACTORY);
        assessment.addAttempt(Grade.GOOD);

        assertTrue(assessment.allowsScholarship());
        assertFalse(assessment.allowsIncreasedScholarship());
    }

    @Test
    void increasedScholarshipEligibilityUsesLastAttempt() {
        Assessment assessment = new Assessment(
                "Programming",
                AssessmentType.DIFFERENTIATED_CREDIT
        );

        assessment.addAttempt(Grade.FAILED);
        assessment.addAttempt(Grade.EXCELLENT);

        assertTrue(assessment.allowsScholarship());
        assertTrue(assessment.allowsIncreasedScholarship());
    }
}