package markdown.inlineelements;

import org.junit.jupiter.api.Test;

import static markdown.inlineelements.InlineTestUtils.text;
import static org.junit.jupiter.api.Assertions.*;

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