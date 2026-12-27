package markdown.blockelements;

import static markdown.blockelements.BlockTestUtils.text;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

/**
 * Tests serialization and equality of Markdown blockquotes.
 */
class BlockquoteTest {

    @Test
    void testSerialize() {
        Blockquote blockquote = Blockquote.builder()
                .block(Paragraph.builder().content(text("First line")).build())
                .block(Paragraph.builder().content(text("Second line")).build())
                .build();

        assertEquals(
                "> First line\n> \n> Second line",
                blockquote.serialize()
        );
    }

    @Test
    void testEquals() {
        Blockquote first = Blockquote.builder()
                .block(Paragraph.builder().content(text("Hello")).build())
                .build();

        Blockquote second = Blockquote.builder()
                .block(Paragraph.builder().content(text("Hello")).build())
                .build();

        assertEquals(first, second);
    }

    @Test
    void testNotEquals() {
        Blockquote first = Blockquote.builder()
                .block(Paragraph.builder().content(text("Hello")).build())
                .build();

        Blockquote second = Blockquote.builder()
                .block(Paragraph.builder().content(text("World")).build())
                .build();

        assertNotEquals(first, second);
    }

    @Test
    void testHashCode() {
        Blockquote first = Blockquote.builder()
                .block(Paragraph.builder().content(text("Hello")).build())
                .build();

        Blockquote second = Blockquote.builder()
                .block(Paragraph.builder().content(text("Hello")).build())
                .build();

        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void testEmptyBlockquote() {
        Blockquote blockquote = Blockquote.builder().build();

        assertEquals("", blockquote.serialize());
    }
}