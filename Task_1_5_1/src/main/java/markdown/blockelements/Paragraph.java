package markdown.blockelements;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import markdown.BlockElement;
import markdown.Text;

@Getter
@Builder
@EqualsAndHashCode(callSuper = false)
public class Paragraph extends BlockElement {
    private final Text content;

    @Override
    public String serialize() {
        return content.serialize();
    }
}