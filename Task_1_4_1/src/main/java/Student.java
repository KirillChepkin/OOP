import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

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

    public boolean canGetScholarship() {
        return gradeBook.canGetScholarship();
    }

    public boolean canGetIncreasedScholarship() {
        return gradeBook.canGetIncreasedScholarship();
    }

    public boolean canGetRedDiploma() {
        return gradeBook.canGetRedDiploma();
    }
}