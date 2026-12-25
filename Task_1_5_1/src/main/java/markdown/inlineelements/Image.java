package markdown.inlineelements;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import markdown.Text;

@Getter
@Builder
@EqualsAndHashCode(callSuper = false)
public class Image extends InlineElement {
    private final Text alternativeText;
    private final String imageUrl;

    @Override
    public String serialize() {
        return "![" + alternativeText.serialize() + "](" + imageUrl + ")";
    }
}