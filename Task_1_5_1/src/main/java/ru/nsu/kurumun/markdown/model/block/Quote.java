package ru.nsu.kurumun.markdown.model.block;

import java.util.Objects;
import ru.nsu.kurumun.markdown.model.Element;
import ru.nsu.kurumun.markdown.model.inline.Text;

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
