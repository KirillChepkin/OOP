import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

public class Assessment {
    @Getter
    private final String subjectName;
    @Getter
    private final AssessmentType type;
    @Getter
    private final List<Grade> attempts = new ArrayList<>();

    public Assessment(String subjectName, AssessmentType type) {
        this.subjectName = subjectName;
        this.type = type;
    }

    public Grade getLastGrade() {
        if (attempts.isEmpty()) {
            return null;
        }

        return attempts.get(attempts.size() - 1);
    }

    public void addAttempt(Grade grade) {
        attempts.add(grade);
    }

    public boolean allowsScholarship() {
        Grade lastGrade = getLastGrade();

        return lastGrade != null
                && lastGrade.getValue() >= Grade.GOOD.getValue();
    }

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