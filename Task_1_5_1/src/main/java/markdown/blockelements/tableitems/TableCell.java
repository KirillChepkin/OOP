package markdown.blockelements.tableitems;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Singular;
import markdown.Element;
import markdown.inlineelements.InlineElement;

import java.util.List;
import java.util.stream.Collectors;

@Getter
@EqualsAndHashCode(callSuper = false)
public class TableCell extends Element {
    private final List<InlineElement> content;

    @Builder
    private TableCell(@Singular("element") List<InlineElement> content) {
        this.content = List.copyOf(content);
    }

    @Override
    public String serialize() {
        return content.stream()
                .map(InlineElement::serialize)
                .collect(Collectors.joining());
    }
}