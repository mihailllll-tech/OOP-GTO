package ru.nsu.kurumun.markdown.model;

import java.util.List;
import java.util.Objects;
import java.util.StringJoiner;

public final class MarkdownList extends Element {
    public enum Type {
        ORDERED,
        UNORDERED
    }

    private final Type type;
    private final List<Element> items;

    public MarkdownList(Type type, List<? extends Element> items) {
        this.type = Objects.requireNonNull(type);
        this.items = List.copyOf(items);
    }

    @Override
    public String toMarkdown() {
        StringJoiner list = new StringJoiner("\n");
        int number = 1;
        for (Element item : items) {
            String prefix = type == Type.ORDERED ? number + ". " : "- ";
            String indent = " ".repeat(prefix.length());
            String content = item instanceof Task task ? task.listItem() : item.toMarkdown();
            list.add(prefix + content.replace("\n", "\n" + indent));
            number++;
        }
        return list.toString();
    }
}
