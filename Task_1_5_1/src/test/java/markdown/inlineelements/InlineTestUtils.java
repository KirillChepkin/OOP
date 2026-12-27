package markdown.inlineelements;

import markdown.Text;

/**
 * Provides helper methods for constructing inline Markdown elements in tests.
 */
public class InlineTestUtils {

    /**
     * Creates a Text instance containing the specified plain text.
     *
     * @param content the text content
     * @return the constructed Text instance
     */
    public static Text text(String content) {
        return Text.builder()
                .element(PlainText.builder()
                        .content(content)
                        .build())
                .build();
    }
}