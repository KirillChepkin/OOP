package markdown.inlineelements;

import org.junit.jupiter.api.Test;

import static markdown.inlineelements.InlineTestUtils.text;
import static org.junit.jupiter.api.Assertions.*;

class ImageTest {

    @Test
    void testSerialize() {
        Image image = Image.builder()
                .alternativeText(text("A cat"))
                .imageUrl("cat.png")
                .build();

        assertEquals("![A cat](cat.png)", image.serialize());
    }

    @Test
    void testEquals() {
        Image first = Image.builder()
                .alternativeText(text("A cat"))
                .imageUrl("cat.png")
                .build();

        Image second = Image.builder()
                .alternativeText(text("A cat"))
                .imageUrl("cat.png")
                .build();

        assertEquals(first, second);
    }

    @Test
    void testNotEquals() {
        Image first = Image.builder()
                .alternativeText(text("A cat"))
                .imageUrl("cat.png")
                .build();

        Image second = Image.builder()
                .alternativeText(text("A dog"))
                .imageUrl("dog.png")
                .build();

        assertNotEquals(first, second);
    }

    @Test
    void testHashCode() {
        Image first = Image.builder()
                .alternativeText(text("A cat"))
                .imageUrl("cat.png")
                .build();

        Image second = Image.builder()
                .alternativeText(text("A cat"))
                .imageUrl("cat.png")
                .build();

        assertEquals(first.hashCode(), second.hashCode());
    }
}