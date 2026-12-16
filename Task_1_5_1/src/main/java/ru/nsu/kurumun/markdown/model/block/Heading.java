package ru.nsu.kurumun.markdown.model.block;

import ru.nsu.kurumun.markdown.model.Element;
import ru.nsu.kurumun.markdown.model.inline.Text;
import ru.nsu.kurumun.markdown.util.MarkdownSyntax;

public final class Heading extends Element {
    private static final int MAX_LEVEL = 6;

    private final int level;
    private final Text title;

    public Heading(int level, String title) {
        if (level < 1 || level > MAX_LEVEL) {
            throw new IllegalArgumentException("Уровень заголовка должен быть от 1 до 6");
        }
        this.level = level;
        this.title = new Text(MarkdownSyntax.singleLine(title).strip());
    }

    @Override
    public String toMarkdown() {
        return "#".repeat(level) + " " + title.toMarkdown();
    }
}
