package ru.nsu.kurumun.markdown.model.block;

import ru.nsu.kurumun.markdown.model.Element;
import ru.nsu.kurumun.markdown.util.MarkdownSyntax;

public final class CodeBlock extends Element {
    private static final int MIN_FENCE_LENGTH = 3;

    private final String language;
    private final String code;

    public CodeBlock(String code) {
        this("", code);
    }

    public CodeBlock(String language, String code) {
        this.language = MarkdownSyntax.normalizeLines(language).strip();
        if (this.language.indexOf('`') >= 0 || this.language.indexOf('\n') >= 0) {
            throw new IllegalArgumentException("Некорректное название языка");
        }
        this.code = MarkdownSyntax.normalizeLines(code);
    }

    @Override
    public String toMarkdown() {
        String fence = MarkdownSyntax.codeDelimiter(code, MIN_FENCE_LENGTH);
        String lineBreak = code.isEmpty() || code.endsWith("\n") ? "" : "\n";
        return fence + language + "\n" + code + lineBreak + fence;
    }
}
