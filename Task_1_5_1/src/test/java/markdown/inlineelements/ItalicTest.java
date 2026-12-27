package markdown.inlineelements;

import static markdown.inlineelements.InlineTestUtils.text;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

/**
 * Tests serialization and equality of Markdown italic text.
 */
class ItalicTest {

    @Test
    void testSerialize() {
        Italic italic = Italic.builder()
                .content(text("Hello"))
                .build();

        assertEquals("*Hello*", italic.serialize());
    }

    @Test
    void testEquals() {
        Italic first = Italic.builder().content(text("Hello")).build();
        Italic second = Italic.builder().content(text("Hello")).build();

        assertEquals(first, second);
    }

    @Test
    void testNotEquals() {
        Italic first = Italic.builder().content(text("Hello")).build();
        Italic second = Italic.builder().content(text("World")).build();

        assertNotEquals(first, second);
    }

    @Test
    void testHashCode() {
        Italic first = Italic.builder().content(text("Hello")).build();
        Italic second = Italic.builder().content(text("Hello")).build();

        assertEquals(first.hashCode(), second.hashCode());
    }
}