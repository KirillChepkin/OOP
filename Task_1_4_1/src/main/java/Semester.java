import java.util.ArrayList;
import java.util.List;

import lombok.Getter;

/**
 * Represents an academic semester and its assessments.
 */
public class Semester {
    @Getter
    private final int number;

    @Getter
    private final List<Assessment> assessments = new ArrayList<>();

    /**
     * Creates a semester with the specified number.
     *
     * @param number semester number
     */
    public Semester(int number) {
        this.number = number;
    }

    /**
     * Adds an assessment to this semester.
     *
     * @param assessment assessment to add
     */
    public void addAssessment(Assessment assessment) {
        assessments.add(assessment);
    }

    /**
     * Checks whether all exams in this semester allow a transfer to a budget-funded place.
     *
     * @return true if all exams have a grade of GOOD or EXCELLENT
     */
    public boolean allowsTransferToBudget() {
        return assessments.stream()
                .filter(assessment ->
                        assessment.getType() == AssessmentType.EXAM)
                .allMatch(assessment ->
                        assessment.getLastGrade() == Grade.GOOD
                                || assessment.getLastGrade() == Grade.EXCELLENT);
    }

    /**
     * Calculates the average grade for this semester.
     *
     * @return average grade
     * @throws IllegalStateException if the semester has no assessments
     */
    public double computeAverageGrade() {
        if (assessments.size() == 0) {
            throw new IllegalStateException("No assessments in this semester.");
        }

        double accumulator = 0;
        for (Assessment assessment : assessments) {
            accumulator += assessment.getLastGrade().getValue();
        }

        return accumulator / assessments.size();
    }

    /**
     * Checks whether all assessments in this semester allow an ordinary scholarship.
     *
     * @return true if all assessments qualify and the semester is not empty
     */
    public boolean qualifiesForScholarship() {
        return !assessments.isEmpty()
                && assessments.stream()
                .allMatch(Assessment::allowsScholarship);
    }

    /**
     * Checks whether all assessments in this semester allow an increased scholarship.
     *
     * @return true if all assessments qualify and the semester is not empty
     */
    public boolean qualifiesForIncreasedScholarship() {
        return !assessments.isEmpty()
                && assessments.stream()
                .allMatch(Assessment::allowsIncreasedScholarship);
    }

    /**
     * Counts the excellent grades among the latest assessment attempts.
     *
     * @return number of excellent grades
     */
    public long countExcellentGrades() {
        return assessments.stream()
                .filter(assessment ->
                        assessment.getLastGrade() == Grade.EXCELLENT)
                .count();
    }

    /**
     * Checks whether this semester contains any satisfactory grades.
     *
     * @return true if at least one assessment has a satisfactory latest grade
     */
    public boolean hasSatisfactoryGrades() {
        return assessments.stream()
                .anyMatch(assessment ->
                        assessment.getLastGrade() == Grade.SATISFACTORY);
    }
}