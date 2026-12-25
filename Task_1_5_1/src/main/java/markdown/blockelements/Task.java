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
public class Task extends BlockElement {
    private final List<InlineElement> content;
    private final boolean completed;

    @Builder
    private Task(boolean completed,
                 @Singular("element") List<InlineElement> content) {
        this.completed = completed;
        this.content = List.copyOf(content);
    }

    @Override
    public String serialize() {
        String checkbox = completed ? "[x]" : "[ ]";

        return "- " + checkbox + " " + content.stream()
                .map(InlineElement::serialize)
                .collect(Collectors.joining());
    }
}