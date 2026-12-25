package markdown.inlineelements;

import org.junit.jupiter.api.Test;

import static markdown.inlineelements.InlineTestUtils.text;
import static org.junit.jupiter.api.Assertions.*;

class LinkTest {

    @Test
    void testSerialize() {
        Link link = Link.builder()
                .label(text("GitHub"))
                .url("https://github.com")
                .build();

        assertEquals("[GitHub](https://github.com)", link.serialize());
    }

    @Test
    void testEquals() {
        Link first = Link.builder()
                .label(text("GitHub"))
                .url("https://github.com")
                .build();

        Link second = Link.builder()
                .label(text("GitHub"))
                .url("https://github.com")
                .build();

        assertEquals(first, second);
    }

    @Test
    void testNotEquals() {
        Link first = Link.builder()
                .label(text("GitHub"))
                .url("https://github.com")
                .build();

        Link second = Link.builder()
                .label(text("GitLab"))
                .url("https://gitlab.com")
                .build();

        assertNotEquals(first, second);
    }

    @Test
    void testHashCode() {
        Link first = Link.builder()
                .label(text("GitHub"))
                .url("https://github.com")
                .build();

        Link second = Link.builder()
                .label(text("GitHub"))
                .url("https://github.com")
                .build();

        assertEquals(first.hashCode(), second.hashCode());
    }
}