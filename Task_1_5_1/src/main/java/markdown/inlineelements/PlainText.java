package markdown.inlineelements;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;

/**
 * Represents unformatted plain text in Markdown.
 */
@Getter
@Builder
@EqualsAndHashCode(callSuper = false)
public class PlainText extends InlineElement {

    private final String content;

    /**
     * Serializes the plain text without additional formatting.
     *
     * @return the plain text content
     */
    @Override
    public String serialize() {
        return content;
    }
}