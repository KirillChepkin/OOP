package markdown.blockelements;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

/**
 * Tests serialization and equality of Markdown code blocks.
 */
class CodeBlockTest {

    @Test
    void testSerialize() {
        CodeBlock codeBlock = CodeBlock.builder()
                .language("java")
                .code("System.out.println(\"Hello\");")
                .build();

        assertEquals(
                "```java\nSystem.out.println(\"Hello\");\n```",
                codeBlock.serialize()
        );
    }

    @Test
    void testSerializeWithoutLanguage() {
        CodeBlock codeBlock = CodeBlock.builder()
                .code("print(\"Hello\")")
                .build();

        assertEquals(
                "```\nprint(\"Hello\")\n```",
                codeBlock.serialize()
        );
    }

    @Test
    void testEquals() {
        CodeBlock first = CodeBlock.builder()
                .language("java")
                .code("int x = 10;")
                .build();

        CodeBlock second = CodeBlock.builder()
                .language("java")
                .code("int x = 10;")
                .build();

        assertEquals(first, second);
    }

    @Test
    void testNotEquals() {
        CodeBlock first = CodeBlock.builder()
                .language("java")
                .code("int x = 10;")
                .build();

        CodeBlock second = CodeBlock.builder()
                .language("java")
                .code("int x = 20;")
                .build();

        assertNotEquals(first, second);
    }

    @Test
    void testHashCode() {
        CodeBlock first = CodeBlock.builder()
                .language("java")
                .code("int x = 10;")
                .build();

        CodeBlock second = CodeBlock.builder()
                .language("java")
                .code("int x = 10;")
                .build();

        assertEquals(first.hashCode(), second.hashCode());
    }
}