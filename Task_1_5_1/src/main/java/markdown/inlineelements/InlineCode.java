package markdown.inlineelements;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@Builder
@EqualsAndHashCode(callSuper = false)
public class InlineCode extends InlineElement {
    private final String content;

    @Override
    public String serialize() {
        return "`" + content + "`";
    }
}