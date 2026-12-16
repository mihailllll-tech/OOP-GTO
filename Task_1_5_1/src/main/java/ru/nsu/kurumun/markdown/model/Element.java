package ru.nsu.kurumun.markdown.model;

public abstract class Element {
    public abstract String toMarkdown();

    @Override
    public final String toString() {
        return toMarkdown();
    }

    @Override
    public final boolean equals(Object other) {
        return this == other || other instanceof Element element
                && getClass() == element.getClass()
                && toMarkdown().equals(element.toMarkdown());
    }

    @Override
    public final int hashCode() {
        return toMarkdown().hashCode();
    }
}
