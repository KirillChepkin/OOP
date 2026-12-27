package markdown.inlineelements;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

/**
 * Tests serialization and equality of plain Markdown text.
 */
class PlainTextTest {

    @Test
    void testSerialize() {
        PlainText text = PlainText.builder()
                .content("Hello, world!")
                .build();

        assertEquals("Hello, world!", text.serialize());
    }

    @Test
    void testEquals() {
        PlainText first = PlainText.builder().content("Hello").build();
        PlainText second = PlainText.builder().content("Hello").build();

        assertEquals(first, second);
    }

    @Test
    void testNotEquals() {
        PlainText first = PlainText.builder().content("Hello").build();
        PlainText second = PlainText.builder().content("World").build();

        assertNotEquals(first, second);
    }

    @Test
    void testHashCode() {
        PlainText first = PlainText.builder().content("Hello").build();
        PlainText second = PlainText.builder().content("Hello").build();

        assertEquals(first.hashCode(), second.hashCode());
    }
}