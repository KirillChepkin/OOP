package markdown.blockelements;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import markdown.BlockElement;
import markdown.Text;

/**
 * Represents a Markdown paragraph containing inline text.
 */
@Getter
@Builder
@EqualsAndHashCode(callSuper = false)
public class Paragraph extends BlockElement {

    private final Text content;

    /**
     * Serializes the paragraph into Markdown.
     *
     * @return the serialized paragraph content
     */
    @Override
    public String serialize() {
        return content.serialize();
    }
}