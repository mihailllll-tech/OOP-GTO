package ru.nsu.kurumun.markdown.model.inline;

import ru.nsu.kurumun.markdown.model.Element;
import ru.nsu.kurumun.markdown.util.MarkdownSyntax;

public class Text extends Element {
    private final String value;

    public Text(String value) {
        this.value = MarkdownSyntax.normalizeLines(value);
    }

    @Override
    public String toMarkdown() {
        return MarkdownSyntax.escapeText(value);
    }

    protected final String value() {
        return value;
    }

    protected final String format(String marker) {
        String core = value.strip();
        if (core.isEmpty()) {
            return value;
        }

        int start = value.indexOf(core);
        int end = start + core.length();
        return value.substring(0, start) + marker + MarkdownSyntax.escapeText(core)
                + marker + value.substring(end);
    }

    public static final class Bold extends Text {
        public Bold(String value) {
            super(value);
        }

        @Override
        public String toMarkdown() {
            return format("**");
        }
    }

    public static final class Italic extends Text {
        public Italic(String value) {
            super(value);
        }

        @Override
        public String toMarkdown() {
            return format("*");
        }
    }

    public static final class Strike extends Text {
        public Strike(String value) {
            super(value);
        }

        @Override
        public String toMarkdown() {
            return format("~~");
        }
    }

    public static final class Code extends Text {
        public Code(String value) {
            super(value);
        }

        @Override
        public String toMarkdown() {
            String code = MarkdownSyntax.singleLine(value());
            if (code.isEmpty()) {
                return "<code></code>";
            }

            String delimiter = MarkdownSyntax.codeDelimiter(code, 1);
            if (code.startsWith("`") || code.endsWith("`")
                    || (code.startsWith(" ") && code.endsWith(" ") && !code.isBlank())) {
                code = " " + code + " ";
            }
            return delimiter + code + delimiter;
        }
    }
}
