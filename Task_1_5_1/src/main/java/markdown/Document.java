package markdown;

import java.util.List;
import java.util.stream.Collectors;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Singular;

/**
 * Represents a Markdown document containing block-level elements.
 */
@Getter
@EqualsAndHashCode
public class Document {

    private final List<BlockElement> elements;

    @Builder
    private Document(@Singular("element") List<BlockElement> elements) {
        this.elements = List.copyOf(elements);
    }

    /**
     * Serializes the document into Markdown.
     *
     * @return the serialized Markdown document
     */
    public String serialize() {
        return elements.stream()
                .map(BlockElement::serialize)
                .collect(Collectors.joining("\n\n"));
    }
}