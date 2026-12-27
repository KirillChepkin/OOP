package markdown;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import markdown.blockelements.CodeBlock;
import markdown.blockelements.Heading;
import markdown.blockelements.Paragraph;
import markdown.inlineelements.PlainText;
import org.junit.jupiter.api.Test;

/**
 * Tests serialization and equality of Markdown documents.
 */
class DocumentTest {

    @Test
    void testSerialize() {
        Document document = Document.builder()
                .element(Heading.builder()
                        .level(1)
                        .element(PlainText.builder()
                                .content("Introduction")
                                .build())
                        .build())
                .element(Paragraph.builder()
                        .content(text("This is a paragraph."))
                        .build())
                .element(CodeBlock.builder()
                        .language("java")
                        .code("System.out.println(\"Hello\");")
                        .build())
                .build();

        assertEquals(
                "# Introduction\n\n"
                        + "This is a paragraph.\n\n"
                        + "```java\n"
                        + "System.out.println(\"Hello\");\n"
                        + "```",
                document.serialize()
        );
    }

    @Test
    void testEquals() {
        Document first = Document.builder()
                .element(Paragraph.builder()
                        .content(text("Hello"))
                        .build())
                .build();

        Document second = Document.builder()
                .element(Paragraph.builder()
                        .content(text("Hello"))
                        .build())
                .build();

        assertEquals(first, second);
    }

    @Test
    void testNotEquals() {
        Document first = Document.builder()
                .element(Paragraph.builder()
                        .content(text("Hello"))
                        .build())
                .build();

        Document second = Document.builder()
                .element(Paragraph.builder()
                        .content(text("World"))
                        .build())
                .build();

        assertNotEquals(first, second);
    }

    @Test
    void testHashCode() {
        Document first = Document.builder()
                .element(Paragraph.builder()
                        .content(text("Hello"))
                        .build())
                .build();

        Document second = Document.builder()
                .element(Paragraph.builder()
                        .content(text("Hello"))
                        .build())
                .build();

        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void testSerializeEmptyDocument() {
        Document document = Document.builder().build();

        assertEquals("", document.serialize());
    }

    private Text text(String content) {
        return Text.builder()
                .element(PlainText.builder()
                        .content(content)
                        .build())
                .build();
    }
}