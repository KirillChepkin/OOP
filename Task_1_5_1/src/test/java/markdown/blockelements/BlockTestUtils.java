package markdown.blockelements;

import markdown.Text;
import markdown.blockelements.tableitems.TableCell;
import markdown.blockelements.tableitems.TableRow;
import markdown.inlineelements.PlainText;

/**
 * Provides helper methods for constructing Markdown elements in tests.
 */
public class BlockTestUtils {

    /**
     * Creates a Text instance containing the specified plain text.
     *
     * @param content the text content
     * @return the constructed Text instance
     */
    public static Text text(String content) {
        return Text.builder()
                .element(PlainText.builder()
                        .content(content)
                        .build())
                .build();
    }

    /**
     * Creates a PlainText instance containing the specified content.
     *
     * @param content the text content
     * @return the constructed PlainText instance
     */
    public static PlainText plainText(String content) {
        return PlainText.builder()
                .content(content)
                .build();
    }

    /**
     * Creates a table cell containing the specified text.
     *
     * @param content the cell content
     * @return the constructed TableCell instance
     */
    public static TableCell cell(String content) {
        return TableCell.builder()
                .element(plainText(content))
                .build();
    }

    /**
     * Creates a table row containing cells with the specified values.
     *
     * @param values the contents of the cells
     * @return the constructed TableRow instance
     */
    public static TableRow row(String... values) {
        TableRow.TableRowBuilder builder = TableRow.builder();

        for (String value : values) {
            builder.cell(cell(value));
        }

        return builder.build();
    }
}