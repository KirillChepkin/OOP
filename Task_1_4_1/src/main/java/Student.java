import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * Represents a student and provides methods for evaluating academic achievements.
 */
@AllArgsConstructor
public class Student {
    @Getter
    private final String name;

    @Getter
    @Setter
    private String group;

    @Getter
    @Setter
    private StudyForm studyForm;

    @Getter
    private final GradeBook gradeBook;

    /**
     * Checks whether a paid student can transfer to a budget-funded place.
     *
     * @return true if the student meets the transfer requirements
     */
    public boolean canTransferToBudget() {
        if (studyForm != StudyForm.PAID) {
            return false;
        }

        List<Semester> lastSemesters =
                gradeBook.getLastTwoSemesters();

        if (lastSemesters.size() < 2) {
            return false;
        }

        return lastSemesters.stream()
                .allMatch(Semester::allowsTransferToBudget);
    }

    /**
     * Checks whether the student qualifies for an ordinary scholarship.
     *
     * @return true if the student qualifies for a scholarship
     */
    public boolean canGetScholarship() {
        return gradeBook.canGetScholarship();
    }

    /**
     * Checks whether the student qualifies for an increased scholarship.
     *
     * @return true if the student qualifies for an increased scholarship
     */
    public boolean canGetIncreasedScholarship() {
        return gradeBook.canGetIncreasedScholarship();
    }

    /**
     * Checks whether the student meets the requirements for a red diploma.
     *
     * @return true if the student qualifies for a red diploma
     */
    public boolean canGetRedDiploma() {
        return gradeBook.canGetRedDiploma();
    }
}