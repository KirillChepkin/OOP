package markdown.blockelements;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Singular;
import markdown.BlockElement;
import markdown.inlineelements.InlineElement;

import java.util.List;
import java.util.stream.Collectors;

@Getter
@EqualsAndHashCode(callSuper = false)
public class Heading extends BlockElement {
    private final int level;
    private final List<InlineElement> content;

    @Builder
    private Heading(int level,
                    @Singular("element") List<InlineElement> content) {
        if (level < 1 || level > 6) {
            throw new IllegalArgumentException("Invalid heading level");
        }

        this.level = level;
        this.content = List.copyOf(content);
    }

    @Override
    public String serialize() {
        return "#".repeat(level) + " " + content.stream()
                .map(InlineElement::serialize)
                .collect(Collectors.joining());
    }
}