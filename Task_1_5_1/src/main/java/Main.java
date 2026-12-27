import java.util.List;

import markdown.Document;
import markdown.Text;
import markdown.blockelements.Blockquote;
import markdown.blockelements.CodeBlock;
import markdown.blockelements.Heading;
import markdown.blockelements.MarkdownList;
import markdown.blockelements.Paragraph;
import markdown.blockelements.Table;
import markdown.blockelements.Task;
import markdown.blockelements.tableitems.TableCell;
import markdown.blockelements.tableitems.TableRow;
import markdown.inlineelements.Bold;
import markdown.inlineelements.Italic;
import markdown.inlineelements.Link;
import markdown.inlineelements.PlainText;

/**
 * Demonstrates the generation of a Markdown document.
 */
public class Main {

    /**
     * Builds and prints a sample Markdown document.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        Document document = Document.builder()
                .element(Heading.builder()
                        .level(1)
                        .element(PlainText.builder()
                                .content("Markdown Demo")
                                .build())
                        .build())
                .element(Paragraph.builder()
                        .content(Text.builder()
                                .element(PlainText.builder()
                                        .content("Hello, ")
                                        .build())
                                .element(Bold.builder()
                                        .content(Text.builder()
                                                .element(PlainText.builder()
                                                        .content("world")
                                                        .build())
                                                .build())
                                        .build())
                                .element(PlainText.builder()
                                        .content("! Visit ")
                                        .build())
                                .element(Link.builder()
                                        .label(Text.builder()
                                                .element(PlainText.builder()
                                                        .content("GitHub")
                                                        .build())
                                                .build())
                                        .url("https://github.com")
                                        .build())
                                .build())
                        .build())
                .element(MarkdownList.builder()
                        .ordered(false)
                        .item(List.of(
                                PlainText.builder()
                                        .content("First item")
                                        .build()))
                        .item(List.of(
                                PlainText.builder()
                                        .content("Second item")
                                        .build()))
                        .build())
                .element(Task.builder()
                        .completed(true)
                        .element(PlainText.builder()
                                .content("Implement Markdown elements")
                                .build())
                        .build())
                .element(Blockquote.builder()
                        .block(Paragraph.builder()
                                .content(Text.builder()
                                        .element(Italic.builder()
                                                .content(Text.builder()
                                                        .element(PlainText.builder()
                                                                .content("A simple Markdown quote")
                                                                .build())
                                                        .build())
                                                .build())
                                        .build())
                                .build())
                        .build())
                .element(Table.builder()
                        .header(TableRow.builder()
                                .cell(TableCell.builder()
                                        .element(PlainText.builder()
                                                .content("Name")
                                                .build())
                                        .build())
                                .cell(TableCell.builder()
                                        .element(PlainText.builder()
                                                .content("Language")
                                                .build())
                                        .build())
                                .build())
                        .row(TableRow.builder()
                                .cell(TableCell.builder()
                                        .element(PlainText.builder()
                                                .content("Java")
                                                .build())
                                        .build())
                                .cell(TableCell.builder()
                                        .element(PlainText.builder()
                                                .content("Programming")
                                                .build())
                                        .build())
                                .build())
                        .build())
                .element(CodeBlock.builder()
                        .language("java")
                        .code("System.out.println(\"Hello, Markdown!\");")
                        .build())
                .build();

        System.out.println(document.serialize());
    }
}
