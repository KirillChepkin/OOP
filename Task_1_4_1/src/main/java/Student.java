import lombok.Getter;
import java.util.List;

public class Student {
    @Getter
    private String name;
    @Getter
    private String group;
    @Getter
    private StudyForm studyForm;
    @Getter
    private GradeBook gradeBook;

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
}