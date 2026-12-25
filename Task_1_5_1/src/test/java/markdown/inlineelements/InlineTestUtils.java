package markdown.inlineelements;

import markdown.Text;

public class InlineTestUtils {
    public static Text text(String content) {
        return Text.builder()
                .element(PlainText.builder()
                        .content(content)
                        .build())
                .build();
    }
}