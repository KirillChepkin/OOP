package markdown.blockelements;

import static markdown.blockelements.BlockTestUtils.text;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

/**
 * Tests serialization and equality of Markdown paragraphs.
 */
class ParagraphTest {

    @Test
    void testSerialize() {
        Paragraph paragraph = Paragraph.builder()
                .content(text("Hello, world!"))
                .build();

        assertEquals("Hello, world!", paragraph.serialize());
    }

    @Test
    void testEquals() {
        Paragraph first = Paragraph.builder()
                .content(text("Hello"))
                .build();

        Paragraph second = Paragraph.builder()
                .content(text("Hello"))
                .build();

        assertEquals(first, second);
    }

    @Test
    void testNotEquals() {
        Paragraph first = Paragraph.builder()
                .content(text("Hello"))
                .build();

        Paragraph second = Paragraph.builder()
                .content(text("World"))
                .build();

        assertNotEquals(first, second);
    }

    @Test
    void testHashCode() {
        Paragraph first = Paragraph.builder()
                .content(text("Hello"))
                .build();

        Paragraph second = Paragraph.builder()
                .content(text("Hello"))
                .build();

        assertEquals(first.hashCode(), second.hashCode());
    }
}