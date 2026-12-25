package markdown.inlineelements;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import markdown.Text;

@Getter
@Builder
@EqualsAndHashCode(callSuper = false)
public class Link extends InlineElement {
    private final Text label;
    private final String url;

    @Override
    public String serialize() {
        return "[" + label.serialize() + "](" + url + ")";
    }
}