import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * A class that holds information about final work.
 */
@AllArgsConstructor
public class FinalWork {
    @Getter
    private String title;
    @Getter
    private Grade grade;

    public boolean isExcellent() {
        return grade == Grade.EXCELLENT;
    }
}