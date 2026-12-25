package markdown.blockelements;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Singular;
import markdown.BlockElement;
import markdown.inlineelements.InlineElement;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Getter
@EqualsAndHashCode(callSuper = false)
public class MarkdownList extends BlockElement {
    private final List<List<InlineElement>> items;
    private final boolean ordered;

    @Builder
    private MarkdownList(boolean ordered,
                         @Singular("item") List<List<InlineElement>> items) {
        this.ordered = ordered;
        this.items = items.stream()
                .map(List::copyOf)
                .collect(Collectors.toUnmodifiableList());
    }

    @Override
    public String serialize() {
        return IntStream.range(0, items.size())
                .mapToObj(index -> {
                    String prefix = ordered
                            ? (index + 1) + ". "
                            : "- ";

                    String content = items.get(index).stream()
                            .map(InlineElement::serialize)
                            .collect(Collectors.joining());

                    return prefix + content;
                })
                .collect(Collectors.joining("\n"));
    }
}