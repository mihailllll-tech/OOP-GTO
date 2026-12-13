package ru.nsu.kurumun.markdown.model;

import java.util.Objects;

public final class Quote extends Element {
    private final Element content;

    public Quote(String text) {
        this(new Text(text));
    }

    public Quote(Element content) {
        this.content = Objects.requireNonNull(content);
    }

    @Override
    public String toMarkdown() {
        return "> " + content.toMarkdown().replace("\n", "\n> ");
    }
}
