package markdown.inlineelements;

import static markdown.inlineelements.InlineTestUtils.text;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

/**
 * Tests serialization and equality of Markdown bold text.
 */
class BoldTest {

    @Test
    void testSerialize() {
        Bold bold = Bold.builder()
                .content(text("Hello"))
                .build();

        assertEquals("**Hello**", bold.serialize());
    }

    @Test
    void testEquals() {
        Bold first = Bold.builder().content(text("Hello")).build();
        Bold second = Bold.builder().content(text("Hello")).build();

        assertEquals(first, second);
    }

    @Test
    void testNotEquals() {
        Bold first = Bold.builder().content(text("Hello")).build();
        Bold second = Bold.builder().content(text("World")).build();

        assertNotEquals(first, second);
    }

    @Test
    void testHashCode() {
        Bold first = Bold.builder().content(text("Hello")).build();
        Bold second = Bold.builder().content(text("Hello")).build();

        assertEquals(first.hashCode(), second.hashCode());
    }
}