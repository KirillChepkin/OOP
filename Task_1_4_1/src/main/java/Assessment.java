import lombok.Getter;

import java.util.List;

public class Assessment {
    @Getter
    private final String subjectName;
    @Getter
    private final AssessmentType type;
    @Getter
    private List<Grade> attempts;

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
}