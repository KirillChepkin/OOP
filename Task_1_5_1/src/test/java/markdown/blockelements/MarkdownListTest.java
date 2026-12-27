package markdown.blockelements;

import static markdown.blockelements.BlockTestUtils.plainText;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * Tests serialization and equality of Markdown lists.
 */
class MarkdownListTest {

    @Test
    void testSerializeUnordered() {
        MarkdownList list = MarkdownList.builder()
                .ordered(false)
                .item(List.of(plainText("First")))
                .item(List.of(plainText("Second")))
                .build();

        assertEquals("- First\n- Second", list.serialize());
    }

    @Test
    void testSerializeOrdered() {
        MarkdownList list = MarkdownList.builder()
                .ordered(true)
                .item(List.of(plainText("First")))
                .item(List.of(plainText("Second")))
                .build();

        assertEquals("1. First\n2. Second", list.serialize());
    }

    @Test
    void testEquals() {
        MarkdownList first = MarkdownList.builder()
                .ordered(true)
                .item(List.of(plainText("First")))
                .build();

        MarkdownList second = MarkdownList.builder()
                .ordered(true)
                .item(List.of(plainText("First")))
                .build();

        assertEquals(first, second);
    }

    @Test
    void testNotEquals() {
        MarkdownList first = MarkdownList.builder()
                .ordered(true)
                .item(List.of(plainText("First")))
                .build();

        MarkdownList second = MarkdownList.builder()
                .ordered(false)
                .item(List.of(plainText("First")))
                .build();

        assertNotEquals(first, second);
    }

    @Test
    void testHashCode() {
        MarkdownList first = MarkdownList.builder()
                .ordered(false)
                .item(List.of(plainText("First")))
                .build();

        MarkdownList second = MarkdownList.builder()
                .ordered(false)
                .item(List.of(plainText("First")))
                .build();

        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void testEmptyList() {
        MarkdownList list = MarkdownList.builder().build();

        assertEquals("", list.serialize());
    }
}