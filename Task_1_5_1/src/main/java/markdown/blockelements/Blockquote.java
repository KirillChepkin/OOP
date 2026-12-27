package markdown.blockelements;

import java.util.List;
import java.util.stream.Collectors;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Singular;
import markdown.BlockElement;

/**
 * Represents a Markdown blockquote containing block-level elements.
 */
@Getter
@EqualsAndHashCode(callSuper = false)
public class Blockquote extends BlockElement {

    private final List<BlockElement> content;

    @Builder
    private Blockquote(@Singular("block") List<BlockElement> content) {
        this.content = List.copyOf(content);
    }

    /**
     * Serializes the blockquote into Markdown.
     *
     * @return the serialized Markdown blockquote
     */
    @Override
    public String serialize() {
        return content.stream()
                .map(BlockElement::serialize)
                .collect(Collectors.joining("\n\n"))
                .lines()
                .map(line -> "> " + line)
                .collect(Collectors.joining("\n"));
    }
}