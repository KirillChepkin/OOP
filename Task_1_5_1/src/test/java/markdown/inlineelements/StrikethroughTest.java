package markdown.inlineelements;

import static markdown.inlineelements.InlineTestUtils.text;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

/**
 * Tests serialization and equality of Markdown strikethrough text.
 */
class StrikethroughTest {

    @Test
    void testSerialize() {
        Strikethrough strikethrough = Strikethrough.builder()
                .content(text("Hello"))
                .build();

        assertEquals("~~Hello~~", strikethrough.serialize());
    }

    @Test
    void testEquals() {
        Strikethrough first = Strikethrough.builder()
                .content(text("Hello"))
                .build();

        Strikethrough second = Strikethrough.builder()
                .content(text("Hello"))
                .build();

        assertEquals(first, second);
    }

    @Test
    void testNotEquals() {
        Strikethrough first = Strikethrough.builder()
                .content(text("Hello"))
                .build();

        Strikethrough second = Strikethrough.builder()
                .content(text("World"))
                .build();

        assertNotEquals(first, second);
    }

    @Test
    void testHashCode() {
        Strikethrough first = Strikethrough.builder()
                .content(text("Hello"))
                .build();

        Strikethrough second = Strikethrough.builder()
                .content(text("Hello"))
                .build();

        assertEquals(first.hashCode(), second.hashCode());
    }
}