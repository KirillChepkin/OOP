/**
 * Demonstrates the functionality of the grade book system.
 */
public class Main {
    /**
     * Creates sample academic data and demonstrates student-related operations.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        GradeBook gradeBook = new GradeBook();
        gradeBook.setTotalAssessments(8);

        Semester semester1 = new Semester(1);

        Assessment math = new Assessment(
                "Mathematics", AssessmentType.EXAM);
        math.addAttempt(Grade.EXCELLENT);

        Assessment programming = new Assessment(
                "Programming", AssessmentType.DIFFERENTIATED_CREDIT);
        programming.addAttempt(Grade.GOOD);

        semester1.addAssessment(math);
        semester1.addAssessment(programming);

        Semester semester2 = new Semester(2);

        Assessment physics = new Assessment(
                "Physics", AssessmentType.EXAM);
        physics.addAttempt(Grade.EXCELLENT);

        Assessment algorithms = new Assessment(
                "Algorithms", AssessmentType.DIFFERENTIATED_CREDIT);
        algorithms.addAttempt(Grade.EXCELLENT);

        semester2.addAssessment(physics);
        semester2.addAssessment(algorithms);

        gradeBook.addSemester(semester1);
        gradeBook.addSemester(semester2);

        Student student = new Student(
                "Ivan Ivanov",
                "25214",
                StudyForm.PAID,
                gradeBook
        );

        System.out.println("Student: " + student.getName());
        System.out.println("Group: " + student.getGroup());
        System.out.println("Study form: " + student.getStudyForm());

        System.out.printf(
                "Average grade: %.2f%n",
                gradeBook.calculateAverageGrade()
        );

        System.out.println(
                "Can get scholarship: "
                        + student.canGetScholarship()
        );

        System.out.println(
                "Can get increased scholarship: "
                        + student.canGetIncreasedScholarship()
        );

        System.out.println(
                "Can transfer to budget: "
                        + student.canTransferToBudget()
        );

        System.out.println(
                "Can get red diploma: "
                        + student.canGetRedDiploma()
        );
    }
}