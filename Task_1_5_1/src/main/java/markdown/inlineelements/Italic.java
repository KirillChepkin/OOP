package markdown.inlineelements;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import markdown.Text;

/**
 * Represents italic Markdown text.
 */
@Getter
@Builder
@EqualsAndHashCode(callSuper = false)
public class Italic extends InlineElement {

    private final Text content;

    /**
     * Serializes the content as italic Markdown text.
     *
     * @return the serialized italic text
     */
    @Override
    public String serialize() {
        return "*" + content.serialize() + "*";
    }
}