package markdown.blockelements;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Singular;
import markdown.BlockElement;
import markdown.blockelements.tableitems.TableRow;

/**
 * Represents a Markdown table with a header and data rows.
 */
@Getter
@EqualsAndHashCode(callSuper = false)
public class Table extends BlockElement {

    private final TableRow header;
    private final List<TableRow> rows;

    @Builder
    private Table(
            TableRow header,
            @Singular("row") List<TableRow> rows) {
        this.header = header;
        this.rows = List.copyOf(rows);
    }

    /**
     * Serializes the table into Markdown table syntax.
     *
     * @return the serialized Markdown table
     */
    @Override
    public String serialize() {
        String separator = IntStream.range(0, header.getCells().size())
                .mapToObj(index -> "---")
                .collect(Collectors.joining(" | ", "| ", " |"));

        return header.serialize() + "\n"
                + separator
                + rows.stream()
                .map(row -> "\n" + row.serialize())
                .collect(Collectors.joining());
    }
}