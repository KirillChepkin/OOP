package markdown.blockelements;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Singular;
import markdown.BlockElement;
import markdown.blockelements.tableitems.TableRow;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Getter
@EqualsAndHashCode(callSuper = false)
public class Table extends BlockElement {
    private final TableRow header;
    private final List<TableRow> rows;

    @Builder
    private Table(TableRow header,
                  @Singular("row") List<TableRow> rows) {
        this.header = header;
        this.rows = List.copyOf(rows);
    }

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