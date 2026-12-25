package markdown.inlineelements;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import markdown.Text;

@Getter
@Builder
@EqualsAndHashCode(callSuper = false)
public class Strikethrough extends InlineElement {
    private final Text content;

    @Override
    public String serialize() {
        return "~~" + content.serialize() + "~~";
    }
}