package markdown.inlineelements;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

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