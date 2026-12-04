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
    @Getter
    @Setter
    private int totalAssessments = 0;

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
        return semesters.stream()
                .flatMap(semester -> semester.getAssessments().stream())
                .map(Assessment::getLastGrade)
                .filter(grade -> grade != null)
                .mapToInt(Grade::getValue)
                .average()
                .orElse(0.0);
    }

    public Semester getCurrentSemester() {
        return semesters.stream()
                .max(Comparator.comparingInt(Semester::getNumber))
                .orElse(null);
    }

    public boolean canGetScholarship() {
        Semester currentSemester = getCurrentSemester();

        return currentSemester != null
                && currentSemester.qualifiesForScholarship();
    }

    public boolean canGetIncreasedScholarship() {
        Semester currentSemester = getCurrentSemester();

        return currentSemester != null
                && currentSemester.qualifiesForIncreasedScholarship();
    }

    public boolean canGetRedDiploma() {
        if (totalAssessments <= 0 || semesters.isEmpty()) {
            return false;
        }

        boolean hasSatisfactoryGrades = semesters.stream()
                .anyMatch(Semester::hasSatisfactoryGrades);

        if (hasSatisfactoryGrades) {
            return false;
        }

        long completedAssessments = semesters.stream()
                .flatMap(semester -> semester.getAssessments().stream())
                .filter(assessment -> assessment.getLastGrade() != null)
                .count();

        long excellentGrades = semesters.stream()
                .mapToLong(Semester::countExcellentGrades)
                .sum();

        if (finalWork != null) {
            if (!finalWork.isExcellent()) {
                return false;
            }
            excellentGrades++;
            completedAssessments++;
        }

        long remainingAssessments = totalAssessments - completedAssessments;

        if (remainingAssessments < 0) {
            return false;
        }

        return (double) (excellentGrades + remainingAssessments)
                / totalAssessments >= 0.75;
    }
}