package markdown.blockelements.tableitems;

import java.util.List;
import java.util.stream.Collectors;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Singular;
import markdown.Element;
import markdown.inlineelements.InlineElement;

/**
 * Represents a table cell containing inline Markdown elements.
 */
@Getter
@EqualsAndHashCode(callSuper = false)
public class TableCell extends Element {

    private final List<InlineElement> content;

    @Builder
    private TableCell(@Singular("element") List<InlineElement> content) {
        this.content = List.copyOf(content);
    }

    /**
     * Serializes the cell's content into Markdown.
     *
     * @return the serialized cell content
     */
    @Override
    public String serialize() {
        return content.stream()
                .map(InlineElement::serialize)
                .collect(Collectors.joining());
    }
}