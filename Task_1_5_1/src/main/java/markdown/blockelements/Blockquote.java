package markdown.blockelements;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Singular;
import markdown.BlockElement;

import java.util.List;
import java.util.stream.Collectors;

@Getter
@EqualsAndHashCode(callSuper = false)
public class Blockquote extends BlockElement {
    private final List<BlockElement> content;

    @Builder
    private Blockquote(@Singular("block") List<BlockElement> content) {
        this.content = List.copyOf(content);
    }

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