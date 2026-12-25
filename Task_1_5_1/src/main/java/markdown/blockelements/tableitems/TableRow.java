package markdown.blockelements.tableitems;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Singular;
import markdown.Element;

import java.util.List;
import java.util.stream.Collectors;

@Getter
@EqualsAndHashCode(callSuper = false)
public class TableRow extends Element {
    private final List<TableCell> cells;

    @Builder
    private TableRow(@Singular List<TableCell> cells) {
        this.cells = List.copyOf(cells);
    }

    @Override
    public String serialize() {
        return "| " + cells.stream()
                .map(TableCell::serialize)
                .collect(Collectors.joining(" | "))
                + " |";
    }
}