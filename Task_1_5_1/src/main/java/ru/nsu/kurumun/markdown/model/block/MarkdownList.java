package ru.nsu.kurumun.markdown.model.block;

import java.util.List;
import java.util.Objects;
import java.util.StringJoiner;
import ru.nsu.kurumun.markdown.model.Element;

public final class MarkdownList extends Element {
    private final ListType type;
    private final List<Element> items;

    public MarkdownList(ListType type, List<? extends Element> items) {
        this.type = Objects.requireNonNull(type);
        this.items = List.copyOf(items);
    }

    @Override
    public String toMarkdown() {
        StringJoiner list = new StringJoiner("\n");
        int number = 1;
        for (Element item : items) {
            String prefix = type == ListType.ORDERED ? number + ". " : "- ";
            String indent = " ".repeat(prefix.length());
            String content = item instanceof Task task ? task.listItem() : item.toMarkdown();
            list.add(prefix + content.replace("\n", "\n" + indent));
            number++;
        }
        return list.toString();
    }
}
