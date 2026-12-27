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
 * Represents a Markdown task with a checkbox and inline content.
 */
@Getter
@EqualsAndHashCode(callSuper = false)
public class Task extends BlockElement {

    private final List<InlineElement> content;
    private final boolean completed;

    @Builder
    private Task(
            boolean completed,
            @Singular("element") List<InlineElement> content) {
        this.completed = completed;
        this.content = List.copyOf(content);
    }

    /**
     * Serializes the task into Markdown.
     *
     * @return the Markdown representation of the task
     */
    @Override
    public String serialize() {
        String checkbox = completed ? "[x]" : "[ ]";

        return "- " + checkbox + " " + content.stream()
                .map(InlineElement::serialize)
                .collect(Collectors.joining());
    }
}