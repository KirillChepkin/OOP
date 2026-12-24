import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

/**
 * Represents a student's grade book and provides methods for
 * managing semesters and evaluating academic achievements.
 */
public class GradeBook {
    @Getter
    private final List<Semester> semesters = new ArrayList<>();

    @Setter
    private FinalWork finalWork;

    @Getter
    @Setter
    private int totalAssessments = 0;

    /**
     * Adds a semester to the grade book.
     *
     * @param semester semester to add
     */
    public void addSemester(Semester semester) {
        semesters.add(semester);
    }

    /**
     * Returns the two most recent semesters.
     *
     * @return list containing up to two semesters ordered by descending number
     */
    public List<Semester> getLastTwoSemesters() {
        return semesters.stream()
                .sorted(Comparator.comparingInt(Semester::getNumber)
                        .reversed())
                .limit(2)
                .toList();
    }

    /**
     * Calculates the average of all available latest assessment grades.
     *
     * @return average grade, or 0.0 if no grades are available
     */
    public double calculateAverageGrade() {
        return semesters.stream()
                .flatMap(semester -> semester.getAssessments().stream())
                .map(Assessment::getLastGrade)
                .filter(grade -> grade != null)
                .mapToInt(Grade::getValue)
                .average()
                .orElse(0.0);
    }

    /**
     * Returns the semester with the highest semester number.
     *
     * @return current semester, or null if the grade book is empty
     */
    public Semester getCurrentSemester() {
        return semesters.stream()
                .max(Comparator.comparingInt(Semester::getNumber))
                .orElse(null);
    }

    /**
     * Checks whether the student qualifies for an ordinary scholarship.
     *
     * @return true if the student qualifies for a scholarship
     */
    public boolean canGetScholarship() {
        Semester currentSemester = getCurrentSemester();

        return currentSemester != null
                && currentSemester.qualifiesForScholarship();
    }

    /**
     * Checks whether the student qualifies for an increased scholarship.
     *
     * @return true if the student qualifies for an increased scholarship
     */
    public boolean canGetIncreasedScholarship() {
        Semester currentSemester = getCurrentSemester();

        return currentSemester != null
                && currentSemester.qualifiesForIncreasedScholarship();
    }

    /**
     * Checks whether the student can receive a red diploma.
     *
     * @return true if the student meets the red diploma requirements
     */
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