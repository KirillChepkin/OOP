package markdown;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Singular;

import java.util.List;
import java.util.stream.Collectors;

@Getter
@EqualsAndHashCode
public class Document {
    private final List<BlockElement> elements;

    @Builder
    private Document(@Singular("element") List<BlockElement> elements) {
        this.elements = List.copyOf(elements);
    }

    public String serialize() {
        return elements.stream()
                .map(BlockElement::serialize)
                .collect(Collectors.joining("\n\n"));
    }
}