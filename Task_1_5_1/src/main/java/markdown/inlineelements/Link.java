package markdown.inlineelements;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import markdown.Text;

/**
 * Represents a Markdown link with a label and URL.
 */
@Getter
@Builder
@EqualsAndHashCode(callSuper = false)
public class Link extends InlineElement {

    private final Text label;
    private final String url;

    /**
     * Serializes the link into Markdown.
     *
     * @return the serialized Markdown link
     */
    @Override
    public String serialize() {
        return "[" + label.serialize() + "](" + url + ")";
    }
}