package ru.nsu.kurumun.markdown;

import java.util.List;
import java.util.StringJoiner;
import ru.nsu.kurumun.markdown.model.Element;
import ru.nsu.kurumun.markdown.model.block.CodeBlock;
import ru.nsu.kurumun.markdown.model.block.Heading;
import ru.nsu.kurumun.markdown.model.block.ListType;
import ru.nsu.kurumun.markdown.model.block.MarkdownList;
import ru.nsu.kurumun.markdown.model.block.Quote;
import ru.nsu.kurumun.markdown.model.block.Table;
import ru.nsu.kurumun.markdown.model.block.Task;
import ru.nsu.kurumun.markdown.model.inline.Image;
import ru.nsu.kurumun.markdown.model.inline.Link;
import ru.nsu.kurumun.markdown.model.inline.Text;

public class Main {
    public static void main(String[] args) {
        Table table = new Table.Builder()
                .withAlignments(List.of(Table.Alignment.RIGHT, Table.Alignment.LEFT))
                .withRowLimit(8)
                .addRow(List.of("Индекс", "Значение"))
                .addRow(List.of(1, new Text.Bold("8")))
                .addRow(List.of(2, 2))
                .addRow(List.of(3, 3))
                .build();

        List<Element> elements = List.of(
                new Heading(1, "Генератор Markdown"),
                new Text("Пример документа"),
                new MarkdownList(ListType.UNORDERED, List.of(
                        new Text.Bold("Жирный текст"),
                        new Text.Italic("Курсив"),
                        new Text.Strike("Зачёркнутый текст"),
                        new Text.Code("println()"))),
                new Quote("Первая строка цитаты\nВторая строка цитаты"),
                new Link("GitHub", "https://github.com"),
                new Image("Схема", "images/example.png"),
                new MarkdownList(ListType.ORDERED,
                        List.of(new Task("Собрать документ", true),
                                new Task("Сохранить Markdown", false))),
                table,
                new CodeBlock("java", "System.out.println(\"Привет!\");"));

        StringJoiner document = new StringJoiner("\n\n");
        for (Element element : elements) {
            document.add(element.toMarkdown());
        }
        System.out.println(document);
    }
}
