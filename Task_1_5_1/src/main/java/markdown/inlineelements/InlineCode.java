package markdown.inlineelements;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;

/**
 * Represents inline code in Markdown.
 */
@Getter
@Builder
@EqualsAndHashCode(callSuper = false)
public class InlineCode extends InlineElement {

    private final String content;

    /**
     * Serializes the content as inline Markdown code.
     *
     * @return the serialized inline code
     */
    @Override
    public String serialize() {
        return "`" + content + "`";
    }
}