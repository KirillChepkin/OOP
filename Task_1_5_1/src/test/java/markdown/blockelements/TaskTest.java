package markdown.blockelements;

import static markdown.blockelements.BlockTestUtils.plainText;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

/**
 * Tests serialization and equality of Markdown tasks.
 */
class TaskTest {

    @Test
    void testSerializeCompleted() {
        Task task = Task.builder()
                .completed(true)
                .element(plainText("Finish the assignment"))
                .build();

        assertEquals("- [x] Finish the assignment", task.serialize());
    }

    @Test
    void testSerializeNotCompleted() {
        Task task = Task.builder()
                .completed(false)
                .element(plainText("Finish the assignment"))
                .build();

        assertEquals("- [ ] Finish the assignment", task.serialize());
    }

    @Test
    void testEquals() {
        Task first = Task.builder()
                .completed(true)
                .element(plainText("Finish the assignment"))
                .build();

        Task second = Task.builder()
                .completed(true)
                .element(plainText("Finish the assignment"))
                .build();

        assertEquals(first, second);
    }

    @Test
    void testNotEquals() {
        Task first = Task.builder()
                .completed(true)
                .element(plainText("Finish the assignment"))
                .build();

        Task second = Task.builder()
                .completed(false)
                .element(plainText("Finish the assignment"))
                .build();

        assertNotEquals(first, second);
    }

    @Test
    void testHashCode() {
        Task first = Task.builder()
                .completed(true)
                .element(plainText("Finish the assignment"))
                .build();

        Task second = Task.builder()
                .completed(true)
                .element(plainText("Finish the assignment"))
                .build();

        assertEquals(first.hashCode(), second.hashCode());
    }
}