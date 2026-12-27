package markdown.blockelements;

import static markdown.blockelements.BlockTestUtils.plainText;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * Tests serialization, equality, and validation of Markdown headings.
 */
class HeadingTest {

    @Test
    void testSerialize() {
        Heading heading = Heading.builder()
                .level(2)
                .element(plainText("Hello"))
                .build();

        assertEquals("## Hello", heading.serialize());
    }

    @Test
    void testEquals() {
        Heading first = Heading.builder()
                .level(2)
                .element(plainText("Hello"))
                .build();

        Heading second = Heading.builder()
                .level(2)
                .element(plainText("Hello"))
                .build();

        assertEquals(first, second);
    }

    @Test
    void testNotEquals() {
        Heading first = Heading.builder()
                .level(2)
                .element(plainText("Hello"))
                .build();

        Heading second = Heading.builder()
                .level(3)
                .element(plainText("Hello"))
                .build();

        assertNotEquals(first, second);
    }

    @Test
    void testHashCode() {
        Heading first = Heading.builder()
                .level(2)
                .element(plainText("Hello"))
                .build();

        Heading second = Heading.builder()
                .level(2)
                .element(plainText("Hello"))
                .build();

        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void testInvalidLevel() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Heading.builder().level(0).build()
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> Heading.builder().level(7).build()
        );
    }
}