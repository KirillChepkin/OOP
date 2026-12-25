package markdown.blockelements;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import markdown.BlockElement;

@Getter
@Builder
@EqualsAndHashCode(callSuper = false)
public class CodeBlock extends BlockElement {
    private final String code;
    private final String language;

    @Override
    public String serialize() {
        return "```" + (language == null ? "" : language) + "\n"
                + code + "\n```";
    }
}