package markdown.inlineelements;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import markdown.Text;

/**
 * Represents strikethrough Markdown text.
 */
@Getter
@Builder
@EqualsAndHashCode(callSuper = false)
public class Strikethrough extends InlineElement {

    private final Text content;

    /**
     * Serializes the content as strikethrough Markdown text.
     *
     * @return the serialized strikethrough text
     */
    @Override
    public String serialize() {
        return "~~" + content.serialize() + "~~";
    }
}