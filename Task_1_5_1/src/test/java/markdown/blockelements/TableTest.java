package markdown.blockelements;

import static markdown.blockelements.BlockTestUtils.row;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

/**
 * Tests serialization and equality of Markdown tables.
 */
class TableTest {

    @Test
    void testSerialize() {
        Table table = Table.builder()
                .header(row("Name", "Age"))
                .row(row("Alice", "21"))
                .row(row("Bob", "23"))
                .build();

        assertEquals(
                "| Name | Age |\n"
                        + "| --- | --- |\n"
                        + "| Alice | 21 |\n"
                        + "| Bob | 23 |",
                table.serialize()
        );
    }

    @Test
    void testEquals() {
        Table first = Table.builder()
                .header(row("Name", "Age"))
                .row(row("Alice", "21"))
                .build();

        Table second = Table.builder()
                .header(row("Name", "Age"))
                .row(row("Alice", "21"))
                .build();

        assertEquals(first, second);
    }

    @Test
    void testNotEquals() {
        Table first = Table.builder()
                .header(row("Name", "Age"))
                .row(row("Alice", "21"))
                .build();

        Table second = Table.builder()
                .header(row("Name", "Age"))
                .row(row("Bob", "23"))
                .build();

        assertNotEquals(first, second);
    }

    @Test
    void testHashCode() {
        Table first = Table.builder()
                .header(row("Name", "Age"))
                .row(row("Alice", "21"))
                .build();

        Table second = Table.builder()
                .header(row("Name", "Age"))
                .row(row("Alice", "21"))
                .build();

        assertEquals(first.hashCode(), second.hashCode());
    }
}