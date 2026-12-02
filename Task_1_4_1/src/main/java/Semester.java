import lombok.Getter;

import java.util.List;

public class Semester {
    @Getter
    private int number;
    @Getter
    private List<Assessment> assessments;

    public void addAssessment(Assessment assessment) {
        assessments.add(assessment);
    }

    public boolean allowsTransferToBudget() {
        return assessments.stream()
                .filter(assessment ->
                        assessment.getType() == AssessmentType.EXAM)
                .noneMatch(assessment ->
                        assessment.getLastGrade() == Grade.SATISFACTORY);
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
}