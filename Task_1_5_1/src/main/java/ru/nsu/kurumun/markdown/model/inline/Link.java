package ru.nsu.kurumun.markdown.model.inline;

import ru.nsu.kurumun.markdown.model.Element;
import ru.nsu.kurumun.markdown.util.MarkdownSyntax;

public final class Link extends Element {
    private final String label;
    private final String destination;

    public Link(String label, String url) {
        this.label = MarkdownSyntax.singleLine(label);
        destination = MarkdownSyntax.linkDestination(url);
    }

    @Override
    public String toMarkdown() {
        return "[" + MarkdownSyntax.escapeText(label) + "](" + destination + ")";
    }
}
