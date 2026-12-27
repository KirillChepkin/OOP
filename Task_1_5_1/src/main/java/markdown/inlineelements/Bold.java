package markdown.inlineelements;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import markdown.Text;

/**
 * Represents bold Markdown text.
 */
@Getter
@Builder
@EqualsAndHashCode(callSuper = false)
public class Bold extends InlineElement {

    private final Text content;

    /**
     * Serializes the content as bold Markdown text.
     *
     * @return the serialized bold text
     */
    @Override
    public String serialize() {
        return "**" + content.serialize() + "**";
    }
}