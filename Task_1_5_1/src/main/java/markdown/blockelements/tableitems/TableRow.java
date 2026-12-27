package markdown.blockelements.tableitems;

import java.util.List;
import java.util.stream.Collectors;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Singular;
import markdown.Element;

/**
 * Represents a table row containing Markdown table cells.
 */
@Getter
@EqualsAndHashCode(callSuper = false)
public class TableRow extends Element {

    private final List<TableCell> cells;

    @Builder
    private TableRow(@Singular List<TableCell> cells) {
        this.cells = List.copyOf(cells);
    }

    /**
     * Serializes the row into Markdown table syntax.
     *
     * @return the serialized table row
     */
    @Override
    public String serialize() {
        return "| " + cells.stream()
                .map(TableCell::serialize)
                .collect(Collectors.joining(" | "))
                + " |";
    }
}