import java.util.ArrayList;
import java.util.List;

import lombok.Getter;

/**
 * Represents an academic assessment and stores its grades.
 */
public class Assessment {
    @Getter
    private final String subjectName;

    @Getter
    private final AssessmentType type;

    @Getter
    private final List<Grade> attempts = new ArrayList<>();

    /**
     * Creates an assessment for the specified subject and type.
     *
     * @param subjectName name of the subject
     * @param type type of the assessment
     */
    public Assessment(String subjectName, AssessmentType type) {
        this.subjectName = subjectName;
        this.type = type;
    }

    /**
     * Returns the grade from the latest attempt.
     *
     * @return the latest grade, or null if there are no attempts
     */
    public Grade getLastGrade() {
        if (attempts.isEmpty()) {
            return null;
        }

        return attempts.get(attempts.size() - 1);
    }

    /**
     * Adds a new grade attempt.
     *
     * @param grade grade received in the attempt
     */
    public void addAttempt(Grade grade) {
        attempts.add(grade);
    }

    /**
     * Checks whether the latest grade qualifies for an ordinary scholarship.
     *
     * @return true if the latest grade is GOOD or EXCELLENT
     */
    public boolean allowsScholarship() {
        Grade lastGrade = getLastGrade();

        return lastGrade != null
                && lastGrade.getValue() >= Grade.GOOD.getValue();
    }

    /**
     * Checks whether the latest grade qualifies for an increased scholarship.
     *
     * @return true if the latest grade meets the requirements for the assessment type
     */
    public boolean allowsIncreasedScholarship() {
        Grade lastGrade = getLastGrade();

        if (lastGrade == null) {
            return false;
        }

        if (type == AssessmentType.EXAM) {
            return lastGrade == Grade.EXCELLENT;
        }

        return lastGrade == Grade.EXCELLENT
                || lastGrade == Grade.GOOD;
    }
}