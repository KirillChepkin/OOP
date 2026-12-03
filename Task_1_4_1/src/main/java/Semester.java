import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

public class Semester {
    @Getter
    private final int number;
    @Getter
    private final List<Assessment> assessments = new ArrayList<>();

    public Semester(int number) {
        this.number = number;
    }

    public void addAssessment(Assessment assessment) {
        assessments.add(assessment);
    }

    public boolean allowsTransferToBudget() {
        return assessments.stream()
                .filter(assessment ->
                        assessment.getType() == AssessmentType.EXAM)
                .allMatch(assessment ->
                        assessment.getLastGrade() == Grade.GOOD
                                || assessment.getLastGrade() == Grade.EXCELLENT);
    }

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

    public boolean qualifiesForScholarship() {
        return !assessments.isEmpty()
                && assessments.stream()
                .allMatch(Assessment::allowsScholarship);
    }

    public boolean qualifiesForIncreasedScholarship() {
        return !assessments.isEmpty()
                && assessments.stream()
                .allMatch(Assessment::allowsIncreasedScholarship);
    }

    public long countExcellentGrades() {
        return assessments.stream()
                .filter(assessment ->
                        assessment.getLastGrade() == Grade.EXCELLENT)
                .count();
    }

    public boolean hasSatisfactoryGrades() {
        return assessments.stream()
                .anyMatch(assessment ->
                        assessment.getLastGrade() == Grade.SATISFACTORY);
    }
}