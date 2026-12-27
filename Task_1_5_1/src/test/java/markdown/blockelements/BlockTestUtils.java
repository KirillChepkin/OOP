
package markdown.blockelements;

import markdown.Text;
import markdown.blockelements.tableitems.TableCell;
import markdown.blockelements.tableitems.TableRow;
import markdown.inlineelements.PlainText;

public class BlockTestUtils {

    public static Text text(String content) {
        return Text.builder()
                .element(PlainText.builder()
                        .content(content)
                        .build())
                .build();
    }

    public static PlainText plainText(String content) {
        return PlainText.builder()
                .content(content)
                .build();
    }

    public static TableCell cell(String content) {
        return TableCell.builder()
                .element(plainText(content))
                .build();
    }

    public static TableRow row(String... values) {
        TableRow.TableRowBuilder builder = TableRow.builder();

        for (String value : values) {
            builder.cell(cell(value));
        }

        return builder.build();
    }
}
