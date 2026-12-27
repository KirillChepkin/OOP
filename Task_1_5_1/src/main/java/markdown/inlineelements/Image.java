package markdown.inlineelements;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import markdown.Text;

/**
 * Represents a Markdown image with alternative text and a URL.
 */
@Getter
@Builder
@EqualsAndHashCode(callSuper = false)
public class Image extends InlineElement {

    private final Text alternativeText;
    private final String imageUrl;

    /**
     * Serializes the image into Markdown.
     *
     * @return the serialized Markdown image
     */
    @Override
    public String serialize() {
        return "![" + alternativeText.serialize() + "](" + imageUrl + ")";
    }
}