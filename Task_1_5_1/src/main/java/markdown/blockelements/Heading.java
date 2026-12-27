package markdown.blockelements;

import java.util.List;
import java.util.stream.Collectors;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Singular;
import markdown.BlockElement;
import markdown.inlineelements.InlineElement;

/**
 * Represents a Markdown heading with a level from 1 to 6.
 */
@Getter
@EqualsAndHashCode(callSuper = false)
public class Heading extends BlockElement {

    private final int level;
    private final List<InlineElement> content;

    @Builder
    private Heading(
            int level,
            @Singular("element") List<InlineElement> content) {
        if (level < 1 || level > 6) {
            throw new IllegalArgumentException("Invalid heading level");
        }

        this.level = level;
        this.content = List.copyOf(content);
    }

    /**
     * Serializes the heading into Markdown.
     *
     * @return the serialized Markdown heading
     */
    @Override
    public String serialize() {
        return "#".repeat(level) + " " + content.stream()
                .map(InlineElement::serialize)
                .collect(Collectors.joining());
    }
}