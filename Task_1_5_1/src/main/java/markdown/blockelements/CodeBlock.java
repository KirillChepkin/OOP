package markdown.blockelements;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import markdown.BlockElement;

/**
 * Represents a fenced Markdown code block.
 */
@Getter
@Builder
@EqualsAndHashCode(callSuper = false)
public class CodeBlock extends BlockElement {

    private final String code;
    private final String language;

    /**
     * Serializes the code block into Markdown.
     *
     * @return the serialized fenced code block
     */
    @Override
    public String serialize() {
        return "```" + (language == null ? "" : language) + "\n"
                + code + "\n```";
    }
}