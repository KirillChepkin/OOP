import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class GradeBook {
    @Getter
    private final List<Semester> semesters = new ArrayList<>();
    @Setter
    private FinalWork finalWork;

    public void addSemester(Semester semester) {
        semesters.add(semester);
    }

    public List<Semester> getLastTwoSemesters() {
        return semesters.stream()
                .sorted(Comparator.comparingInt(Semester::getNumber)
                        .reversed())
                .limit(2)
                .toList();
    }

    public double calculateAverageGrade() {
        double accumulator = 0;
        for (Semester semester : semesters) {
            accumulator += semester.computeAverageGrade();
        }
        return accumulator / semesters.size();
    }

    public boolean canGetRedDiploma() {

    }

    public boolean canGetIncreasedScholarship() {

    }
}