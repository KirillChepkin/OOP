package markdown;

import java.util.List;
import java.util.stream.Collectors;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Singular;
import markdown.inlineelements.InlineElement;

/**
 * Represents a sequence of inline Markdown elements.
 */
@Getter
@EqualsAndHashCode(callSuper = false)
public class Text extends InlineElement {

    private final List<InlineElement> elements;

    @Builder
    private Text(@Singular("element") List<InlineElement> elements) {
        this.elements = List.copyOf(elements);
    }

    /**
     * Serializes all contained inline elements.
     *
     * @return the serialized inline content
     */
    @Override
    public String serialize() {
        return elements.stream()
                .map(InlineElement::serialize)
                .collect(Collectors.joining());
    }
}