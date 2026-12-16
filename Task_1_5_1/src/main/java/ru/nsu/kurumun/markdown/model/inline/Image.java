package ru.nsu.kurumun.markdown.model.inline;

import ru.nsu.kurumun.markdown.model.Element;

public final class Image extends Element {
    private final Link link;

    public Image(String description, String url) {
        link = new Link(description, url);
    }

    @Override
    public String toMarkdown() {
        return "!" + link.toMarkdown();
    }
}
