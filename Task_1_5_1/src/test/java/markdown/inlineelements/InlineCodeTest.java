package markdown.inlineelements;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InlineCodeTest {

    @Test
    void testSerialize() {
        InlineCode code = InlineCode.builder()
                .content("System.out.println(\"Hello\");")
                .build();

        assertEquals("`System.out.println(\"Hello\");`", code.serialize());
    }

    @Test
    void testEquals() {
        InlineCode first = InlineCode.builder().content("int x = 10;").build();
        InlineCode second = InlineCode.builder().content("int x = 10;").build();

        assertEquals(first, second);
    }

    @Test
    void testNotEquals() {
        InlineCode first = InlineCode.builder().content("int x = 10;").build();
        InlineCode second = InlineCode.builder().content("int x = 20;").build();

        assertNotEquals(first, second);
    }

    @Test
    void testHashCode() {
        InlineCode first = InlineCode.builder().content("int x = 10;").build();
        InlineCode second = InlineCode.builder().content("int x = 10;").build();

        assertEquals(first.hashCode(), second.hashCode());
    }
}